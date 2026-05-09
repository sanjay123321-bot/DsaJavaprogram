package mappack;
import java.util.*;  

public class HashMapExample1 {
	public static void main(String args[]){  
		   HashMap<Integer,String> map=new HashMap<Integer,String>();//Creating HashMap    
		   map.put(1,"Mango");  //Put elements in Map  
		   map.put(2,"Apple");    
		   map.put(3,"Banana");   
		   map.put(5,"orange");  
		   map.put(6,"plum");  
		   map.put(4,"Grapes"); 
		       
		   System.out.println("Iterating Hashmap...");  
		   for(Map.Entry m : map.entrySet()){    
		    System.out.println(m.getKey()+" "+m.getValue());    
		   }  
		   
		   System.out.println("Total Fruits: " + map.size());   
		   
		   // Iterate over all Fruit, using the keySet method.
	        for (int key : map.keySet())
	            System.out.println(key + " - " + map.get(key));
	        System.out.println();
	        int searchKey = 2;
	        if (map.containsKey(searchKey))
	            System.out.println("Found total " + map.get(searchKey) + " " + searchKey + " Fruit!\n");
	 
	        // Clear all values.
	        map.clear();
	 
	        // Equals to zero.
	        System.out.println("After clear operation, size: " + map.size());
	    }
	

		   
		   
		}  

