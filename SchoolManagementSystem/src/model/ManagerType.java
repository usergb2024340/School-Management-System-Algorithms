/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package model;
// Enum that defines the different management positions in the school
public enum ManagerType {
    
     // Available management positions, each with a readable label
    PRINCIPAL("Principal"),
    VICE_PRINCIPAL("Vice Principal"),
    HEAD_OF_DEPARTMENT("Head of Department"),
    TEAM_LEAD("Team Lead"),
    STAFF("Staff");

    
    // Stores the display name for each manager type
    private final String label;

    
    // Constructor: assigns a readable label to each enum value
    ManagerType(String label) { this.label = label; }

    // Getter method returns the readable label of the manager type
    public String getLabel() { return label; }

    // Converts a text value in the ManagerType and Checks both the label 
    //and enum name, ignoring uppercase/lowercase differences
    //Returns null if the text doesn't match any manager type
    public static ManagerType fromString(String text) {
        for (ManagerType m : values()) {
            if (m.label.equalsIgnoreCase(text.trim()) || m.name().equalsIgnoreCase(text.trim())) {
                return m;
            }
        }
        return null;
    }
// Overrides the default toString method to return the readable label
    @Override
    public String toString() { return label; }
}