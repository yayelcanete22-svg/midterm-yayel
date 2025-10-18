/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermcanete;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
        EmployeeStack stack = new EmployeeStack();

        stack.push(new Employee(1, "Yel", 50000));
        stack.push(new Employee(2, "Bob", 60000));
        stack.push(new Employee(3, "Chings", 55000));

        System.out.println("Stack contents:");
        stack.displayStack();

        System.out.println("\nPopping top employee:");
        Employee popped = stack.pop();
        if (popped != null) popped.display();

        System.out.println("\nStack after pop:");
        stack.displayStack();
    }
}



