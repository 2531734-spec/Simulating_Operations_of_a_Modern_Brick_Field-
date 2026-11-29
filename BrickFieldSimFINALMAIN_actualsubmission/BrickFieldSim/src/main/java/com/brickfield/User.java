package com.brickfield;

public class User {
    private String id;
    private String password;
    private String name;
    private String role;
    private String company = "";
    private String address = "";
    private String phone = "";
    private String email = "";
    private String categories = ""; // comma separated, e.g. "Clay,Coal"

    public User(String id, String password, String name, String role) {
        this.id = id;
        this.password = password;
        this.name = name;
        this.role = role;
    }

    public boolean hasCategory(String c) {
        for (String s : categories.split(",")) {
            if (s.trim().equalsIgnoreCase(c)) {
                return true;
            }
        }
        return false;
    }

    public String getId() { return id; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getCompany() { return company; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getCategories() { return categories; }

    public void setCompany(String company) { this.company = company; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setCategories(String categories) { this.categories = categories; }
}
