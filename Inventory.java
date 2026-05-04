/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package project;

/**
 *
 * @author Lenovo
 */
public class Inventory {
     private Node root;

    
    public Node insert(Node node, int code, String name, int qty) {
        if (node == null)
            return new Node(code, name, qty);

        if (qty < node.quantity)
            node.left = insert(node.left, code, name, qty);
        else
            node.right = insert(node.right, code, name, qty);

        return node;
    }

    public void insertItem(int code, String name, int qty) {
        root = insert(root, code, name, qty);
    }

    
    public Node search(Node node, int code) {
        if (node == null)
            return null;

        if (node.itemCode == code)
            return node;

        Node leftResult = search(node.left, code);
        if (leftResult != null)
            return leftResult;

        return search(node.right, code);
    }

    public void searchItem(int code) {
        Node result = search(root, code);
        if (result != null)
            System.out.println("Found: " + result.itemName);
        else
            System.out.println("Item not found");
    }

 
    public void display(Node node) {
        if (node == null) return;

        display(node.left);
        System.out.println("Code: " + node.itemCode +
                ", Name: " + node.itemName +
                ", Quantity: " + node.quantity);
        display(node.right);
    }

    public void displayAll() {
        display(root);
    }

   
    public void showLowStock(Node node) {
        if (node == null) return;

        showLowStock(node.left);
        if (node.quantity < 5)
            System.out.println(node.itemName + " is LOW STOCK!");
        showLowStock(node.right);
    }

    public void showLow() {
        showLowStock(root);
    }

    
    public void increment(int code, int qty) {
        Node item = search(root, code);
        if (item != null)
            item.quantity += qty;
        else
            System.out.println("Item not found");
    }

   
    public void decrement(int code, int qty) {
        Node item = search(root, code);
        if (item != null && item.quantity >= qty)
            item.quantity -= qty;
        else
            System.out.println("Invalid operation");
    }
    
}
