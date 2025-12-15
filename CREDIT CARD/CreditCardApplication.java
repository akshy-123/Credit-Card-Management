import java.util.*;

public class CreditCardApplication {
    
    // Customer class to hold applicant information
    static class Customer {
        private String name;
        private String email;
        private double salary;
        private int age;
        private int creditScore;
        private String employmentStatus;
        
        public Customer(String name, String email, double salary, int age, 
                       int creditScore, String employmentStatus) {
            this.name = name;
            this.email = email;
            this.salary = salary;
            this.age = age;
            this.creditScore = creditScore;
            this.employmentStatus = employmentStatus;
        }
        
        // Getters
        public String getName() { return name; }
        public String getEmail() { return email; }
        public double getSalary() { return salary; }
        public int getAge() { return age; }
        public int getCreditScore() { return creditScore; }
        public String getEmploymentStatus() { return employmentStatus; }
    }
    
    // ApplicationResult class to hold decision details
    static class ApplicationResult {
        private boolean approved;
        private List<String> reasons;
        private double creditLimit;
        private String applicantName;
        
        public ApplicationResult(boolean approved, List<String> reasons, 
                               double creditLimit, String applicantName) {
            this.approved = approved;
            this.reasons = reasons;
            this.creditLimit = creditLimit;
            this.applicantName = applicantName;
        }
        
        // Getters
        public boolean isApproved() { return approved; }
        public List<String> getReasons() { return reasons; }
        public double getCreditLimit() { return creditLimit; }
        public String getApplicantName() { return applicantName; }
    }
    
    // CreditCard class to hold card details
    static class CreditCard {
        private String cardNumber;
        private String cardHolder;
        private String expiryDate;
        private String cvv;
        private double creditLimit;
        
        public CreditCard(String cardNumber, String cardHolder, String expiryDate, 
                         String cvv, double creditLimit) {
            this.cardNumber = cardNumber;
            this.cardHolder = cardHolder;
            this.expiryDate = expiryDate;
            this.cvv = cvv;
            this.creditLimit = creditLimit;
        }
        
        // Getters
        public String getCardNumber() { return cardNumber; }
        public String getCardHolder() { return cardHolder; }
        public String getExpiryDate() { return expiryDate; }
        public String getCvv() { return cvv; }
        public double getCreditLimit() { return creditLimit; }
        
        public void displayCardDetails() {
            System.out.println("\n========== CREDIT CARD DETAILS ==========");
            System.out.println("Card Number: " + formatCardNumber(cardNumber));
            System.out.println("Card Holder: " + cardHolder);
            System.out.println("Expiry Date: " + expiryDate);
            System.out.println("CVV: " + cvv);
            System.out.println("Credit Limit: $" + String.format("%.2f", creditLimit));
            System.out.println("=========================================\n");
        }
        
        private String formatCardNumber(String number) {
            return number.replaceAll("(.{4})", "$1 ").trim();
        }
    }
    
    // Main evaluation method
    public static ApplicationResult evaluateApplication(Customer customer) {
        boolean approved = true;
        List<String> reasons = new ArrayList<>();
        double creditLimit = 0;
        
        // Condition 1: Minimum salary requirement ($25,000)
        if (customer.getSalary() < 25000) {
            approved = false;
            reasons.add("Annual salary must be at least $25,000");
        }
        
        // Condition 2: Minimum age requirement (18 years)
        if (customer.getAge() < 18) {
            approved = false;
            reasons.add("Applicant must be at least 18 years old");
        }
        
        // Condition 3: Minimum credit score (600)
        if (customer.getCreditScore() < 600) {
            approved = false;
            reasons.add("Credit score must be at least 600");
        }
        
        // Condition 4: Valid employment status
        if (customer.getEmploymentStatus().equalsIgnoreCase("unemployed")) {
            approved = false;
            reasons.add("Valid employment status required");
        }
        
        // Calculate credit limit based on salary and credit score
        if (approved) {
            if (customer.getCreditScore() >= 750 && customer.getSalary() >= 75000) {
                creditLimit = 15000;
            } else if (customer.getCreditScore() >= 700 && customer.getSalary() >= 50000) {
                creditLimit = 10000;
            } else if (customer.getCreditScore() >= 650 && customer.getSalary() >= 35000) {
                creditLimit = 5000;
            } else {
                creditLimit = 2500;
            }
        }
        
        return new ApplicationResult(approved, reasons, creditLimit, customer.getName());
    }
    
