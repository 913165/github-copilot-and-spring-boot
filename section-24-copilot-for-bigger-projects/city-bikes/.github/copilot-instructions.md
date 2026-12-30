# City Bikes: rules for Copilot

- Inject service dependencies through constructors; keep them final.
- Put rental use cases in RentalService and make state-changing
  operations transactional.
- Inject Clock and use LocalDateTime.now(clock) for rental timestamps.
- Keep rental controllers thin: validate request bodies and delegate
  to the service.
- Return RentalView records from rental endpoints; map entities with
  RentalView.of(...).
- Keep bike and rental state changes in domain methods; entities
  expose getters, not setters.
- Bike.take() rejects unavailable bikes with BikeNotFreeException;
  Rental.finish(...) returns its bike.
- Map NotFoundException to 404 and BikeNotFreeException to 409 using
  ProblemDetail in BikeErrors.
- Prices are whole rupees, int, never double.
- Use normal imports instead of fully qualified class names in code.
- Throw RentalAlreadyEndedException when ending an already-ended rental;
  map it to HTTP 409 using ProblemDetail in BikeErrors.
