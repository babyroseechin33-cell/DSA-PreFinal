/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package echinqueuearray;

/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        QueueArray queue = new QueueArray(5);
        queue.enqueue(new Student(1, "John", "CS"));
        queue.enqueue(new Student(2, "Alice", "Math"));
        queue.enqueue(new Student(3, "Bob", "Engineering"));
        
        System.out.println("Queue");
        queue.printQueue();
        
        System.out.println("Dequeued student: " + queue.dequeue());
        
        System.out.println("Queue after dequeue:");
        queue.printQueue();
        
    }
    
}
