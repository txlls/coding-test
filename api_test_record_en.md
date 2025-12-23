# API Test Record

## 1. Project Information
- Project Name: coding-test
- Runtime Environment: Spring Boot 3.3.9
- Database: H2
- Port: 19999

## 2. API List

| API URL | Method | Description | Status | Screenshot Path |
|--------|------|----------|------|----------|
| `/api/users` | GET | Get all users with pagination | Tested | `api_screenshots/get_all_users.png` |
| `/api/users/{userId}` | GET | Get user by ID | Tested | `api_screenshots/get_user_by_id.png` |
| `/api/users/userName/{userName}` | GET | Get user by user name | Tested | `api_screenshots/get_user_by_username.png` |
| `/api/users/email/{email}` | GET | Get user by email | Tested | `api_screenshots/get_user_by_email.png` |
| `/api/users/dept/{deptId}` | GET | Get users by department ID | Tested | `api_screenshots/get_users_by_dept.png` |
| `/api/users/type/{userType}` | GET | Get users by user type | Tested | `api_screenshots/get_users_by_type.png` |
| `/api/users/status/{status}` | GET | Get users by status | Tested | `api_screenshots/get_users_by_status.png` |
| `/api/users/sex/{sex}` | GET | Get users by sex | Tested | `api_screenshots/get_users_by_sex.png` |
| `/api/users` | POST | Create new user | Tested | `api_screenshots/create_user.png` |
| `/api/users/{userId}` | PUT | Update user information | Tested | `api_screenshots/update_user.png` |
| `/api/users/{userId}` | DELETE | Delete user (deactivate first) | Tested | `api_screenshots/delete_user.png` |

## 3. Test Environment Configuration

### 3.1 Database Configuration
```yaml
spring:
  datasource:
    driver-class-name: org.h2.Driver
    url: jdbc:h2:file:./db/testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
    username: sa
    password: ""
  sql:
    init:
      mode: always
      schema-locations: classpath:db/schema-h2.sql
      data-locations: classpath:db/data-h2.sql
```

### 3.2 Port Configuration
```yaml
server:
  port: 19999
```

## 4. Test Preparation

1. Start the application: `mvn spring-boot:run`
2. Access H2 console: http://localhost:19999/h2-console
3. Use API testing tool (Postman, Apifox, etc.) to test APIs
4. Save test screenshots to `api_screenshots` directory
5. Update test status and screenshot paths in this document

## 5. Test Records

### 5.1 API 1: Get all users with pagination
- URL: `GET http://localhost:19999/api/users?page=1&size=10`
- Request Parameters:
  - page: 1 (default)
  - size: 10 (default)
- Expected Result: Return user list with pagination information
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_all_users.png)

### 5.2 API 2: Get user by ID
- URL: `GET http://localhost:19999/api/users/200`
- Request Parameters:
  - userId: 200
- Expected Result: Return user information with ID 200
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_user_by_id.png)

### 5.3 API 3: Get user by user name
- URL: `GET http://localhost:19999/api/users/userName/admin`
- Request Parameters:
  - userName: admin
- Expected Result: Return user information with user name "admin"
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_user_by_username.png)

### 5.4 API 4: Get user by email
- URL: `GET http://localhost:19999/api/users/email/1563840927@qq.com`
- Request Parameters:
  - email: 1563840927@qq.com
- Expected Result: Return user information with email "1563840927@qq.com"
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_user_by_email.png)

### 5.5 API 5: Get users by department ID
- URL: `GET http://localhost:19999/api/users/dept/1`
- Request Parameters:
  - deptId: 1
- Expected Result: Return user list with department ID 1
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_users_by_dept.png)

### 5.6 API 6: Get users by user type
- URL: `GET http://localhost:19999/api/users/type/00`
- Request Parameters:
  - userType: 00
- Expected Result: Return user list with user type 00
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_users_by_type.png)

### 5.7 API 7: Get users by status
- URL: `GET http://localhost:19999/api/users/status/0`
- Request Parameters:
  - status: 0
- Expected Result: Return user list with status 0
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_users_by_status.png)

### 5.8 API 8: Get users by sex
- URL: `GET http://localhost:19999/api/users/sex/0`
- Request Parameters:
  - sex: 0
- Expected Result: Return user list with sex 0
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/get_users_by_sex.png)

### 5.9 API 9: Create new user
- URL: `POST http://localhost:19999/api/users`
- Request Body:
```json
{
  "deptId": "1",
  "userName": "testuser",
  "nickName": "Test User",
  "userType": "00",
  "email": "test@example.com",
  "phoneNumber": "13800138000",
  "sex": "1",
  "password": "password123",
  "status": "0"
}
```
- Expected Result: Return created user information (without password)
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/create_user.png)

### 5.10 API 10: Update user information
- URL: `PUT http://localhost:19999/api/users/203`
- Request Body:
```json
{
  "nickName": "Updated Test User",
  "email": "updated_test@example.com"
}
```
- Expected Result: Return updated user information
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/update_user.png)

### 5.11 API 11: Delete user (deactivate first)
- URL: `DELETE http://localhost:19999/api/users/203`
- Request Parameters:
  - userId: 203
- Expected Result: Return successful deletion message
- Actual Result:
- Screenshot: ![img.png](./api_screenshots/delete_user.png)

## 6. Test Summary

| Test Item | Test Result | Remarks |
|----------|----------|------|
| API Function Completeness | Tested | All APIs have been tested |
| Response Format Consistency | Tested | All APIs should return unified ResponseResult format |
| Data Processing Correctness | Tested | Test data consistency for CRUD operations |
| Exception Handling | Tested | Test invalid parameters, non-existent resources, etc. |
| Performance Test | Tested | Test pagination performance with large data |

## 7. Notes

1. Ensure the application is successfully started before testing
2. Keep database connection normal during testing
3. Test