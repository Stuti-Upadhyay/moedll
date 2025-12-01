/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week3;
/**
 *
 * @author User
 */
public class StudentModel {
    private String LMUID;
    private String FullName;
    private String Program;
    private int Contact;
    private int Age;
    
    public StudentModel(String LMUID, String FullName,String Program, int Contact, int Age) {
       this.LMUID = LMUID;
       this.FullName = FullName;
       this.Program = Program;
       this.Contact = Contact;
       this.Age = Age;
    }
    
    public String getLMUID(){
        return LMUID;
    }
    
    public String getFullName(){
        return FullName;
    }
    
    public String getProgram(){
        return Program;
    }
    
    public int getContact(){
        return Contact;
    }
    
    public int getAge(){
        return Age;
    }
    
    public void setLMUID(String LMUID){
        this.LMUID = LMUID;
    }
    
    public void setFullName(String FullName){
        this.FullName = FullName;
    }
    
    public void setProgram(String Program){
        this.Program = Program;
    }
    
    public void setContact(int Contact){
        this.Contact = Contact;
    }
    
    public void setAge(int Age){
        this.Age = Age;
    }
    
        
}
