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
    }
    // ADD: It puts a new Item in the list
    public void add(Coursework c) {
        items.add(c);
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
               return true;
           }
       }
       return false;
   }
}

