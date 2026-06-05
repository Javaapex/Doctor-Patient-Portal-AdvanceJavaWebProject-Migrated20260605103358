**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Redirects to admin page for correct credentials |
| `AdminLogoutServlet` | `doGet` method | Removes "adminObj" from session and redirects to login page |
| `Appointment` | Constructor and getters/setters | Creates an `Appointment` object with correct attributes |

### Automated Test Plan

#### Integration/API Checks

*   Verify that the servlets are correctly mapped to their respective URLs
*   Test that the `AdminLoginServlet` redirects to the admin page for correct credentials
*   Test that the `AdminLogoutServlet` removes the "adminObj" from session and redirects to the login page

#### Regression Suite

*   Test that the `Appointment` class has correct getters and setters
*   Test that the `Appointment` class has a correct constructor
*   Test that the `AdminLoginServlet` and `AdminLogoutServlet` handle invalid input correctly

### Manual Test Cases

#### Top User Flows

| Flow | Steps | Expected Result |
| --- | --- | --- |
| Admin Login | 1. Go to admin login page 2. Enter correct credentials 3. Click login button | Redirects to admin page |
| Admin Logout | 1. Go to admin page 2. Click logout button | Redirects to login page and "adminObj" is removed from session |
| Appointment Creation | 1. Go to admin page 2. Click create appointment button 3. Enter appointment details | Creates a new appointment object with correct attributes |

### Version-Migration Focus

*   Tests likely to break due to dependency/runtime version changes:
    *   Tests that use deprecated methods or classes
    *   Tests that rely on specific Java versions or libraries
    *   Tests that use outdated frameworks or tools

### Test Scenarios

| Scenario | Description | Expected Result |
| --- | --- | --- |
| Invalid Credentials | Test that the `AdminLoginServlet` handles invalid credentials correctly | Redirects to login page with error message |
| Missing Session | Test that the `AdminLogoutServlet` handles missing session correctly | Redirects to login page with error message |
| Invalid Appointment Data | Test that the `Appointment` class handles invalid appointment data correctly | Throws an exception or returns an error message |

### Test Data

| Data | Description |
| --- | --- |
| Correct Credentials | Valid email and password for admin login |
| Invalid Credentials | Invalid email and password for admin login |
| Missing Session | Session with no "adminObj" attribute |
| Invalid Appointment Data | Invalid appointment details (e.g. empty fields, invalid dates) |

### Test Environment

*   Java version: 17
*   Servlet container: Tomcat 10
*   Database: MySQL 8
*   Operating System: Windows 10