# PLAN.md

## Does
- Books dog and cat stays in species-eligible rooms.
- One pet per room; overlapping stays are blocked.
- Checkout day can be booked by the next pet.
- Customers see their bookings; staff see all bookings.
- Shows each room's whole-rupee nightly price.

## Does not
- No email, online payment, pet photos, or waiting list.
- No seasonal prices, phone app, or automatic invoices.

## Tables
- `room`: id, name, species, nightly_price_rupees, active
- `booking`: id, app_user_id, room_id, pet_name, check_in,
  check_out, status
- `app_user`: id, name, email, password_hash, role

## Steps
1. Database — Flyway creates the three tables.
   Done: migrations run on H2 and PostgreSQL.
2. Services — Enforce room species and no overlapping stays.
   Done: service tests reject conflicts and allow turnover.
3. API — Add room and booking endpoints.
   Done: requests return expected data and conflict errors.
4. Login — Secure customer and staff access.
   Done: customers see only their bookings; staff see all.
5. Web page — Let users book and view bookings.
   Done: a browser flow shows the booking on the page.
6. Tests — Cover dates, room rules, access, and prices.
   Done: all tests pass.
7. Docker — Package and run the app.
   Done: container starts and the booking flow works.
