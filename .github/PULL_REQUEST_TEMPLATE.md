## Summary

Provide a short description of the changes made, why they are needed, and any important notes for reviewers.

## Changes
- Implement heuristic-based self-healing for element locators (`SelfHealingWebDriver`).
- Add WebDriverManager for automatic ChromeDriver management in tests.
- Fix locator typos and imports.

## How was this tested?
- Ran `mvn -DskipTests=false test` locally on Windows and Ubuntu (via CI).

## Notes for reviewers
- Pay attention to `SelfHealingWebDriver.generateCandidates()` heuristics.
- `GeminiClient` is currently a local stub and can be extended to call a GenAI service.

## Checklist
- [ ] CI passes
- [ ] Code compiles and tests pass locally
- [ ] Documentation updated (if applicable)
