public class savingsaccount {

   private int term;
    private int monthsRemaining;
    private double interestRate;
    private double balance;

    public savingsaccount(int termInMonths) {
        if (termInMonths < 1 || termInMonths > 60) {
            System.out.println("Invalid term. Term must be between 1 and 60 months.");
            this.term = 0;
        } else {
            this.term = termInMonths;
            this.monthsRemaining = termInMonths;
            calculateInterestRate();
        }
    }

    private void calculateInterestRate() {
        if (term >= 1 && term <= 11) {
            this.interestRate = 0.005;
        } else if (term >= 12 && term <= 23) {
            this.interestRate = 0.010;
        } else if (term >= 24 && term <= 35) {
            this.interestRate = 0.015;
        } else if (term >= 36 && term <= 47) {
            this.interestRate = 0.020;
        } else if (term >= 48 && term <= 60) {
            this.interestRate = 0.025;
        }
    }

    public void simulateMonth() {
        if (monthsRemaining > 0) {
            // Menghitung bunga dan menambahkan ke saldo
            double monthlyInterest = this.balance * this.interestRate;
            this.balance += monthlyInterest;
            this.monthsRemaining--;

            System.out.printf("Sisa bulan: %d, Saldo baru: %.2f\n", this.monthsRemaining, this.balance);
        } else {
            System.out.println("Obligasi sudah jatuh tempo.");
        }
    }
}
    