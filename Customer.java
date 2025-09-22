import java.util.ArrayList;

class Customer {
    private String name;
    private String address;
    private String PhoneNumber;
    private ArrayList<Invoice> Invoices;

    public Customer(String name, String address, String PhoneNumber) {
        this.name = name;
        this.address = address;
        this.PhoneNumber = PhoneNumber;
        this.Invoices = new ArrayList<>();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setPhoneNumber(String PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public ArrayList<Invoice> getInvoices() {
        return this.Invoices;
    }

    public void addInvoices(Invoice invoices) {
        this.Invoices.add(invoices);
    }

}