import java.util.List;
import java.util.ArrayList;

public class PolicyApp {

    public static class PolicyHolder 
    {
        private String policyId;
        private String name;
        private Double investmentAmount;
        private Integer yearsInForce;

        public PolicyHolder(String policyId, String name, Double investmentAmount, Integer yearsInForce) {
            this.policyId = policyId;
            this.name = name;
            this.investmentAmount = investmentAmount;
            this.yearsInForce = yearsInForce;
        }

        //Getter & Setter
        public String getPolicyId() { return policyId; }
        public void setPolicyId(String policyId) { this.policyId = policyId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Double getInvestmentAmount() { return investmentAmount; }
        public void setInvestmentAmount(Double investmentAmount) { this.investmentAmount = investmentAmount; }

        public Integer getYearsInForce() { return yearsInForce; }
        public void setYearsInForce(Integer yearsInForce) { this.yearsInForce = yearsInForce; }

        @Override
        public String toString() {
            return "PolicyHolder{" +
                    "policyId='" + policyId + '\'' +
                    ", name='" + name + '\'' +
                    ", investmentAmount=" + investmentAmount +
                    ", yearsInForce=" + yearsInForce +
                    '}';
        }
    }

    public static double calculateMaturityValue(Double investmentAmount, Integer yearsInForce) {

        // Ye check karta hai ki input null ya galat to nahi hai.
        if (investmentAmount == null || yearsInForce == null || yearsInForce < 0) {
            throw new RuntimeException("Invalid input to calculateMaturityValue");
        }
        double rate = 0.08; // 8% annual return
        return investmentAmount * Math.pow(1.0 + rate, yearsInForce);
    }

    public static void findHighValuePolicies(List<PolicyHolder> listPolicyHolders) {
        System.out.println("\nHigh value policies (investmentAmount > 100,000):");
        boolean found = false;
        for (PolicyHolder p : listPolicyHolders) {
            if (p.getInvestmentAmount() != null && p.getInvestmentAmount() > 100000.0) {
                System.out.println(p);
                // Also show maturity value for convenience
                double maturity = calculateMaturityValue(p.getInvestmentAmount(), p.getYearsInForce());
                System.out.printf("  -> Expected maturity after %d years: %.2f%n", p.getYearsInForce(), maturity);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  None found.");
        }
    }

    public static void main(String[] args) {
        List<PolicyHolder> policies = new ArrayList<>();
        // Sample policies
        policies.add(new PolicyHolder("P1", "Amit Sharma", 75000.0, 5));
        policies.add(new PolicyHolder("P2", "Neha Verma", 150000.0, 10));
        policies.add(new PolicyHolder("P3", "Ravi Kumar", 250000.0, 3));
        policies.add(new PolicyHolder("P4", "Sana Patel", 90000.0, 7));

        System.out.println("All policy holders and their maturity values:");
        for (PolicyHolder p : policies) {
            System.out.println(p);
            double maturity = calculateMaturityValue(p.getInvestmentAmount(), p.getYearsInForce());
            System.out.printf("  Expected maturity after %d years: %.2f%n", p.getYearsInForce(), maturity);
        }

        // Find and print high-value policies
        findHighValuePolicies(policies);
    }
}
