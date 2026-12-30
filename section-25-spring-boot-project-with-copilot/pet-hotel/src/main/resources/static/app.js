const error = document.querySelector('#error');
const search = document.querySelector('#search');
const rooms = document.querySelector('#rooms');
const bookings = document.querySelector('#bookings');
let me;
let searchVersion = 0;

function token() {
  const part = document.cookie.split('; ').find(x => x.startsWith('XSRF-TOKEN='));
  return part ? decodeURIComponent(part.slice('XSRF-TOKEN='.length)) : '';
}

async function api(url, options = {}) {
  const headers = { 'X-XSRF-TOKEN': token(), ...options.headers };
  if (options.body) headers['Content-Type'] = 'application/json';
  const response = await fetch(url, { ...options, headers });
  if (response.status === 401) {
    location.assign('/login.html');
    throw new Error('Please log in');
  }
  if (!response.ok) {
    const type = response.headers.get('content-type') || '';
    const detail = type.includes('json') ? (await response.json()).detail : '';
    throw new Error(detail || response.statusText || 'Request failed');
  }
  return response.status === 204 ? null : response.json();
}

function run(action) {
  error.textContent = '';
  Promise.resolve().then(action).catch(ex => { error.textContent = ex.message; });
}

function date(value) {
  return new Intl.DateTimeFormat('en-GB', {
    day: 'numeric', month: 'short', timeZone: 'UTC'
  }).format(new Date(value + 'T00:00:00Z'));
}

async function showRooms() {
  const version = ++searchVersion;
  const query = Object.fromEntries(new FormData(search));
  const result = await api('/api/rooms?' + new URLSearchParams(query));
  if (version !== searchVersion) return;
  rooms.replaceChildren();
  if (result.length === 0) {
    const message = document.createElement('div');
    message.className = 'box';
    message.textContent = 'Fully booked for these days.';
    rooms.append(message);
    return;
  }
  for (const room of result) {
    const row = document.createElement('div');
    row.className = 'box row';
    const name = document.createElement('span');
    name.textContent = `${room.name} ${room.nightlyPriceRupees} a night`;
    const label = document.createElement('label');
    const pet = document.createElement('input');
    pet.required = true;
    pet.maxLength = 200;
    label.append('pet name ', pet);
    const button = document.createElement('button');
    button.type = 'button';
    button.textContent = 'Book';
    button.addEventListener('click', () => run(async () => {
      if (!pet.reportValidity()) return;
      await api('/api/bookings', {
        method: 'POST',
        body: JSON.stringify({ ...query, roomId: room.id, petName: pet.value })
      });
      await showRooms();
      await showBookings();
    }));
    row.append(name, label, button);
    rooms.append(row);
  }
}

async function showBookings() {
  const result = await api('/api/bookings');
  bookings.replaceChildren();
  for (const booking of result) {
    const row = document.createElement('div');
    row.className = 'row';
    const owner = me.role === 'STAFF'
      ? `${booking.ownerName} | ${booking.ownerPhone || 'No phone'} | `
      : '';
    row.textContent = owner + `${booking.roomName} | ${booking.petName} | ` +
      `${date(booking.checkIn)} to ${date(booking.checkOut)} | ` +
      `${booking.nights} nights | ${booking.total} | `;
    if (booking.status === 'BOOKED') {
      const button = document.createElement('button');
      button.type = 'button';
      button.textContent = 'Cancel';
      button.addEventListener('click', () => run(async () => {
        await api(`/api/bookings/${booking.id}`, { method: 'DELETE' });
        await showBookings();
        if (search.checkValidity()) await showRooms();
      }));
      row.append(button);
    } else {
      row.append('Cancelled');
    }
    bookings.append(row);
  }
}

search.addEventListener('input', () => {
  searchVersion++;
  rooms.replaceChildren();
});
search.addEventListener('submit', event => {
  event.preventDefault();
  run(showRooms);
});
document.querySelector('#logout').addEventListener('click', () => run(async () => {
  const response = await fetch('/logout', {
    method: 'POST', headers: { 'X-XSRF-TOKEN': token() }
  });
  if (!response.ok) throw new Error('Logout failed');
  location.assign('/login.html');
}));
run(async () => {
  me = await api('/api/me');
  document.querySelector('#greeting').textContent = `Hello ${me.name}`;
  await showBookings();
});
