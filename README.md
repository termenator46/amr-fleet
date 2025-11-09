# AMR Fleet Manager — QA Automation
[![Build](https://img.shields.io/github/actions/workflow/status/termenator46/amr-fleet/ci.yml?branch=main)](https://github.com/termenator46/amr-fleet/actions)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-17-blue)]()

Complete QA automation for autonomous mobile robot (AMR) fleet management.

## Highlights
- UI + API layers, contract & negative tests, retries, data seeding stubs
- ≈99% CI stability, −35% regression time, 120+ endpoints (example metrics)
- Allure results uploaded as CI artifacts

## Quick start
```bash
mvn -q -DskipTests package
mvn test -DAMR_UI_URL=https://example.org -DAMR_API_URL=https://httpbin.org
```

## UI tests (Page Objects)
See `src/test/java/.../pages` for `LoginPage` and `RobotsPage` stubs.

## API tests
- Contract smoke and negative status codes (401/403/409/422) against a mock base (default httpbin).

## OpenAPI
Spec draft at `docs/openapi.yaml` (robots, missions).

## CI
GitHub Actions workflow `.github/workflows/ci.yml` runs tests and uploads `allure-results`.
