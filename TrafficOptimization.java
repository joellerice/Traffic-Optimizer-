import java.util.*;

public class TrafficOptimization
{

   private static double mainDelay;
   private static int mainProb;
   private static double mapleDelay;
   private static int mapleProb;
   
   private static Intersection testSubject;
   
   private static boolean run = true;
      
   public static void main (String [] arg)
   {
      Scanner input = new Scanner(System.in);
      
      System.out.println("What is the INITIAL number of time increments Main street stays green while Maple street is red?");
      mainDelay = input.nextInt();
      
      System.out.println("What is the probability a car enters Main street each time increment?");
      mainProb = input.nextInt();
      
      System.out.println("What is the INITIAL number of time increments Maple street stays green while Main street is red?");
      mapleDelay = input.nextInt();
      
      System.out.println("What is the probability a car enters Maple street each time increment?");
      mapleProb = input.nextInt();
      
      testSubject = new Intersection(mainDelay, mainProb, mapleDelay, mapleProb);
   
      int count = 1;
   
      while(run == true)     
      {
         System.out.println("Round " + count + ": The reccommended delays per street are " + testSubject.getMapleDelay() + " for Maple and " + testSubject.getMainDelay() + " for Main, the delays having a fitness of " + testSubject.getFitness() + " (on a scale of 0-200)");
         System.out.println("Would you like to continue to optimize the intersection? y / n");
         if(input.next().equals("n"))
            run = false;
         testSubject = testSubject.mutate();
         count++;
      }
   }
}