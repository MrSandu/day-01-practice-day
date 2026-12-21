public class emi {
     public static void main(String[] args) {

        double p = 100000;
        double r = 8;
        int t = 1;

        double loan = p;
        double instalmentAmount = p / (t * 12);
        double totalInterest = 0;

        for (int i = 1; i <= t * 12; i++) {
            double interest = (p * (1.0 / 12.0) * r) / 100;
            totalInterest += interest;
            System.out.println("\nInstalment:" + instalmentAmount + " Interest: " + interest + " Total: " + (instalmentAmount + interest));
            p = p - instalmentAmount;
        }
        System.out.println("Principal = " + loan);
        System.out.println("Total Interest = " + totalInterest);
        System.out.println("Total Amount = " + (loan + totalInterest));
    }
    
}
