
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package view;

// Enum that defines the available options in the application menu
public enum MenuOption {

    // Each menu option has a number and a display label
    SORT(1, "SORT"),
    SEARCH(2, "SEARCH"),
    ADD_RECORDS(3, "ADD RECORDS"),
    CREATE_BINARY_TREE(4, "Create a binary tree"),
    EXIT(5, "EXIT");

    // Stores the number and display label assigned to each menu option
    private final int number;
    private final String label;

    // Constructor: assigns a number and label to each menu option
    MenuOption(int number, String label) {
        this.number = number;
        this.label = label;
    }

    // Getter method: returns the menu option number
    public int getNumber() {
        return number;
    }

    // Getter method: returns the display label of the menu option
    public String getLabel() {
        return label;
    }

    // Finds and returns the menu option that matches the selected number
    // Returns null if the number does not match any available option
    public static MenuOption fromNumber(int number) {

        // Loop through all available menu options
        for (MenuOption option : values()) {

            // Check whether the current option has the requested number
            if (option.number == number) {
                return option;
            }
        }

        // If no matching menu option was found
        return null;
    }
}
