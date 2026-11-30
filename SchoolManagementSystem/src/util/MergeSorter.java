
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.ArrayList;
import java.util.List;
import model.Employee;

// Class responsible for sorting employees alphabetically using Merge Sort
public class MergeSorter {

    // Sorts the employee list from A-Z based on employee names
    // Returns a new sorted list without changing the original list
    public static List<Employee> sort(List<Employee> list) {

        // Base case: a list with 0 or 1 employees is already sorted
        // This condition stops the recursive calls
        if (list.size() <= 1) {
            return new ArrayList<>(list);
        }

        // Find the middle position to divide the list into two halves
        int middle = list.size() / 2;

        // Recursively sort the left half of the list
        List<Employee> left = sort(list.subList(0, middle));

        // Recursively sort the right half of the list
        List<Employee> right = sort(list.subList(middle, list.size()));

        // Merge both sorted halves into one sorted list
        return merge(left, right);
    }

    // Combines two sorted lists into a single sorted list
    private static List<Employee> merge(List<Employee> left, List<Employee> right) {

        // Create a new list to store the sorted employees
        List<Employee> result = new ArrayList<>();

        // Index used to track the current position in the left list
        int i = 0;

        // Index used to track the current position in the right list
        int j = 0;

        // Compare employees from both lists while neither list is empty
        while (i < left.size() && j < right.size()) {

            // Compare employee names alphabetically, ignoring uppercase and lowercase
            // The <= condition keeps equal names in their original relative order
            if (left.get(i).getName().compareToIgnoreCase(right.get(j).getName()) <= 0) {

                // Add the employee from the left list if their name comes first
                result.add(left.get(i));
                i++;

            } else {

                // Add the employee from the right list if their name comes first
                result.add(right.get(j));
                j++;
            }
        }

        // Add any remaining employees from the left list
        // This happens when the right list has been fully processed
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }

        // Add any remaining employees from the right list
        // This happens when the left list has been fully processed
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        // Return the final merged and sorted list
        return result;
    }
}
