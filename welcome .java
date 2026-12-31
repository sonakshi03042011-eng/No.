import java.util.*;
public class a {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int c=0;
    int n=(int)Math.random(); 
     int i=0;
     while(i!=n){
     System.out.println("Guess a no.");
    i=sc.nextInt();
        c++;
      if(n>i)
      System.out.println("Lower");
      else if(n<i)
      System.out.println("Higher");
      else if(n==i)
      System.out.println("Correct!");
  } 
    System.out.println("No of attempts: "+c);
  }
}