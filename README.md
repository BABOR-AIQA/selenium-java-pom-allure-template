# Selenium Java Framework — TestNG + Allure + WebDriverManager + POM + JSON

Ready-to-import Maven project for IntelliJ IDEA.

## How to run
1. Open in IntelliJ IDEA (File → Open → select folder).
2. Let Maven download dependencies.
3. Configure JDK 17+ (Project Structure → SDK).
4. Run:
   ```bash
   mvn clean test
   mvn allure:serve   # launches Allure report in your browser
   ```

## Project Highlights
- Page Object Model (POM)
- WebDriverManager auto-handles browser drivers
- JSON config & test data via Jackson
- Allure Reports integrated via TestNG listener

## Where things live
- Tests: `src/test/java/.../tests`
- Pages: `src/main/java/.../pages`
- Config: `src/main/resources/config/config.json`
- Test data: `src/main/resources/testdata/user.json`
- TestNG suite: `src/test/resources/testng.xml`
- Allure Results: `reports/allure-results`

## Author

[BABOR-AIQA](https://github.com/BABOR-AIQA)
