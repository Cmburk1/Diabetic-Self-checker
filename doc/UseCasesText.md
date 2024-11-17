# Use cases

## Use case 1: Register a new user

### Main Success Scenario:
1. User selects the "Register" option.
2. User select either is a Doctor or a Patient.
3. User enters the required information.
4. System validates the information.
5. User confirms the registration.

### Extensions:
- 4a. User entered a registered email address.
    1. The system displays an error message.
    2. The user corrects the email address or exits the registration.
    3. If the user corrects the email, continues from step 4.
- 4b. User entered an invalid field.
    1. The system displays an error message.
    2. The user corrects the invalid field.
    3. The user continues from step 4.

## Use case 2: User login
### Main Success Scenario:
1. User selects the "Login" option.
2. User enters the required information.
3. System validates the information.
4. User is redirected to the main menu.

### Extensions:
- 3a. User entered an invalid value.
    1. The system displays an error message.
    2. The user corrects the invalid value.
    3. The system continues from step 3.
