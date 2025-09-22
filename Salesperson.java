import java.util.ArrayList;

class Salesperson {
    private String name;
    private String PhoneNumber;
    private ArrayList<Invoice> Invoices;

    public Salesperson(String name, String PhoneNumber) {
        this.name = name;
        this.PhoneNumber = PhoneNumber;
         this.Invoices = new ArrayList<>();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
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