
/*
    ===================== PRODUCT.JAVA – CO CONCEPT SUMMARY =====================

    ✔ CO1 – Basic Programming Constructs  
        - Uses variables, constructors, getters, setters, string operations

    ✔ CO2 – Algorithmic Techniques  
        - Uses regex pattern matching (Pattern + Matcher) for JSON parsing

    ✔ CO3 – Not used directly (no recursion here)

    ✔ CO4 – OOP Principles  
        - Encapsulation (private fields, public getters/setters)
        - Constructor validation
        - toString() overriding (polymorphism concept)

    ✔ CO5 – Abstraction & API Usage  
        - Uses Java regex (Pattern, Matcher) — abstraction for parsing
        - JSON conversion handled through methods (OOP data handling)

    ✔ CO6 – Robustness via Exceptions  
        - Input validation using IllegalArgumentException
        - Throws exceptions for missing JSON fields
        - Safe parsing techniques

    ===============================================================================
*/

import java.util.regex.*;

public class Product {

    // CO4: Encapsulation — private fields
    private String id, name;
    private int quantity;
    private double price;

    // CO1 & CO6: Constructor validation + basic constructs
    public Product(String id, String name, int quantity, double price) {
        if (!id.matches("[A-Za-z0-9_-]+"))
            throw new IllegalArgumentException("Invalid ID");   // CO6: validation exception

        this.id = id.trim();
        this.name = name.trim();
        this.quantity = quantity;
        this.price = price;
    }

    // CO4: Encapsulation (Getters & Setters)
    public String getId(){return id;}
    public String getName(){return name;}
    public int getQuantity(){return quantity;}
    public double getPrice(){return price;}
    public void setQuantity(int qty){quantity = qty;}

    // CO4: Polymorphism via toString() override
    @Override 
    public String toString(){
        return "ID: " + id + " | Name: " + name + " | Qty: " + quantity + " | Price: " + price;
    }

    // CO5: Abstraction — converting object into JSON text
    public String toJson(){
        return "{\"id\":\"" + id + "\",\"name\":\"" + name + "\",\"quantity\":" + quantity + ",\"price\":" + price + "}";
    }

    // CO2: Regex-based parsing algorithm
    // CO6: Throws exceptions for invalid JSON structure
    public static Product fromJson(String json) throws Exception {

        java.util.regex.Pattern idP    = java.util.regex.Pattern.compile("\"id\" *: *\"(.*?)\"");
        java.util.regex.Pattern nameP  = java.util.regex.Pattern.compile("\"name\" *: *\"(.*?)\"");
        java.util.regex.Pattern qtyP   = java.util.regex.Pattern.compile("\"quantity\" *: *(\\d+)");
        java.util.regex.Pattern priceP = java.util.regex.Pattern.compile("\"price\" *: *(\\d+(?:\\.\\d+)?)");

        java.util.regex.Matcher m;

        m = idP.matcher(json);
        if(!m.find()) throw new Exception("Missing ID");
        String id = m.group(1);

        m = nameP.matcher(json);
        if(!m.find()) throw new Exception("Missing Name");
        String name = m.group(1);

        m = qtyP.matcher(json);
        if(!m.find()) throw new Exception("Missing Quantity");
        int qty = Integer.parseInt(m.group(1));

        m = priceP.matcher(json);
        if(!m.find()) throw new Exception("Missing Price");
        double price = Double.parseDouble(m.group(1));

        return new Product(id, name, qty, price);
    }
}
