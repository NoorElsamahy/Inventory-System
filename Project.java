/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package project;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class Project {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try ( // TODO code application logic here
                Scanner sc = new Scanner(System.in)) {
            Inventory inv = new Inventory();
            
            int choice;
            
            do {
                System.out.println("\n1. Insert");
                System.out.println("2. Search");
                System.out.println("3. Display");
                System.out.println("4. Low Stock");
                System.out.println("5. Increment");
                System.out.println("6. Decrement");
                System.out.println("0. Exit");
                
                choice = sc.nextInt();
                
                int code, qty;
                String name;
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter Code: ");
                        code = sc.nextInt();
                        System.out.print("Enter Name: ");
                        name = sc.next();
                        System.out.print("Enter Quantity: ");
                        qty = sc.nextInt();
                        inv.insertItem(code, name, qty);
                        break;
                        
                    case 2:
                        System.out.print("Enter Code: ");
                        code = sc.nextInt();
                        inv.searchItem(code);
                        break;
                        
                    case 3:
                        inv.displayAll();
                        break;
                        
                    case 4:
                        inv.showLow();
                        break;
                        
                    case 5:
                        System.out.print("Enter Code and Quantity: ");
                        code = sc.nextInt();
                        qty = sc.nextInt();
                        inv.increment(code, qty);
                        break;
                        
                    case 6:
                        System.out.print("Enter Code and Quantity: ");
                        code = sc.nextInt();
                        qty = sc.nextInt();
                        inv.decrement(code, qty);
                        break;
                }
                
            } while (choice != 0);
        }
    }
    }
    

