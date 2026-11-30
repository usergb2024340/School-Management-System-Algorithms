/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
//Employee class
public class Employee {
    //Private attributes that store the employee's information
    private final String name;
    private final ManagerType managerType;
    private final Department department;

    
// Constructor to initialises a new Employee object with the given information
    public Employee(String name, ManagerType managerType, Department department) {
        this.name = name;
        this.managerType = managerType;
        this.department = department;
    }

// Getter method returns manager type and department
    public String getName() { return name; }
    public ManagerType getManagerType() { return managerType; }
    public Department getDepartment() { return department; }


// Overrides the default toString method 
    //to display employee information in a readable format
    @Override
    public String toString() {
        return name + " | " + managerType + " | " + department;
    }
}