package com.pluralsight.models;

public class Supplier {
    private int supplierId;
    private String companyName;
    private String contactName;
    private String country;

    public Supplier(int supplierId, String companyName, String contactName, String country) {
        this.supplierId = supplierId;
        this.companyName = companyName;
        this.contactName = contactName;
        this.country = country;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getContactName() {
        return contactName;
    }

    public String getCountry() {
        return country;
    }
}
