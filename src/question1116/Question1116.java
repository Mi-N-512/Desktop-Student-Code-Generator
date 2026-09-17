/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package question1116;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Question1116 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     
        String stuname = "";
        String stunum = "";
        String flet= "";
        String sss = "";
        int spacepos =0;
        int randnum =0;
        int surlength = 0;
        int len = 0;
        stuname = JOptionPane.showInputDialog("Enter the name with a space between the first name and surname ");
        flet = stuname.substring(0, 2).toUpperCase();
        
        len = stuname.length();
        surlength = len-1 - stuname.indexOf(" ");
        if (surlength <5) {
            sss ="XXX";
        } else {
            sss = stuname.substring(len-3).toUpperCase();
        }
 
       randnum = (int) (Math.random()*899 + 100);
        
        stunum = flet +sss + randnum + "2021";
        JOptionPane.showMessageDialog(null,"The student number is " + stunum);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
