public class Employee implements Payable {
    private Integer registrationNumber;
    private String name;
    private Integer salaryPerMonth;
    private Invoice[] invoices;

    public Employee(Integer registrationNumber, String name, Integer salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    @Override
    public double getPayableAmount() {
        double totalInvoice = 0;
        for (Invoice inv : invoices) {
            totalInvoice += inv.getPayableAmount();
        }
        return salaryPerMonth - totalInvoice;
    }

    public void displayInfo() {
        System.out.println("Employee: " + name + " (ID: " + registrationNumber + ")");
        System.out.println("Salary per Month: " + salaryPerMonth);
        System.out.println("Belanjaan:");
        for (Invoice inv : invoices) {
            System.out.println("- " + inv.getProductName() + ": " + inv.getPayableAmount());
        }
        System.out.println("Gaji Bersih: " + getPayableAmount());
    }
}