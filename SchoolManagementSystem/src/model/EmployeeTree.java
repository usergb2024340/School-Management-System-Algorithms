
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Class responsible for creating and managing the employee binary tree
public class EmployeeTree {

    // Stores the first node of the binary tree
    private TreeNode root;

    // Keeps track of the total number of employees inserted into the tree
    private int size = 0;

    // Inserts a new employee into the tree using level-order insertion
    // Fills the left child first, then the right child,
    // before moving to the next available position
    public void insert(Employee employee) {

        // Create a new tree node containing the employee
        TreeNode newNode = new TreeNode(employee);

        // Increase the total number of nodes in the tree
        size++;

        // Check if the tree is empty
        if (root == null) {

            // Make the new node the root of the tree
            root = newNode;
            return;
        }

        // Create a queue to keep track of nodes waiting to be checked
        Queue<TreeNode> queue = new LinkedList<>();

        // Add the root node to the queue
        queue.add(root);

        // Continue checking nodes until an empty child position is found
        while (!queue.isEmpty()) {

            // Remove and get the next node from the front of the queue
            TreeNode current = queue.poll();

            // Check whether the current node has an empty left child
            if (current.getLeft() == null) {

                // Insert the new node as the left child
                current.setLeft(newNode);
                return;
            }

            // Add the existing left child to the queue for later checking
            queue.add(current.getLeft());

            // Check whether the current node has an empty right child
            if (current.getRight() == null) {

                // Insert the new node as the right child
                current.setRight(newNode);
                return;
            }

            // Add the existing right child to the queue for later checking
            queue.add(current.getRight());
        }
    }

    // Traverses the binary tree level by level
    // Returns a list containing employees grouped by their tree levels
    public List<List<Employee>> levelOrder() {

        // Create a list to store employees from each level
        List<List<Employee>> levels = new ArrayList<>();

        // Check if the tree is empty
        if (root == null) {
            return levels;
        }

        // Create a queue to process the tree nodes in level order
        Queue<TreeNode> queue = new LinkedList<>();

        // Start the traversal from the root node
        queue.add(root);

        // Continue until all nodes have been visited
        while (!queue.isEmpty()) {

            // Store the number of nodes currently waiting at this level
            int nodesInThisLevel = queue.size();

            // Create a list to store employees belonging to the current level
            List<Employee> level = new ArrayList<>();

            // Process all nodes belonging to the current level
            for (int i = 0; i < nodesInThisLevel; i++) {

                // Remove the next node from the queue
                TreeNode node = queue.poll();

                // Add the employee stored in this node to the current level
                level.add(node.getEmployee());

                // Check if a left child exists
                if (node.getLeft() != null) {

                    // Add the left child to the queue for the next level
                    queue.add(node.getLeft());
                }

                // Check if a right child exists
                if (node.getRight() != null) {

                    // Add the right child to the queue for the next level
                    queue.add(node.getRight());
                }
            }

            // Add the completed level to the list of tree levels
            levels.add(level);
        }

        // Return all employees grouped by their tree levels
        return levels;
    }

    // Calculates the height of the binary tree
    // Height represents the number of levels in the tree
    // A tree containing only the root node has a height of 1
    public int height() {

        // Start calculating the height from the root node
        return height(root);
    }

    // Recursive helper method that calculates the height of a subtree
    private int height(TreeNode node) {

        // Base case: an empty node has a height of 0
        if (node == null) {
            return 0;
        }

        // Calculate the height of the left and right subtrees
        // Add 1 to include the current node's level
        // Math.max returns the height of the taller subtree
        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }

    // Returns the total number of nodes currently stored in the tree
    public int size() {
        return size;
    }
}
