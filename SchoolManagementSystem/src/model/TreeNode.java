
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

// Class representing an individual node in the employee binary tree
public class TreeNode {

    // Stores the employee information contained in this node
    private final Employee employee;

    // References to the left and right child nodes
    private TreeNode left;
    private TreeNode right;

    // Constructor: creates a new tree node with an employee
    public TreeNode(Employee employee) {
        this.employee = employee;
    }

    // Getter method: returns the employee stored in this node
    public Employee getEmployee() {
        return employee;
    }

    // Getter method: returns the left child node
    public TreeNode getLeft() {
        return left;
    }

    // Setter method: assigns a node as the left child
    public void setLeft(TreeNode left) {
        this.left = left;
    }

    // Getter method: returns the right child node
    public TreeNode getRight() {
        return right;
    }

    // Setter method: assigns a node as the right child
    public void setRight(TreeNode right) {
        this.right = right;
    }
}
