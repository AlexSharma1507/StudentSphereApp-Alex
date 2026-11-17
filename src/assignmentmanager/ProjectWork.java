/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignmentmanager;

/**
 * @author Alex Sharma
 */
public class ProjectWork extends Coursework {

    private int teamSize;

    public ProjectWork(String title, String module, String dueDate, String status, int teamSize) {
        super(title, module, dueDate, status);
        this.teamSize = teamSize;
    }

    public int getTeamSize() { return teamSize; }

    // Overrides the parent version to add the team size (#polymorphism)
    @Override
    public String displayDetails() {
        return super.displayDetails() + " | Team of " + teamSize;
    }
}
