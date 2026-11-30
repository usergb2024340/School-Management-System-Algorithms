
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.List;
import java.util.Scanner;
import model.Department;
import model.Employee;
import model.ManagerType;

// Class responsible for displaying information and interacting with the user through the console
public class ConsoleView {

    // Scanner is used to read user input from the keyboard
    private final Scanner scanner = new Scanner(System.in);

    // Displays the application title and school name
    public void showBanner() {
        System.out.println("=================================");
        System.out.println("FIRST STEPS CLINICAL SCHOOL");
        System.out.println("EMPLOYEE MANAGEMENT");
        System.out.println("=================================");
    }

    // Asks the user to enter the name of the file to be loaded
    // Returns the filename entered by the user
    public String askFilename() {
        System.out.print("Please enter the filename to read: ");
        return scanner.nextLine().trim();
    }

    // Displays a message in the console
    public void showMessage(String message) {
        System.out.println(message);
    }

    // Displays a list of employees up to the specified limit
    public void showEmployees(List<Employee> list, int limit) {

        // Calculate how many employees should be displayed
        // Math.min prevents trying to display more employees than the list contains
        int count = Math.min(limit, list.size());

        // Loop through the employees and display their names with numbering
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + list.get(i).getName());
        }
    }

    // Asks the user to enter the full name of the employee they want to search for
    public String askName() {
        System.out.print("Enter the full name to search for: ");
        return scanner.nextLine().trim();
    }

    // Displays the result of an employee search
    public void showSearchResult(Employee employee, String searchedName) {

        // Check if the employee was found
        if (employee == null) {
            System.out.println("No employee found with the name: " + searchedName);
        } else {

            // Display the employee's details when a match is found
            System.out.println("Employee found:");
            System.out.println("Name:         " + employee.getName());
            System.out.println("Manager Type: " + employee.getManagerType());
            System.out.println("Department:   " + employee.getDepartment());
        }
    }

    // ---------- Adding new records ----------

    // Asks the user for a new employee's name
    // Repeats the question until a non-empty name is entered
    public String askNewName() {
        while (true) {
            System.out.print("Enter the new employee's full name: ");
            String name = scanner.nextLine().trim();

            // Check that the name is not empty
            if (!name.isEmpty()) {
                return name;
            }

            // Display an error message if the name is empty
            System.out.println("Name cannot be empty.");
        }
    }

    // Allows the user to select an employee's management type
    // The user can enter either the option number or the position name
    public ManagerType askManagerType() {

        // Get all available management types from the enum
        ManagerType[] types = ManagerType.values();

        while (true) {
            System.out.println("Choose a Manager Type:");

            // Display all management types with their corresponding numbers
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + ". " + types[i]);
            }

            System.out.print("Enter the number or the name: ");
            String input = scanner.nextLine().trim();

            ManagerType selected = null;

            // Try to convert the input into a number
            try {
                int number = Integer.parseInt(input);

                // Check if the selected number is within the available options
                if (number >= 1 && number <= types.length) {
                    selected = types[number - 1];
                }

            } catch (NumberFormatException e) {

                // If the input is not a number, try to match it with a manager type name
                selected = ManagerType.fromString(input);
            }

            // Return the selected manager type if a valid option was entered
            if (selected != null) {
                return selected;
            }

            // Display an error message if the selection is invalid
            System.out.println("Invalid Manager Type. Please choose one from the list.");
        }
    }

    // Allows the user to select an employee's department
    // The user can enter either the option number or the department name
    public Department askDepartment() {

        // Get all available departments from the enum
        Department[] departments = Department.values();

        while (true) {
            System.out.println("Choose a Department:");

            // Display all departments with their corresponding numbers
            for (int i = 0; i < departments.length; i++) {
                System.out.println((i + 1) + ". " + departments[i]);
            }

            System.out.print("Enter the number or the name: ");
            String input = scanner.nextLine().trim();

            Department selected = null;

            // Try to convert the input into a number
            try {
                int number = Integer.parseInt(input);

                // Check if the selected number is within the available options
                if (number >= 1 && number <= departments.length) {
                    selected = departments[number - 1];
                }

            } catch (NumberFormatException e) {

                // If the input is not a number, try to match it with a department name
                selected = Department.fromString(input);
            }

            // Return the selected department if a valid option was entered
            if (selected != null) {
                return selected;
            }

            // Display an error message if the selection is invalid
            System.out.println("Invalid Department. Please choose one from the list.");
        }
    }

    // Displays all new employee records added during the current session
    public void showNewRecords(List<Employee> newRecords) {
        System.out.println("New records added so far:");

        // Loop through the new employee records and display each one
        for (int i = 0; i < newRecords.size(); i++) {
            System.out.println((i + 1) + ". " + newRecords.get(i));
        }
    }

    // ---------- Binary tree ----------

    // Displays the employee hierarchy organised by binary tree levels
    // Also displays the height of the tree and the total number of nodes
    public void showTree(List<List<Employee>> levels, int height, int nodeCount) {

        System.out.println("Employee hierarchy (level order):");

        // Loop through each level of the binary tree
        for (int i = 0; i < levels.size(); i++) {
            System.out.println("Level " + (i + 1) + ":");

            // Display all employees belonging to the current level
            for (Employee employee : levels.get(i)) {
                System.out.println("   " + employee);
            }
        }

        // Display the tree height and total number of nodes
        System.out.println();
        System.out.println("Tree height: " + height + " levels");
        System.out.println("Total nodes: " + nodeCount);
    }

    // ---------- Menu ----------

    // Displays the main menu with all available application options
    public void showMenu() {
        System.out.println();
        System.out.println("Do You wish to SORT or SEARCH:");

        // Loop through the MenuOption enum and display each option
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.getNumber() + ".  " + option.getLabel());
        }
    }

    // Reads and validates the user's menu selection
    // Keeps asking until a valid menu option number is entered
    public MenuOption readMenuChoice() {
        while (true) {

            // Read the user's input and remove unnecessary whitespace
            String input = scanner.nextLine().trim();

            try {

                // Convert the input into a number and find the matching menu option
                MenuOption option = MenuOption.fromNumber(Integer.parseInt(input));

                // Return the selected option if it exists
                if (option != null) {
                    return option;
                }

            } catch (NumberFormatException e) {

                // Input was not a number, so continue to the error message below
            }

            // Display an error message when the selection is invalid
            System.out.println("Invalid choice. Please enter a number between 1 and "
                    + MenuOption.values().length + ".");
        }
    }
}
