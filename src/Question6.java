//Parent Class: Bank
class Bank {
    // Attributes
    private String name;
    private String headofficeAddress;
    private String chairmanName;
    private int branchCount;
    private double fdInterestRate;
    private double personalLoanInterestRate;
    private double homeLoanInterestRate;

    // Constructor to initialize attributes
    public Bank(String name, String headofficeAddress, String chairmanName, int branchCount,
                double fdInterestRate, double personalLoanInterestRate, double homeLoanInterestRate) {
        this.name = name;
        this.headofficeAddress = headofficeAddress;
        this.chairmanName = chairmanName;
        this.branchCount = branchCount;
        this.fdInterestRate = fdInterestRate;
        this.personalLoanInterestRate = personalLoanInterestRate;
        this.homeLoanInterestRate = homeLoanInterestRate;
    }

    // Getters and Setters

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getHeadofficeAddress() { return headofficeAddress; }
    public void setHeadofficeAddress(String headofficeAddress) { this.headofficeAddress = headofficeAddress; }

    public String getChairmanName() { return chairmanName; }
    public void setChairmanName(String chairmanName) { this.chairmanName = chairmanName; }

    public int getBranchCount() { return branchCount; }
    public void setBranchCount(int branchCount) { this.branchCount = branchCount; }

    public double getFdInterestRate() { return fdInterestRate; }
    public void setFdInterestRate(double fdInterestRate) { this.fdInterestRate = fdInterestRate; }

    public double getPersonalLoanInterestRate() { return personalLoanInterestRate; }
    public void setPersonalLoanInterestRate(double personalLoanInterestRate) { this.personalLoanInterestRate = personalLoanInterestRate; }

    public double getHomeLoanInterestRate() { return homeLoanInterestRate; }
    public void setHomeLoanInterestRate(double homeLoanInterestRate) { this.homeLoanInterestRate = homeLoanInterestRate; }

    //Override toString() to print details
    @Override
    public String toString() {
        return "--------------------------------------------------\n" +
                "Bank Name: " + name + "\n" +
                "Head Office: " + headofficeAddress + "\n" +
                "Chairman: " + chairmanName + "\n" +
                "Branch Count: " + branchCount + "\n" +
                "FD Interest Rate: " + fdInterestRate + "%\n" +
                "Personal Loan Interest Rate: " + personalLoanInterestRate + "%\n" +
                "Home Loan Interest Rate: " + homeLoanInterestRate + "%\n" +
                "--------------------------------------------------";
    }
}

// Sub Class: SBI
class SBI extends Bank {
    public SBI(String headofficeAddress, String chairmanName, int branchCount,
               double fdRate, double plRate, double hlRate) {
        // Pass "SBI" as the name automatically
        super("State Bank of India (SBI)", headofficeAddress, chairmanName, branchCount, fdRate, plRate, hlRate);
    }
}

// Sub Class: BOI
class BOI extends Bank {
    public BOI(String headofficeAddress, String chairmanName, int branchCount,
               double fdRate, double plRate, double hlRate) {
        super("Bank of India (BOI)", headofficeAddress, chairmanName, branchCount, fdRate, plRate, hlRate);
    }
}

// 4. Sub Class: ICICI
class ICICI extends Bank {
    public ICICI(String headofficeAddress, String chairmanName, int branchCount,
                 double fdRate, double plRate, double hlRate) {
        super("ICICI Bank", headofficeAddress, chairmanName, branchCount, fdRate, plRate, hlRate);
    }
}

// Main Class to run the system
public class Question6 {
    public static void main(String[] args) {



        // Create objects
        SBI sbi = new SBI("Delhi", "A", 1000, 6.5, 10.5, 8.4);
        BOI boi = new BOI("Mumbai", "B", 1023, 6.0, 11.0, 8.6);
        ICICI icici = new ICICI("Bengaluru", "C", 900, 7.0, 10.75, 8.75);

        // Print details using the overridden toString() method
        System.out.println("Displaying Bank Details:");
        System.out.println(sbi.toString());
        System.out.println(boi.toString());
        System.out.println(icici.toString());

        // Example: Using a setter to update data
        System.out.println("\n[Update] Changing SBI Branch count...");
        sbi.setBranchCount(1001);
        System.out.println("New SBI Branch Count: " + sbi.getBranchCount());
    }
}