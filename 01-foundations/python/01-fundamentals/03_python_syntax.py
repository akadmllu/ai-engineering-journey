# Nested Condition
employee_age = 30
has_verified = True
if employee_age >= 18:
    print("Employee has eligible age.")
    if has_verified:
        print("Employee has completed verification.")
    else:
        print("Employee has not completed verification.")
else:
    print("Employee does not have eligible age.")

# Funcation and Docstrings
def calculate_experience(start_year):
    """
    Calculate an employee's years of experience.
    Returns:
        int: Years of experience.
    """
    experience = 2026 - start_year
    return experience

print(calculate_experience.__doc__)


# Code Formatting
AGE = 10
CURRENT_YEAR = 2026
PI = 3.14

class EmployeeDetails:
    """
    Class contain employees name and id
    """
    def __init__(self, name, id):
        self.name = name
        self.id = id

    def display_details(self):
        """
        Displays Employee Details
        """
        print(f"Name: {self.name}")
        print(f"ID: {self.id}")

print(EmployeeDetails.__doc__)
print(EmployeeDetails.display_details.__doc__)