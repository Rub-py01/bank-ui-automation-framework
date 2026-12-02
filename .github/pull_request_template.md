## What changed
<!-- Short description of the change -->

## Why
<!-- Problem or scenario this addresses -->

## Checklist
- [ ] New or changed scenarios are tagged (`@smoke`, `@regression`, `@negative`)
- [ ] Locators live in page objects, not in step definitions
- [ ] No hard-coded sleeps (explicit waits only)
- [ ] `mvn test -Dheadless=true -Dcucumber.filter.tags="@smoke"` passes locally
