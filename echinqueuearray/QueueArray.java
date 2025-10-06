/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package echinqueuearray;

/**
 *
 * @author Admin
 */
public class QueueArray {
    private Student[] array;
    private int front;
    private int rear;
    private int size;
    
public QueueArray(int capacity){
    array = new Student[capacity];
    front = 0;
    rear = 0;
    size = 0;
}

public void enqueue(Student student){
    if (size == array.length){
        System.out.println("Queue is full. Cannot add more students.");
        return;
    }
    array[rear] = student;
    rear = (rear + 1) % array.length;
    size++;
}

public Student dequeue(){
    if (size ==0){
        System.out.println("Queue is empty. No student to remove.");
        return null;
    }
    Student student = array[front];
    array[front] = null;
    front = (front + 1) % array.length;
    size--;
    return student;
}
public Student peek(){
    if (size == 0){
        System.out.println("Queue is empty");
        return null;
    }
    return array[front];
}

public boolean isEmpty(){
    return size == 0;
}

public boolean isFull(){
    return size == array.length;
}

public void printQueue(){
    if (size == 0){
        System.out.println("Queue is empty");
        return;
    }
    int temp = front;
    for (int i = 0; i < size; i++){
        System.out.print(array[temp] + " ");
        temp = (temp + 1)% array.length;
    }
    System.out.println();
}
}
