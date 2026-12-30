---
name: add-endpoint
description: Add an endpoint from a one-sentence request.
---

## Steps
1. Read the request and relevant existing code and tests.
2. Identify the route, contract, and affected domain behavior.
3. Clarify material ambiguities before implementation.
4. Implement the endpoint and its required behavior.
5. Update directly related documentation when needed.

## Tests
- Test the successful action and returned result.
- Test relevant invalid input, missing resources, and conflicts.
- Test business-rule boundaries and state changes.
- Use plain JUnit and Mockito for service unit tests.

## Finished when
- The requested behavior is implemented and verified.
- Relevant tests and checks pass, or failures are reported.
- Summarize the changes and any remaining blockers.
