const error = document.querySelector('#error');
const status = document.querySelector('#status');

function token() {
  const part = document.cookie.split('; ').find(x => x.startsWith('XSRF-TOKEN='));
  return part ? decodeURIComponent(part.slice('XSRF-TOKEN='.length)) : '';
}

async function check(response) {
  if (response.ok) return;
  const type = response.headers.get('content-type') || '';
  const detail = type.includes('json') ? (await response.json()).detail : '';
  throw new Error(detail || response.statusText || 'Request failed');
}

function run(action) {
  error.textContent = '';
  status.textContent = '';
  Promise.resolve().then(action).catch(ex => { error.textContent = ex.message; });
}

document.querySelector('#login').addEventListener('submit', event => {
  event.preventDefault();
  const form = event.currentTarget;
  run(async () => {
    const response = await fetch('/login', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded',
        'X-XSRF-TOKEN': token()
      },
      body: new URLSearchParams(new FormData(form))
    });
    await check(response);
    const destination = new URL(response.url);
    if (destination.pathname === '/login.html') {
      throw new Error('Incorrect email or password');
    }
    location.assign('/');
  });
});

document.querySelector('#register').addEventListener('submit', event => {
  event.preventDefault();
  const form = event.currentTarget;
  run(async () => {
    const response = await fetch('/api/users', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'X-XSRF-TOKEN': token()
      },
      body: JSON.stringify(Object.fromEntries(new FormData(form)))
    });
    await check(response);
    form.reset();
    status.textContent = 'Account created. Please log in.';
  });
});
