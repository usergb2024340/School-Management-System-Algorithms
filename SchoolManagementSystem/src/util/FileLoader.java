/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Department;
import model.Employee;
import model.ManagerType;

// Class responsible for loading employee information from a CSV file
public class FileLoader {

     // Reads the CSV file and returns a list of Employee objects
    public static List<Employee> load(String filename) throws IOException {
        // Create an empty list to store the employees
        List<Employee> employees = new ArrayList<>();
        
          // Open the file and read its contents line by line
        // Try-with-resources automatically closes the reader after use
                try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            
            // Skip the first line because it contains the CSV column headers
            reader.readLine(); // skip the header line
            String line;
            
            // Continue reading the file until there are no more lines
            while ((line = reader.readLine()) != null) {
                
                // Skip empty lines in the CSV file
                if (line.trim().isEmpty()) {
                    continue;
                }
                 // Convert the current CSV line into an Employee object
                Employee e = parseLine(line);
                
                // Add the employee to the list if the line was valid
                if (e != null) {
                    employees.add(e);
                }
            }
        }
                
     // Return the list containing all successfully loaded employees
        return employees;
    }

    // Parses a CSV line and converts its information into an Employee object
    private static Employee parseLine(String line) {
        
        // Split the CSV line into separate fields using commas
        // The -1 parameter keeps empty fields at the end of the line
        String[] parts = line.split(",", -1); // -1 keeps empty fields

        
        // Check if the line contains at least 8 fields
        // Skip the line if it does not contain enough information
        if (parts.length < 8) {
            System.out.println("Skipping invalid line: " + line);
            return null;
        }

        // Extract employee information from the CSV fields
        // Combine the first and last names into one name
        String name = parts[0].trim() + " " + parts[1].trim();
         // Get the department information from the CSV file
        String departmentText = parts[5];
        // Get the position if the row contains exactly 9 fields
        String position = (parts.length == 9) ? parts[6].trim() : "";
         // Get the job title from the second-to-last field
        String jobTitle = parts[parts.length - 2].trim();

        // Convert the department text into a Department enum value
        Department department = Department.fromString(departmentText);
        
         // Skip the employee if the department is not recognised
        if (department == null) {
            System.out.println("Skipping line, unknown department: " + line);
            return null;
        }
        
        // Create and return an Employee object using the extracted information
        // Determine the employee's management type based on their job title
        return new Employee(name, deriveManagerType(jobTitle, position), department);
    }
        // Determines the employee's ManagerType based on their job title
    private static ManagerType deriveManagerType(String jobTitle, String position) {
        // Check whether the job title matches one of the management positions
        if (jobTitle.equalsIgnoreCase("Principal")) return ManagerType.PRINCIPAL;
        if (jobTitle.equalsIgnoreCase("Vice Principal")) return ManagerType.VICE_PRINCIPAL;
        if (jobTitle.equalsIgnoreCase("Head of Department")) return ManagerType.HEAD_OF_DEPARTMENT;
        if (jobTitle.equalsIgnoreCase("Team Lead")) return ManagerType.TEAM_LEAD;
        // If no management position matches, classify the employee as Staff
        return ManagerType.STAFF;
    }
}