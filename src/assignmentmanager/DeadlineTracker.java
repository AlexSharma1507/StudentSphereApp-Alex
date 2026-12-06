/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignmentmanager;

import java.util.ArrayList;

/**
 * It Holds all the coursework in an ArrayList and also manages it.
 * @author alexsharma
 */
public class DeadlineTracker {
    
    private ArrayList<Coursework> items;
    
    public DeadlineTracker() {
        items = new ArrayList<>();
        loadFromFile();
    }
    // ADD: It puts a new Item in the list
    public void add(Coursework c) {
        items.add(c);
        saveToFile();
    }
    //Display: This gives back the whole list
    public ArrayList<Coursework> getAll() {
        return items;
        
    }
    
   //Search: iT FINDS WHERE THE TITLE OR MODULE contains the Keyword
   public ArrayList<Coursework> search  (String keyword) {
       ArrayList<Coursework> results = new ArrayList<>();
       String word = keyword.toLowerCase();
       for (Coursework c : items) {
           if (c.getTitle().toLowerCase().contains(word)
                   || c.getModule().toLowerCase().contains(word)) {
               results.add(c);
           }
       }
       return results;
       
   }
   
   // Delete: Removes the item with this title, true if it is found
   public boolean delete(String title) {
       for (int i = 0; i< items.size(); i++) {
           if (items.get(i).getTitle().equalsIgnoreCase(title)) {
               items.remove(i);
               saveToFile();
               return true;
               
           }
       }
       return false;
   }
   // Update: can change the status of the item with this title
   public boolean updateStatus(String title, String newStatus) {
       for (Coursework c: items) {
           if (c.getTitle().equalsIgnoreCase(title)) {
               c.setStatus(newStatus);
               saveToFile();
               return true;
           }
       }
       return false;
   }
   // thius writes every assignment to assignments.txt, one in every line
public void saveToFile() {
    try {
        java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter("assignments.txt"));
        for (Coursework c : items) {
            writer.println(c.getTitle() + ";" + c.getModule() + ";" + c.getDueDate() + ";" + c.getStatus());
        }
        writer.close();
    } catch (java.io.IOException e) {
        System.out.println("Couldn't save: " + e.getMessage());
    }
}

// this reads assignments.txt and puts everything back in list
public void loadFromFile() {
    java.io.File file = new java.io.File("assignments.txt");
    if (!file.exists()) {
        return; // nothing saved yet
    }
    try {
        java.util.Scanner reader = new java.util.Scanner(file);
        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            if (!line.trim().isEmpty()) {
                String[] parts = line.split(";");
                items.add(new Coursework(parts[0], parts[1], parts[2], parts[3]));
            }
        }
        reader.close();
    } catch (java.io.FileNotFoundException e) {
        System.out.println("Could not find the file: " + e.getMessage());
    }
}
}

