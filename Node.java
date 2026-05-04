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
public class Node {
     int itemCode;
    String itemName;
    int quantity;
    Node left, right;

    public Node(int code, String name, int qty) {
        this.itemCode = code;
        this.itemName = name;
        this.quantity = qty;
        left = right = null;
    }
    
}
