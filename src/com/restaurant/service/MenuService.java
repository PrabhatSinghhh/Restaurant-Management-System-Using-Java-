package com.restaurant.service;

import com.restaurant.model.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MenuService {

    private List<MenuItem> menuList;

    // 🔹 Constructor
    public MenuService() {
        menuList = new ArrayList<>();
        loadDefaultMenu();
    }

    // 🔹 Load default items
    private void loadDefaultMenu() {
        menuList.add(new MenuItem(1, "Pizza", 250));
        menuList.add(new MenuItem(2, "Burger", 120));
        menuList.add(new MenuItem(3, "Pasta", 180));
        menuList.add(new MenuItem(4, "Cold Drink", 60));
    }

    // 🔹 Display Menu
    public void displayMenu() {
        System.out.println("\n====== MENU ======");

        if (menuList.isEmpty()) {
            System.out.println("Menu is empty!");
            return;
        }

        for (MenuItem item : menuList) {
            item.displayItem();
        }
    }

    // 🔹 Add new item
    public void addItem(MenuItem item) {
        if (item == null) {
            System.out.println("Invalid item!");
            return;
        }

        // check duplicate ID
        for (MenuItem m : menuList) {
            if (m.getId() == item.getId()) {
                System.out.println("Item with same ID already exists!");
                return;
            }
        }

        menuList.add(item);
    }

    // 🔹 Remove item
    public boolean removeItem(int id) {
        for (MenuItem item : menuList) {
            if (item.getId() == id) {
                menuList.remove(item);
                return true;
            }
        }
        return false;
    }

    // 🔹 Update item
    public boolean updateItem(int id, String newName, double newPrice) {
        for (MenuItem item : menuList) {
            if (item.getId() == id) {
                item.setName(newName);
                item.setPrice(newPrice);
                return true;
            }
        }
        return false;
    }

    // 🔹 Get item by ID
    public MenuItem getItemById(int id) {
        for (MenuItem item : menuList) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    // 🔹 Search item by name
    public List<MenuItem> searchByName(String keyword) {
        List<MenuItem> result = new ArrayList<>();

        for (MenuItem item : menuList) {
            if (item.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(item);
            }
        }

        return result;
    }

    // 🔹 Check if menu is empty
    public boolean isEmpty() {
        return menuList.isEmpty();
    }

    // 🔹 Get full menu list
    public List<MenuItem> getMenuList() {
        return menuList;
    }

    // 🔹 Clear menu (admin use)
    public void clearMenu() {
        menuList.clear();
        System.out.println("Menu cleared!");
    }

    // 🔹 Print searched items
    public void displaySearchResults(List<MenuItem> items) {
        if (items.isEmpty()) {
            System.out.println("No items found!");
            return;
        }

        System.out.println("\nSearch Results:");
        for (MenuItem item : items) {
            item.displayItem();
        }
    }

    // 🔹 Sort menu by price (ascending)
    public void sortByPrice() {
        menuList.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
        System.out.println("Menu sorted by price!");
    }

    // 🔹 Sort menu by name
    public void sortByName() {
        menuList.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        System.out.println("Menu sorted by name!");
    }
}
