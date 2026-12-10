import controller.*;
import dao.*;
import service.*;

public class Main {
    public static void main(String[] args) {
        ProductDao dao = new InMemProductDao();
        ProductService service = new ProductServiceImplementation(dao);
        ProductController controller = new ProductController(service);

        System.out.println("--- 1. Create ---");
        System.out.println(controller.handleCreate(new CreateProductRequest("NB-001", "Notebook", 3.99, 10)));

        System.out.println("--- 2. Duplicate SKU ---");
        try {
            System.out.println(controller.handleCreate(new CreateProductRequest("NB-001", "Notebook", 3.99, 10)));
        } catch (Exception e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("--- 3. Get and List ---");
        controller.handleCreate(new CreateProductRequest("PN-001", "Pen", 1.50, 50));
        System.out.println(controller.handleGet("NB-001"));
        System.out.println(controller.handleList());

        System.out.println("--- 4. Restock ---");
        System.out.println(controller.handleRestock("NB-001", 5));   // 15

        System.out.println("--- 5. Purchase ---");
        System.out.println(controller.handlePurchase("NB-001", 3));  // 12

        System.out.println("--- 6. Insufficient stock ---");
        try {
            System.out.println(controller.handlePurchase("NB-001", 100));
        } catch (Exception e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println(controller.handleGet("NB-001"));          // still 12

        System.out.println("--- 7. Delete ---");
        System.out.println(controller.handleDelete("NB-001"));
        System.out.println(controller.handleDelete("NB-001"));       // not found
    }
}