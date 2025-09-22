class Invoice {
    private String InvoiceID;
    private String Date;
    private double NegotiatePrice;
    private double tax;
    private double incenseFee;
    private double totalPrice;

    private Customer customer;
    private Salesperson salesperson;

    public Invoice(String InvoiceID, String Date, double NegotiatePrice, double tax, double incenseFee,
            double totalPrice,Customer customer,Salesperson salesperson) {
        this.InvoiceID = InvoiceID;
        this.Date = Date;
        this.NegotiatePrice = NegotiatePrice;
        this.tax = tax;
        this.incenseFee = incenseFee;
        this.totalPrice = totalPrice;

        this.customer = customer;
        this.salesperson = salesperson;

        customer.addInvoices(this);
        salesperson.addInvoices(this);
    }

    public void setInvoices(String InvoiceID) {
        this.InvoiceID = InvoiceID;
    }

    public String getInvoice() {
        return InvoiceID;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public String getDate() {
        return Date;
    }

    public void getNegotiatePrice(double NegotiatePrice) {
        this.NegotiatePrice = NegotiatePrice;
    }

    public double getNegotiatePrice() {
        return NegotiatePrice;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getTax() {
        return tax;
    }

    public void setIncenseFee(double incenseFee) {
        this.incenseFee = incenseFee;
    }

    public double setIncenseFee() {
        return incenseFee;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public Customer getCustomer() {
    return customer;
}

    public Salesperson getSalesperson() {
    return salesperson;
}

}