import java.util.*;
public class areacircle{
public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
    
    System.out.print("Enter the value of the redius of the circle :");
    float redius= sc.nextFloat();
    double pi=3.14;

    double area= pi * redius * redius;

    System.out.print("THE AREA OF THE CIRCLE IS  :");
    System.out.println(area);
} 
}