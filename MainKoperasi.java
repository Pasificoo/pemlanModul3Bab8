public class MainKoperasi {
    public static void main(String[] args) {
        Invoice inv1 = new Invoice("Kopi", 2, 5000); // 10.000
        Invoice inv2 = new Invoice("Gula", 1, 15000); // 15.000
        Invoice[] listBelanja = {inv1, inv2};

        Employee emp = new Employee(101, "Budi", 5000000, listBelanja);
        emp.displayInfo();
    }
}