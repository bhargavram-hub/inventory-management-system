
/*
    ===================== INVENTORY.JAVA – CO CONCEPT SUMMARY =====================

    ✔ CO1 – Basic Programming Constructs  
        - Uses variables, loops (for-each), condition checks (if)

    ✔ CO2 – Algorithmic Techniques  
        - Linear search algorithm used in searchProduct()

    ✔ CO3 – Advanced Problem Solving  
        - Not directly used here (will appear in RecursionHelper)

    ✔ CO4 – OOP Principles & Modular Design  
        - Encapsulation (private fields, getters)
        - Abstraction (helper methods)
        - Modular class design (separate Product & Inventory classes)

    ✔ CO5 – Extensible OOP Architecture  
        - Uses object interactions between Inventory and Product
        - JSON serialization via Product class (OOP-based design)

    ✔ CO6 – Robust, Scalable Java Application  
        - File I/O (Paths, Files, DirectoryStream)
        - Exception handling (try-catch)
        - Collections (ArrayList)
        - Data persistence via JSON files

    ===============================================================================
*/

import java.util.*; 
import java.nio.file.*; 
import java.nio.charset.StandardCharsets; 
import java.io.*;

// CO4: Demonstrates modular design using a separate Inventory class to handle data management
// CO6: Uses collections, exception handling, and file I/O for robust application behavior
public class Inventory {

    // CO6: Uses Java Collections (ArrayList) to manage dynamic product data
    private ArrayList<Product> products = new ArrayList<>();

    // CO6: Uses Path & Files API for scalable file I/O
    private final Path dataDir = Paths.get("data");

    // CO6: Constructor handles loading with exception handling for robustness
    public Inventory() {
        try {
            loadAllFromFiles();
        } catch (Exception e) {
            System.out.println("Warning: Couldn't load files.");
        }
    }

    // CO4: Encapsulation — helper method to manage file paths
    private Path getFilePath(String id) {
        return dataDir.resolve(id.replaceAll("[^A-Za-z0-9_-]", "_") + ".json");
    }

    // CO6: File I/O + Collections + Exception Handling — reading all product files
    public void loadAllFromFiles() throws IOException {
        products.clear();

        if (!Files.exists(dataDir))
            Files.createDirectories(dataDir);

        DirectoryStream<Path> stream = Files.newDirectoryStream(dataDir, "*.json");

        for (Path p : stream) {
            String content = new String(Files.readAllBytes(p), StandardCharsets.UTF_8);

            try {
                products.add(Product.fromJson(content)); // CO5: Uses abstraction from another class
            } catch (Exception e) {
                System.out.println("Invalid JSON: " + p.getFileName());
            }
        }
    }

    // CO6: Writing JSON data to disk
    public void saveProduct(Product p) {
        try {
            if (!Files.exists(dataDir))
                Files.createDirectories(dataDir);

            Files.write(getFilePath(p.getId()), p.toJson().getBytes(StandardCharsets.UTF_8));

        } catch (Exception e) {
            System.out.println("Error saving product: " + p.getId());
        }
    }

    // CO6: Uses exception handling + file delete operations
    public void deleteProductFile(String id) {
        try {
            Files.deleteIfExists(getFilePath(id));
        } catch (Exception e) {
            System.out.println("Could not delete file");
        }
    }

    // CO4: OOP principle — adding products through a method
    // CO6: Exception handling for duplicate IDs
    public void addProduct(Product p) {
        for (Product pr : products)
            if (pr.getId().equals(p.getId()))
                throw new RuntimeException("Duplicate ID!");
        products.add(p);
        saveProduct(p);
    }

    // CO4 & CO6: Removing products safely from both memory and disk
    public void removeProduct(String id) {
        Product p = searchProduct(id);
        products.remove(p);
        deleteProductFile(id);
    }

    // CO2: Searching algorithm (linear search) to find product
    // CO6: Throws runtime exception when product doesn't exist
    public Product searchProduct(String id) {
        for (Product p : products)
            if (p.getId().equals(id))
                return p;
        throw new RuntimeException("Product not found!");
    }

    // CO4: Updating object state via encapsulated setter
    public void updateQuantity(String id, int qty) {
        Product p = searchProduct(id);
        p.setQuantity(qty);
        saveProduct(p);
    }

    // CO4: Returns a copy for safe encapsulation — prevents modification outside class
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }
}
