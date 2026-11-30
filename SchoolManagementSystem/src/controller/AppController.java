
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Department;
import model.Employee;
import model.EmployeeTree;
import model.ManagerType;
import util.BinarySearcher;
import util.FileLoader;
import util.MergeSorter;
import view.ConsoleView;
import view.MenuOption;

// Main controller responsible for managing the application flow
// Connects the model, view and utility classes
public class AppController {

    // Defines the number of employees required to build the binary tree
    private static final int TREE_SIZE = 20;

    // Creates the ConsoleView object to handle user interaction
    private final ConsoleView view = new ConsoleView();

    // Stores all employees loaded from the CSV file
    private List<Employee> employees;

    // Stores employees sorted in alphabetical order
    private List<Employee> sortedEmployees;

    // Stores employee records added by the user during the current session
    private final List<Employee> newRecords = new ArrayList<>();

    // Starts and controls the main application
    public void run() {

        // Display the school name and application title
        view.showBanner();

        // Load employee information from the CSV file
        loadEmployees();

        // Controls whether the application continues running
        boolean running = true;

        // Keep displaying the menu until the user chooses to exit
        while (running) {

            // Display the available menu options
            view.showMenu();

            // Read the user's menu selection
            MenuOption choice = view.readMenuChoice();

            // Execute the corresponding action based on the selected option
            switch (choice) {

                case SORT:

                    // Display a message confirming the selected option
                    view.showMessage("SORT selected");

                    // Sort the employee list alphabetically using Merge Sort
                    sortedEmployees = MergeSorter.sort(employees);

                    // Display the first 20 employees from the sorted list
                    view.showMessage("First 20 names in alphabetical order:");
                    view.showEmployees(sortedEmployees, 20);
                    break;

                case SEARCH: {

                    // Display a message confirming the selected option
                    view.showMessage("SEARCH selected");

                    // Make sure the employee list is sorted before searching
                    ensureSorted();

                    // Ask the user to enter the employee's name
                    String name = view.askName();

                    // Search for the employee using the Binary Search algorithm
                    Employee found = BinarySearcher.search(sortedEmployees, name);

                    // Display the search result
                    view.showSearchResult(found, name);
                    break;
                }

                case ADD_RECORDS:

                    // Display a message confirming the selected option
                    view.showMessage("ADD RECORDS selected");

                    // Start the process of adding a new employee
                    addRecord();
                    break;

                case CREATE_BINARY_TREE:

                    // Display a message confirming the selected option
                    view.showMessage("CREATE A BINARY TREE selected");

                    // Build the employee hierarchy and display the tree information
                    buildAndShowTree();
                    break;

                case EXIT:

                    // Display a goodbye message and stop the application loop
                    view.showMessage("Goodbye!");
                    running = false;
                    break;
            }
        }
    }

    // Keeps asking for a filename until the CSV file is loaded successfully
    private void loadEmployees() {

        // Continue while the employee list has not been initialised
        while (employees == null) {

            // Ask the user to enter the filename
            String filename = view.askFilename();

            // Try to load the employee information from the file
            try {
                employees = FileLoader.load(filename);
                view.showMessage("File read successfully");

            } catch (IOException e) {

                // Display an error message if the file cannot be read
                view.showMessage("Could not read file: " + e.getMessage());
            }
        }
    }

    // Ensures that the employee list is sorted before performing a binary search
    private void ensureSorted() {

        // Sort the employee list only if it has not already been sorted
        if (sortedEmployees == null) {
            sortedEmployees = MergeSorter.sort(employees);
        }
    }

    // Collects information about a new employee and adds the record to the lists
    private void addRecord() {

        // Ask the user to enter the new employee's name
        String name = view.askNewName();

        // Check whether an employee with the same name already exists
        if (nameExists(name)) {
            view.showMessage("An employee with that name already exists. Record not added.");
            return;
        }

        // Ask the user to select the employee's management type
        ManagerType managerType = view.askManagerType();

        // Ask the user to select the employee's department
        Department department = view.askDepartment();

        // Create a new Employee object using the information provided
        Employee employee = new Employee(name, managerType, department);

        // Add the employee to the main employee list
        employees.add(employee);

        // Store the new employee separately to track records added during the session
        newRecords.add(employee);

        // Update the sorted list to include the newly added employee
        // This keeps the list ready for future binary searches
        sortedEmployees = MergeSorter.sort(employees);

        // Display a success message and show the new records
        view.showMessage("Record added successfully.");
        view.showNewRecords(newRecords);
    }

    // Checks whether an employee with the given name already exists
    private boolean nameExists(String name) {

        // Loop through all employees in the main list
        for (Employee e : employees) {

            // Compare employee names without considering uppercase or lowercase differences
            if (e.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        // Return false if no employee with the same name is found
        return false;
    }

    // Builds the employee hierarchy using a binary tree
    // Selects employees according to their management rank, starting with the most senior
    private void buildAndShowTree() {

        // Check whether there are enough employee records to build the tree
        if (employees.size() < TREE_SIZE) {
            view.showMessage("At least " + TREE_SIZE + " records are needed to build the tree.");
            return;
        }

        // Create a new EmployeeTree object
        EmployeeTree tree = new EmployeeTree();

        // Tracks how many employees have been inserted into the tree
        int inserted = 0;

        // Get all management types in their defined order
        // Principal comes first and Staff comes last
        for (ManagerType type : ManagerType.values()) {

            // Check every employee to find those with the current management type
            for (Employee e : employees) {

                // Insert matching employees until the tree contains 20 employees
                if (e.getManagerType() == type && inserted < TREE_SIZE) {
                    tree.insert(e);
                    inserted++;
                }
            }
        }

        // Display the binary tree levels, height and total number of nodes
        view.showTree(tree.levelOrder(), tree.height(), tree.size());
    }
}
