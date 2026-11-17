/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignmentmanager;

/**
 *
 * @author alexsharma
 */
public class TrackerTest { 
    public static void main(String[] args) {
        DeadlineTracker tracker = new DeadlineTracker();
        tracker.add(new Coursework("Essay", "Maths", "20/11/2026", "Not Started"));
        tracker.add(new ProjectWork("OOP Project","OOP","04/12/2026","In Progress", 3));
        
        for (Coursework c : tracker.getAll()) {
            System.out.println(c.displayDetails());
        }
        tracker.updateStatus("Essay", "Submitted");
        tracker.delete("OOP Project");
        System.out.println(tracker.search("essay").size());
    }
    
    
}
