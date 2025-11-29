import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PolicyApps {

    private static final double RATE = 0.08;   // 8% interest

    // Method 1: Calculate Maturity Value
    public static double calculateMaturityValue(double investmentAmount, int yearsInForce) {
        return investmentAmount * Math.pow(1 + RATE, yearsInForce);
    }

    // Method 2: Print high-value policies
    public static void findHighValuePolicies(List<PolicyHolder> list) {
        System.out.println("\n--- High Value Policies (Amount > 1,00,000) ---");
        boolean found = false;

        for (PolicyHolder p : list) {
            if (p.getInvestmentAmount() > 100000) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No high-value policies found.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<PolicyHolder> policies = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== POLICY MANAGEMENT MENU =====");
            System.out.println("1. Add Policy");
            System.out.println("2. Display All Policies");
            System.out.println("3. Display High Value Policies");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: // Add Policy
                    System.out.print("Enter Policy ID: ");
                    String id = sc.next();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Investment Amount: ");
                    double amount = sc.nextDouble();

                    System.out.print("Enter Years In Force: ");
                    int years = sc.nextInt();

                    // create object
                    PolicyHolder ph = new PolicyHolder(id, name, amount, years);
                    policies.add(ph);

                    System.out.println("Policy Added Successfully!");
                    break;

                case 2: // Display all policies
                    if (policies.isEmpty()) {
                        System.out.println("No Policies Found!");
                    } else {
                        System.out.println("\n--- All Policies ---");
                        for (PolicyHolder p : policies) {
                            double maturity = calculateMaturityValue(
                                                p.getInvestmentAmount(),
                                                p.getYearsInForce());
                            System.out.println(p + " | Maturity Value = " + maturity);
                        }
                    }
                    break;

                case 3: // High value policies
                    findHighValuePolicies(policies);
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
                    break;
            }

        } while (choice != 4);

        sc.close();
    }
}

// Policy Holder Class
class PolicyHolder {
    private String policyId;
    private String name;
    private double investmentAmount;
    private int yearsInForce;

    public PolicyHolder(String policyId, String name, double investmentAmount, int yearsInForce) {
        this.policyId = policyId;
        this.name = name;
        this.investmentAmount = investmentAmount;
        this.yearsInForce = yearsInForce;
    }

    public String getPolicyId() { return policyId; }
    public String getName() { return name; }
    public double getInvestmentAmount() { return investmentAmount; }
    public int getYearsInForce() { return yearsInForce; }

    @Override
    public String toString() {
        return "[ID :" + policyId +
               ", Name :" + name +
               ", Amount :" + investmentAmount +
               ", Years :" + yearsInForce + "]";
    }
}
