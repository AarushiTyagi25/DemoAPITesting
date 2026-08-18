# REST Assured API Testing - DummyJSON

Beginner-friendly REST Assured + TestNG Maven project.

## API Used
Base URL: https://dummyjson.com

The project tests the DummyJSON Users API:
- GET users
- GET single user
- POST create user
- PUT update user
- PATCH update user
- DELETE user
- Pagination
- Search
- Response validation
- Response time

## Tools
- Java 17+
- Maven
- REST Assured
- TestNG
- Eclipse / IntelliJ / VS Code

## Run in Eclipse
1. Import as Existing Maven Project.
2. Right-click the project.
3. Maven > Update Project.
4. Right-click `src/test/resources/testng.xml`.
5. Run As > TestNG Suite.

## Run from terminal
mvn clean test

Reports are generated under:
target/surefire-reports/

## Important
DummyJSON simulates POST, PUT, PATCH and DELETE operations. These operations return realistic responses but do not permanently change the server database.
