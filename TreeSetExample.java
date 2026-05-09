package mappack;
import java.util.*; 
public class TreeSetExample {
	public static void main(String args[]){  
		  //Creating and adding elements  
		  TreeSet<String> al=new TreeSet<String>();  
		  al.add("Ravi");  
		  al.add("Vijay");  
		  al.add("Ravi");  
		  al.add("Ajay");  
		  al.add("Aryan"); 
		  al.add("sanjay"); 
		  //Traversing elements  
		  Iterator<String> itr=al.iterator();  
		  while(itr.hasNext()){  
		   System.out.println(itr.next());  
		  }  
		  
		  System.out.println("Traversing element through Iterator in descending order");  
	         Iterator i=al.descendingIterator();  
	         while(i.hasNext())  
	         {  
	             System.out.println(i.next());  
	         }  
		  
	         System.out.println("Lowest Value: "+al.pollFirst());    
	         System.out.println("Highest Value: "+al.pollLast());   
	         
	         
	         System.out.println("Initial Set: "+al);  
	           
	         System.out.println("Reverse Set: "+al.descendingSet());  
	           
	         System.out.println("Head Set: "+al.headSet("aryan", true));  
	          
	         System.out.println("SubSet: "+al.subSet("ajay", false, "sanjay", true));  
	           
	         System.out.println("TailSet: "+al.tailSet("ravi", false));  
	         
		 }  

}
