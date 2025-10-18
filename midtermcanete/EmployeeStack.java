/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermcanete;

/**
 *
 * @author User
 */
public class EmployeeStack {


    private Node top;
    
    
    
    public EmployeeStack(){
        top = null;
        
    }
    
    public void push(Employee emp){
        Node newNode = new Node(emp);
        newNode.next = top;
        top = newNode;
    }
    
    
    public Employee pop() {
        if (top == null) {
            System.out.println("Stack is empty!");
            return null;
        }
        Employee popped = top.data;
        top = top.next;
        return popped;
    }

    public void displayStack() {
        Node current = top;
        while (current != null) {
            current.data.display();
            current = current.next;
        }
    }
    }
