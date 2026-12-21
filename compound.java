import java.util.*;
public class compound {
        public static void main(String[] args) {
     
        double p = 10000;
        double r = 5;
        double t = 2;

        double amount = p * Math.pow(1 + r / 100, t);
        double ci = amount - p;

        System.out.println("Principal Amount = " + p);
        System.out.println("Rate of Interest = " + r + "%");
        System.out.println("Time = " + t + " years");
        System.out.println("Compound Interest = " + ci);
        System.out.println("Total Amount = " + amount);



     }

    
}
