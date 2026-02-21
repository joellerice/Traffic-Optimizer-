public class Intersection
{
   private double mainDelay;
   private int mainProb;
   private double mapleDelay;
   private int mapleProb;

   private int totalCars;  //total
   private int carsThru; //total
   private int percentageThru;  //total
   
   private int mainQueueMax; //main street in single increment
   private int mapleQueueMax;  //maple street in single increment
   
   private double percentSimilarMax;  //the percentage of how similar the queue ^^ sizes are
   private double fitness;  //percentageThru + percentageSimilarMax
    
   private static double varyByRate(double rate, double n) 
   {
      double variation = (n * (Math.random()*rate/100.0));
      if(Math.random() < .5 || (n - variation <= 0))
         return n + variation;
      return  n - variation;
   }
   
   public Intersection(double mD, int mP, double maD, int maP)
   {
      mainDelay = mD;
      mainProb = mP;
      mapleDelay = maD;
      mapleProb = maP;
      simulation();
   }

   public void simulation()
   {
      MyQueue1<String> main = new MyQueue1();
      MyQueue1<String> maple = new MyQueue1();
      int count = 0;
      
      int mainMax = 0;
      int mapleMax = 0;
      totalCars = 0;
      
      for(int k = 0; k < mainDelay; k++)
      {
         System.out.println("Main Street  (GREEN): " + main.toString());
         System.out.println("Maple Street  (RED): " + maple.toString());
            
         if((int)(Math.random()*100) < mainProb)
         {
            main.add(randLetter());
            totalCars++;
         }
         
         if((int)(Math.random()*100) < mapleProb)
         {
            maple.add(randLetter());
            totalCars++;
         }
               
         if(!main.isEmpty())
         {
            main.remove();
            count++;
         }
         
         if(main.size() > mainMax) mainMax = main.size();
         if(maple.size() > mapleMax) mapleMax = maple.size();
      }
         
      System.out.println("*****LIGHT CHANGES*****");
         
      for(int j = 0; j < mapleDelay; j++)
      {
         System.out.println("Main Street  (RED): " + main.toString());
         System.out.println("Maple Street   (GREEN): " + maple.toString());
            
         if((int)(Math.random()*100) < mainProb)
         {
            main.add(randLetter());
            totalCars++;
         }
         
         if((int)(Math.random()*100) < mapleProb)
         {
            maple.add(randLetter());
            totalCars++;
         }
               
         if(!maple.isEmpty())
         {
            maple.remove();
            count++;
         }
            
         if(main.size() > mainMax) mainMax = main.size();
         if(maple.size() > mapleMax) mapleMax = maple.size();
      }
      
      mainQueueMax = mainMax;
      mapleQueueMax = mapleMax;
      carsThru = count;    
      
      double avg = (mainQueueMax + mapleQueueMax) / 2.0;
      
      if (avg == 0) {
         percentSimilarMax = 100;
      } else {
         double percentDiff = (Math.abs(mainQueueMax - mapleQueueMax) / avg) * 100.0;
         percentSimilarMax = 100.0 - percentDiff;
         if (percentSimilarMax < 0) percentSimilarMax = 0;
      }
      
      percentageThru = (int) Math.round((carsThru * 100.0) / totalCars);
      fitness = percentSimilarMax + percentageThru;
   }
      
   public Intersection mutate()
   {
      Intersection[] mutateArray = new Intersection[10];
      mutateArray[0] = this;
      double target = mutateArray[0].getFitness();
      Intersection result = mutateArray[0];
      
      for(int i = 1; i < 10; i++)
      {
         mutateArray[i] = new Intersection(varyByRate(5.0,this.mainDelay), this.mainProb, varyByRate(5.0, this.mapleDelay), this.mapleProb);
         if(mutateArray[i].getFitness() > target)
         {
            result = mutateArray[i];
            target = mutateArray[i].getFitness();
         }
      }
      
      return result;
   }   
   
   public static String randLetter()
   {
      int num = (int)(Math.random()*26);
      if(Math.random()< 0.5)
         return "" + (char)('a'+ num);
      return "" + (char)('A' + num);
   }
   
   public double getMainDelay()
   {
      return mainDelay;
   }
   
   public int getMainProb()
   {
      return mainProb;
   }
   
   public double getMapleDelay()
   {
      return mapleDelay;
   }
   
   public int getMapleProb()
   {
      return mapleProb;
   }
   
   public double getFitness()
   {
      return fitness;
   }
     
}