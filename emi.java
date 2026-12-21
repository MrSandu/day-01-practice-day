public class emi {
     public static void main(String[] args) {

        double p = 10000;
        double r = 12;
        int t = 1;

        double amount = p;

        for (int i = 1; i <= t * 12; i++) {
            amount = amount + (amount * r / 1200);
            System.out.println("\namount ="+amount);

        }

        double ci = amount - p;

        System.out.println("Principal = " + p);
        System.out.println("Compound Interest = " + ci);
        System.out.println("Total Amount = " + amount);
    }
    
}
