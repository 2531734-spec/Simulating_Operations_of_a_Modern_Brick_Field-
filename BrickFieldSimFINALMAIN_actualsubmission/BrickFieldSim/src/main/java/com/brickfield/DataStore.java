package com.brickfield;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Keeps all the data in memory and fills it with sample data when the program starts.
public class DataStore {

    public static final ObservableList<User> users = FXCollections.observableArrayList();
    public static final ObservableList<Material> materials = FXCollections.observableArrayList();
    public static final ObservableList<Batch> batches = FXCollections.observableArrayList();
    public static final ObservableList<Movement> movements = FXCollections.observableArrayList();
    public static final ObservableList<CatalogItem> catalog = FXCollections.observableArrayList();
    public static final ObservableList<Order> orders = FXCollections.observableArrayList();

    static {
        // ---------- Users ----------
        users.add(new User("2431417", "1234", "Tahmid Rafsan Khan", "Inventory Manager"));

        User s1 = new User("2431417", "1234", "Tahmid Rafsan Khan", "Supplier");
        s1.setCompany("Coal and Clay Traders");
        s1.setAddress("Uttara, Dhaka");
        s1.setPhone("01711111111");
        s1.setEmail("rafsan@supply.com");
        s1.setCategories("Clay,Coal");
        users.add(s1);

        // ---------- Inventory ----------
        materials.add(new Material("Clay", "Clay", "truckload", 40));
        materials.add(new Material("Coal", "Coal", "ton", 120));
        materials.add(new Material("Sand", "Sand", "truckload", 25));
        materials.add(new Material("Firewood", "Firewood", "ton", 15));
        materials.add(new Material("Bricks Grade A", "Finished Brick", "pcs", 1500));
        materials.add(new Material("Bricks Grade B", "Finished Brick", "pcs", 800));

        batches.add(new Batch("B1", "Moulding", 5000));
        batches.add(new Batch("B2", "Drying", 4000));
        batches.add(new Batch("B3", "Firing", 3000));
        batches.add(new Batch("B4", "Finished", 2000));

        // ---------- Supplier catalog ----------
        catalog.add(new CatalogItem("2431989", "Coal", "Coal", "ton", 12000, 200));
        catalog.add(new CatalogItem("2431989", "Clay", "Clay", "truckload", 3500, 60));

        // ---------- Purchase orders ----------
        orders.add(new Order("PO-101", "2431989", "Coal", 50,
                LocalDate.of(2026, 11, 20), LocalDate.of(2026, 12, 10), 12000));
        orders.add(new Order("PO-102", "2431989", "Clay", 20,
                LocalDate.of(2026, 11, 22), LocalDate.of(2026, 12, 15), 3500));
        orders.add(new Order("PO-103", "2431989", "Coal", 500,
                LocalDate.of(2026, 11, 25), LocalDate.of(2026, 12, 20), 12000));
    }

    public static User findUser(String id) {
        for (User u : users) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public static Material findMaterial(String name) {
        for (Material m : materials) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    // Orders of one supplier that are still waiting for an answer.
    public static List<Order> pendingOrdersFor(String supplierId) {
        List<Order> list = new ArrayList<>();
        for (Order o : orders) {
            if (o.getSupplierId().equals(supplierId) && o.getStatus().equals("Pending")) {
                list.add(o);
            }
        }
        return list;
    }

    public static CatalogItem findCatalogItem(String supplierId, String name) {
        for (CatalogItem c : catalog) {
            if (c.getSupplierId().equals(supplierId) && c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }
}
