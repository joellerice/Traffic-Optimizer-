import java.util.*;
import java.lang.Iterable;

public class MyQueue1<anyType> implements Queueable1<anyType>, Iterable<anyType>
{
   ArrayList<anyType> arr;
   public MyQueue1()
   {
      arr = new ArrayList<anyType>();
   }
  
   @Override  
   public boolean isEmpty()
   {
      return arr.isEmpty();
   }
 
   @Override    
   public void add(anyType x)
   {
      arr.add(x);
   }
  
   @Override  
   public anyType remove()
   {
      if(!arr.isEmpty())
      {
         anyType x = arr.get(0);
         arr.remove(0);
         return x;
      }
      else
         return null;
   }  
  
   @Override  
   public anyType peek()
   {
      if(!arr.isEmpty())
      {
         return arr.get(0);
      }
      else
         return null;
   } 
  
   @Override  
   public anyType getLast()
   {
      if(!arr.isEmpty())
      {
         return arr.get(size() - 1);
      }
      else
         return null;
   }       
 
   @Override  
   public int size()
   {
      return arr.size();
   }   
    
   @Override  
   public void clear()
   {
      for(int i = 0; i < arr.size(); i++)
      {
         arr.remove(i);
         i--;
      } 
   }
   
    @Override
    public Iterator<anyType> iterator() 
    {
        return arr.iterator(); 
    }
    
    @Override
    public String toString()
    {
      String poopy= "[";
      for(int i = 0; i < arr.size(); i++)
      {
         if(i != arr.size() - 1)
            poopy += arr.get(i) + ", ";
         else
            poopy += arr.get(i);
      } 
      return poopy += "]";
    }
}