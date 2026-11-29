package com.brickfield;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;

// Supplier - Goal 1: manage supplier profile
public class SupProfileController {

    @FXML private TextField tfCompany;
    @FXML private TextField tfAddress;
    @FXML private TextField tfPhone;
    @FXML private TextField tfEmail;
    @FXML private CheckBox cbClay;
    @FXML private CheckBox cbCoal;
    @FXML private CheckBox cbSand;
    @FXML private CheckBox cbFirewood;
    @FXML private Button btnEdit;
    @FXML private Button btnSave;

    private final User me = Session.user;

    @FXML
    private void initialize() {
        showProfile();
        setEditing(false);
    }

    private void showProfile() {
        tfCompany.setText(me.getCompany());
        tfAddress.setText(me.getAddress());
        tfPhone.setText(me.getPhone());
        tfEmail.setText(me.getEmail());
        cbClay.setSelected(me.hasCategory("Clay"));
        cbCoal.setSelected(me.hasCategory("Coal"));
        cbSand.setSelected(me.hasCategory("Sand"));
        cbFirewood.setSelected(me.hasCategory("Firewood"));
    }

    private void setEditing(boolean editing) {
        tfCompany.setEditable(editing);
        tfAddress.setEditable(editing);
        tfPhone.setEditable(editing);
        tfEmail.setEditable(editing);
        cbClay.setDisable(!editing);
        cbCoal.setDisable(!editing);
        cbSand.setDisable(!editing);
        cbFirewood.setDisable(!editing);
        btnSave.setDisable(!editing);
        btnEdit.setDisable(editing);
    }

    @FXML
    private void handleEdit() {
        setEditing(true);
    }

    @FXML
    private void handleSave() {
        String company = tfCompany.getText();
        String address = tfAddress.getText();
        String phone = tfPhone.getText();
        String email = tfEmail.getText();

        // validation
        if (Util.isEmpty(company) || Util.isEmpty(address) || Util.isEmpty(phone) || Util.isEmpty(email)) {
            Util.error("Company name, address, phone and email are required.");
            return;
        }
        if (!email.trim().matches("^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$")) {
            Util.error("Please enter a valid email address.");
            return;
        }
        if (!phone.trim().matches("\\d{7,15}")) {
            Util.error("Phone number must contain only digits (7 to 15 digits).");
            return;
        }

        StringBuilder cats = new StringBuilder();
        if (cbClay.isSelected()) cats.append("Clay,");
        if (cbCoal.isSelected()) cats.append("Coal,");
        if (cbSand.isSelected()) cats.append("Sand,");
        if (cbFirewood.isSelected()) cats.append("Firewood,");
        if (cats.length() == 0) {
            Util.error("Please select at least one material category.");
            return;
        }

        // verification: email / company must not clash with another supplier
        for (User u : DataStore.users) {
            if (u != me && u.getRole().equals("Supplier")) {
                if (u.getEmail().equalsIgnoreCase(email.trim())
                        || u.getCompany().equalsIgnoreCase(company.trim())) {
                    Util.error("Another supplier already uses this email or company name.");
                    return;
                }
            }
        }

        me.setCompany(company.trim());
        me.setAddress(address.trim());
        me.setPhone(phone.trim());
        me.setEmail(email.trim());
        me.setCategories(cats.substring(0, cats.length() - 1));
        setEditing(false);
        Util.info("Profile updated successfully.");
    }

    @FXML
    private void handleBack() {
        Nav.go("Dashboard.fxml");
    }
}
