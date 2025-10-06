  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package echinqueuearray;

/**
 *
 * @author Admin
 */
public class Student {
   private int Id;
   private String Name;
   private String Program;

    public Student(int Id, String Name, String Program) {
        this.Id = Id;
        this.Name = Name;
        this.Program = Program;
    }

    public int getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public String getProgram() {
        return Program;
    }

    @Override
    public String toString() {
        return "Student{" + "Id=" + Id + ", Name=" + Name + ", Program=" + Program + '}';
    }

    
       
}
