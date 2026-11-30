/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package model;

// Enum that defines the different departments within the school
public enum Department {
     // Available school departments, each with a readable label
    ADMISSIONS("Admissions"),
    FINANCE("Finance"),
    HUMAN_RESOURCES("Human Resources"),
    IT("IT Department"),
    MARKETING("Marketing and Communications"),
    OPERATIONS("School Operations"),
    STUDENT_SERVICES("Student Services");

    // Stores the display name of each department
    private final String label;

    // Constructor to assign a readable label to each department
    Department(String label) { this.label = label; }
    
    // Getter method: returns the readable department name
    public String getLabel() { return label; }

    
    // Converts a text value into its corresponding Department enum
    // Checks both the department label and enum name, ignoring uppercase/lowercase differences
    // Returns null if the text does not match any available department
    public static Department fromString(String text) {
        for (Department d : values()) {
            if (d.label.equalsIgnoreCase(text.trim()) || d.name().equalsIgnoreCase(text.trim())) {
                return d;
            }
        }
        return null;
    }
// Overrides the default toString method to return the readable department name
    @Override
    public String toString() { return label; }
}