package mappack;
import java.util.*; 
public class VectorExample {
	public static void main(String args[]) {  
        //Create a vector  
        Vector<String> vec = new Vector<String>();  
        //Adding elements using add() method of List  
        vec.add("Tiger");  
        vec.add("Lion");  
        vec.add("Dog");  
        vec.add("Elephant");  
        //Adding elements using addElement() method of Vector  
        vec.addElement("Rat");  
        vec.addElement("Cat");  
        
          
        System.out.println("Elements are: "+vec);  
        
        //Check size and capacity  
        System.out.println("Size is: "+vec.size());  
        System.out.println("Default capacity is: "+vec.capacity());  
        System.out.println("Size is: "+vec.size()); 
        vec.addElement("bear"); 
        vec.addElement("Deer");
        //Display Vector elements again  
        System.out.println("Elements are: "+vec); 
        System.out.println("Default capacity is: "+vec.capacity()); 
        //Checking if Tiger is present or not in this vector         
          if(vec.contains("Tiger"))  
          {  
             System.out.println("Tiger is present at the index " +vec.indexOf("Tiger"));  
          }  
          else  
          {  
             System.out.println("Tiger is not present in the list.");  
          }  
          //Get the first element  
        System.out.println("The first animal of the vector is = "+vec.firstElement());   
        //Get the last element  
        System.out.println("The last animal of the vector is = "+vec.lastElement());   
     }  
        
        
        
        
        
     }  


