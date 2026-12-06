/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignmentmanager;

/**
 *
 * A piece of coursework with a title, module, due date and status.
 * @author Alex Sharma
 */
public class Coursework implements Displayable {
    protected String title;
    protected String module;
    protected String dueDate;
    protected String status;
    
    public Coursework(String title, String module, String dueDate, String status) {
        this.title = title;
        this.module = module;
        this.dueDate = dueDate;
        this.status = status;
        
    }
    public String getTitle() {return title;}
    public String getModule() {return module;}
    public String getDueDate() {return dueDate;}
    public String getStatus() {return status;}
    
    public void setStatus(String status) {this.status = status;}
    
    //this returns all the details as one line of text
    public String displayDetails() {
        return title + " | " + module + " | " + dueDate + " | " + status;
    }
}