    // Generate credit card details
    public static CreditCard generateCreditCard(Customer customer, double creditLimit) {
        Random random = new Random();
        
        // Generate 16-digit card number starting with 4 (Visa)
        String cardNumber = "4" + String.format("%015d", 
            Math.abs(random.nextLong() % 1000000000000000L));
        
        // Generate expiry date (3 years from now)
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.YEAR, 3);
        int month = calendar.get(Calendar.MONTH) + 1;
        int year = calendar.get(Calendar.YEAR) % 100;
        String expiryDate = String.format("%02d/%02d", month, year);
        
        // Generate 3-digit CVV
        String cvv = String.format("%03d", random.nextInt(900) + 100);
        
        return new CreditCard(cardNumber, customer.getName().toUpperCase(), 
                            expiryDate, cvv, creditLimit);
    }
    
    // Display card services
    public static void displayCardServices() {
        System.out.println("\n========== CREDIT CARD SERVICES ==========");
        System.out.println("1. 🎁 Rewards Program");
        System.out.println("   - Earn 2% cashback on all purchases");
        System.out.println();
        System.out.println("2. 🛡️ Fraud Protection");
        System.out.println("   - 24/7 monitoring and zero liability");
        System.out.println();
        System.out.println("3. ✈️ Travel Insurance");
        System.out.println("   - Complimentary travel insurance coverage");
        System.out.println();
        System.out.println("4. 📱 Mobile Banking");
        System.out.println("   - Manage your card through our app");
        System.out.println();
        System.out.println("5. 🎫 Concierge Service");
        System.out.println("   - Premium concierge available 24/7");
        System.out.println();
        System.out.println("6. 🏪 Purchase Protection");
        System.out.println("   - Extended warranty on purchases");
        System.out.println("==========================================\n");
    }
    
    // Main method for testing
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CREDIT CARD APPLICATION SYSTEM ===\n");
        
        // Get customer information
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Annual Salary: $");
        double salary = scanner.nextDouble();
        
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        
        System.out.print("Enter Credit Score (300-850): ");
        int creditScore = scanner.nextInt();
        
        scanner.nextLine(); // Consume newline
        System.out.print("Enter Employment Status (employed/self-employed/unemployed): ");
        String employment = scanner.nextLine();
        
        // Create customer object
        Customer customer = new Customer(name, email, salary, age, creditScore, employment);
        
        // Evaluate application
        ApplicationResult result = evaluateApplication(customer);
        
        // Display result
        System.out.println("\n========================================");
        if (result.isApproved()) {
            System.out.println("✅ APPLICATION APPROVED!");
            System.out.println("========================================");
            System.out.println("Congratulations " + result.getApplicantName() + "!");
            System.out.println("Your credit card application has been approved.");
            
            // Generate and display card
            CreditCard card = generateCreditCard(customer, result.getCreditLimit());
            card.displayCardDetails();
            
            // Ask if user wants to view services
            System.out.print("Would you like to view card services? (yes/no): ");
            String viewServices = scanner.nextLine();
            if (viewServices.equalsIgnoreCase("yes")) {
                displayCardServices();
            }
            
        } else {
            System.out.println("❌ APPLICATION DENIED");
            System.out.println("========================================");
            System.out.println("We regret to inform you that your application");
            System.out.println("has been denied for the following reason(s):\n");
            for (String reason : result.getReasons()) {
                System.out.println("- " + reason);
            }
            System.out.println("========================================\n");
        }
        
        scanner.close();
    }
}