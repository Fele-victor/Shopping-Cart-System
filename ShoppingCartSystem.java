package com.javapractice;
import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingCartSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ===== PRODUCT CATALOG SETUP =====
        // Using parallel ArrayLists to store product information
        ArrayList<String> productNames = new ArrayList<>();
        ArrayList<Double> productPrices = new ArrayList<>();
        ArrayList<Integer> productStock = new ArrayList<>();

        // Hard-coded product catalog
        productNames.add("Rice");
        productPrices.add(500.0);
        productStock.add(20);

        productNames.add("Beans");
        productPrices.add(300.0);
        productStock.add(15);

        productNames.add("Milk");
        productPrices.add(1200.0);
        productStock.add(10);

        productNames.add("Bread");
        productPrices.add(450.0);
        productStock.add(25);

        productNames.add("Eggs");
        productPrices.add(800.0);
        productStock.add(30);

        productNames.add("Sugar");
        productPrices.add(600.0);
        productStock.add(18);

        productNames.add("Oil");
        productPrices.add(1500.0);
        productStock.add(12);

        productNames.add("Salt");
        productPrices.add(200.0);
        productStock.add(40);

        // ===== SHOPPING CART SETUP =====
        // Using parallel ArrayLists to store cart information
        ArrayList<String> cartProductNames = new ArrayList<>();
        ArrayList<Integer> cartQuantities = new ArrayList<>();
        ArrayList<Double> cartPrices = new ArrayList<>();

        // ===== MAIN PROGRAM LOOP =====
        boolean running = true;

        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║   WELCOME TO THE SHOPPING CART SYSTEM     ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();

        while (running) {
            // Display menu
            System.out.println("┌────────────────────────────────────────────┐");
            System.out.println("│              MAIN MENU                     │");
            System.out.println("├────────────────────────────────────────────┤");
            System.out.println("│  1. View all products                      │");
            System.out.println("│  2. Add item to cart                       │");
            System.out.println("│  3. Remove item from cart                  │");
            System.out.println("│  4. View cart                              │");
            System.out.println("│  5. Checkout                               │");
            System.out.println("│  6. Exit                                   │");
            System.out.println("└────────────────────────────────────────────┘");
            System.out.print("Enter your choice (1-6): ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\n❌ ERROR: Please enter a valid number!\n");
                continue;
            }

            System.out.println();

            // ===== MENU OPTION HANDLING =====
            switch (choice) {

                // OPTION 1: VIEW ALL PRODUCTS
                case 1:
                    System.out.println("╔════════════════════════════════════════════════════════════╗");
                    System.out.println("║                    PRODUCT CATALOG                         ║");
                    System.out.println("╠════╦══════════════════╦═══════════════╦═══════════════════╣");
                    System.out.println("║ ID ║ Product Name     ║ Price (₦)     ║ Stock Available   ║");
                    System.out.println("╠════╬══════════════════╬═══════════════╬═══════════════════╣");

                    for (int i = 0; i < productNames.size(); i++) {
                        System.out.printf("║ %-2d ║ %-16s ║ ₦%-12.2f ║ %-17d ║%n",
                            (i + 1),
                            productNames.get(i),
                            productPrices.get(i),
                            productStock.get(i));
                    }

                    System.out.println("╚════╩══════════════════╩═══════════════╩═══════════════════╝");
                    System.out.println();
                    break;

                // OPTION 2: ADD ITEM TO CART
                case 2:
                    System.out.println("╔════════════════════════════════════════════╗");
                    System.out.println("║          ADD ITEM TO CART                  ║");
                    System.out.println("╚════════════════════════════════════════════╝");

                    // Display products with IDs
                    for (int i = 0; i < productNames.size(); i++) {
                        System.out.printf("%d. %s - ₦%.2f (Stock: %d)%n",
                            (i + 1),
                            productNames.get(i),
                            productPrices.get(i),
                            productStock.get(i));
                    }

                    System.out.print("\nEnter product ID: ");
                    int productId = 0;
                    try {
                        productId = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ ERROR: Invalid product ID!\n");
                        break;
                    }

                    // Validate product ID
                    if (productId < 1 || productId > productNames.size()) {
                        System.out.println("❌ ERROR: Product ID does not exist!\n");
                        break;
                    }

                    int productIndex = productId - 1;

                    System.out.print("Enter quantity: ");
                    int quantity = 0;
                    try {
                        quantity = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ ERROR: Invalid quantity!\n");
                        break;
                    }

                    // Validate quantity
                    if (quantity <= 0) {
                        System.out.println("❌ ERROR: Quantity must be greater than zero!\n");
                        break;
                    }

                    // Check stock availability
                    if (quantity > productStock.get(productIndex)) {
                        System.out.printf("❌ ERROR: Insufficient stock! Only %d units available.%n%n",
                            productStock.get(productIndex));
                        break;
                    }

                    // Add to cart or update existing item
                    String selectedProduct = productNames.get(productIndex);
                    double selectedPrice = productPrices.get(productIndex);

                    // Check if product already in cart
                    int cartIndex = -1;
                    for (int i = 0; i < cartProductNames.size(); i++) {
                        if (cartProductNames.get(i).equals(selectedProduct)) {
                            cartIndex = i;
                            break;
                        }
                    }

                    if (cartIndex != -1) {
                        // Update existing cart item
                        int newQuantity = cartQuantities.get(cartIndex) + quantity;
                        cartQuantities.set(cartIndex, newQuantity);
                    } else {
                        // Add new item to cart
                        cartProductNames.add(selectedProduct);
                        cartQuantities.add(quantity);
                        cartPrices.add(selectedPrice);
                    }

                    // Update stock
                    productStock.set(productIndex, productStock.get(productIndex) - quantity);

                    System.out.printf("✅ SUCCESS: %d x %s added to cart!%n%n", quantity, selectedProduct);
                    break;

                // OPTION 3: REMOVE ITEM FROM CART
                case 3:
                    System.out.println("╔════════════════════════════════════════════╗");
                    System.out.println("║        REMOVE ITEM FROM CART               ║");
                    System.out.println("╚════════════════════════════════════════════╝");

                    if (cartProductNames.isEmpty()) {
                        System.out.println("❌ Your cart is empty!\n");
                        break;
                    }

                    // Display cart items
                    for (int i = 0; i < cartProductNames.size(); i++) {
                        System.out.printf("%d. %s - Quantity: %d%n",
                            (i + 1),
                            cartProductNames.get(i),
                            cartQuantities.get(i));
                    }

                    System.out.print("\nEnter item number to remove: ");
                    int removeId = 0;
                    try {
                        removeId = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ ERROR: Invalid item number!\n");
                        break;
                    }

                    // Validate item number
                    if (removeId < 1 || removeId > cartProductNames.size()) {
                        System.out.println("❌ ERROR: Item number does not exist in cart!\n");
                        break;
                    }

                    int removeIndex = removeId - 1;

                    System.out.print("Enter quantity to remove (or 0 to remove all): ");
                    int removeQuantity = 0;
                    try {
                        removeQuantity = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ ERROR: Invalid quantity!\n");
                        break;
                    }

                    // Validate remove quantity
                    if (removeQuantity < 0) {
                        System.out.println("❌ ERROR: Quantity cannot be negative!\n");
                        break;
                    }

                    String removedProduct = cartProductNames.get(removeIndex);
                    int currentCartQuantity = cartQuantities.get(removeIndex);

                    // If 0 or quantity >= current quantity, remove entire item
                    if (removeQuantity == 0 || removeQuantity >= currentCartQuantity) {
                        removeQuantity = currentCartQuantity;

                        // Return stock
                        for (int i = 0; i < productNames.size(); i++) {
                            if (productNames.get(i).equals(removedProduct)) {
                                productStock.set(i, productStock.get(i) + removeQuantity);
                                break;
                            }
                        }

                        // Remove from cart
                        cartProductNames.remove(removeIndex);
                        cartQuantities.remove(removeIndex);
                        cartPrices.remove(removeIndex);

                        System.out.printf("✅ SUCCESS: %s removed from cart!%n%n", removedProduct);
                    } else {
                        // Reduce quantity
                        cartQuantities.set(removeIndex, currentCartQuantity - removeQuantity);

                        // Return stock
                        for (int i = 0; i < productNames.size(); i++) {
                            if (productNames.get(i).equals(removedProduct)) {
                                productStock.set(i, productStock.get(i) + removeQuantity);
                                break;
                            }
                        }

                        System.out.printf("✅ SUCCESS: %d x %s removed from cart!%n%n",
                            removeQuantity, removedProduct);
                    }
                    break;

                // OPTION 4: VIEW CART
                case 4:
                    System.out.println("╔════════════════════════════════════════════════════════════════════╗");
                    System.out.println("║                        YOUR SHOPPING CART                          ║");
                    System.out.println("╚════════════════════════════════════════════════════════════════════╝");

                    if (cartProductNames.isEmpty()) {
                        System.out.println("Your cart is empty. Start shopping!\n");
                        break;
                    }

                    System.out.println("┌────┬──────────────────┬──────────┬─────────────┬────────────────┐");
                    System.out.println("│ No │ Product Name     │ Quantity │ Price (₦)   │ Subtotal (₦)  │");
                    System.out.println("├────┼──────────────────┼──────────┼─────────────┼────────────────┤");

                    double cartTotal = 0.0;

                    for (int i = 0; i < cartProductNames.size(); i++) {
                        double itemSubtotal = cartQuantities.get(i) * cartPrices.get(i);
                        cartTotal += itemSubtotal;

                        System.out.printf("│ %-2d │ %-16s │ %-8d │ ₦%-10.2f │ ₦%-13.2f │%n",
                            (i + 1),
                            cartProductNames.get(i),
                            cartQuantities.get(i),
                            cartPrices.get(i),
                            itemSubtotal);
                    }

                    System.out.println("└────┴──────────────────┴──────────┴─────────────┴────────────────┘");
                    System.out.printf("                                   CART TOTAL: ₦%.2f%n", cartTotal);
                    System.out.println();
                    break;

                // OPTION 5: CHECKOUT
                case 5:
                    System.out.println("╔════════════════════════════════════════════════════════════════════╗");
                    System.out.println("║                            CHECKOUT                                ║");
                    System.out.println("╚════════════════════════════════════════════════════════════════════╝");

                    if (cartProductNames.isEmpty()) {
                        System.out.println("❌ Your cart is empty! Add items before checking out.\n");
                        break;
                    }

                    System.out.println("\n                        PURCHASE SUMMARY                            ");
                    System.out.println("┌────┬──────────────────┬──────────┬─────────────┬────────────────┐");
                    System.out.println("│ No │ Product Name     │ Quantity │ Price (₦)   │ Subtotal (₦)  │");
                    System.out.println("├────┼──────────────────┼──────────┼─────────────┼────────────────┤");

                    double checkoutTotal = 0.0;

                    for (int i = 0; i < cartProductNames.size(); i++) {
                        double itemSubtotal = cartQuantities.get(i) * cartPrices.get(i);
                        checkoutTotal += itemSubtotal;

                        System.out.printf("│ %-2d │ %-16s │ %-8d │ ₦%-10.2f │ ₦%-13.2f │%n",
                            (i + 1),
                            cartProductNames.get(i),
                            cartQuantities.get(i),
                            cartPrices.get(i),
                            itemSubtotal);
                    }

                    System.out.println("└────┴──────────────────┴──────────┴─────────────┴────────────────┘");
                    System.out.println();
                    System.out.printf("                        Subtotal: ₦%.2f%n", checkoutTotal);
                    System.out.printf("                    FINAL TOTAL: ₦%.2f%n", checkoutTotal);
                    System.out.println();
                    System.out.println("════════════════════════════════════════════════════════════════════");
                    System.out.println("           ✅ PAYMENT SUCCESSFUL! THANK YOU FOR SHOPPING!           ");
                    System.out.println("════════════════════════════════════════════════════════════════════");
                    System.out.println();

                    // Clear the cart
                    cartProductNames.clear();
                    cartQuantities.clear();
                    cartPrices.clear();

                    break;

                // OPTION 6: EXIT
                case 6:
                    System.out.println("════════════════════════════════════════════════════════════════════");
                    System.out.println("         Thank you for using the Shopping Cart System!              ");
                    System.out.println("                     Goodbye!                                       ");
                    System.out.println("════════════════════════════════════════════════════════════════════");
                    running = false;
                    break;

                default:
                    System.out.println("❌ ERROR: Invalid choice! Please select 1-6.\n");
            }
        }

        scanner.close();
    }
}

/*
 * ============================================================================
 *                          SAMPLE OUTPUT
 * ============================================================================
 *
 * ╔════════════════════════════════════════════╗
 * ║   WELCOME TO THE SHOPPING CART SYSTEM     ║
 * ╚════════════════════════════════════════════╝
 *
 * ┌────────────────────────────────────────────┐
 * │              MAIN MENU                     │
 * ├────────────────────────────────────────────┤
 * │  1. View all products                      │
 * │  2. Add item to cart                       │
 * │  3. Remove item from cart                  │
 * │  4. View cart                              │
 * │  5. Checkout                               │
 * │  6. Exit                                   │
 * └────────────────────────────────────────────┘
 * Enter your choice (1-6): 1
 *
 * ╔════════════════════════════════════════════════════════════╗
 * ║                    PRODUCT CATALOG                         ║
 * ╠════╦══════════════════╦═══════════════╦═══════════════════╣
 * ║ ID ║ Product Name     ║ Price (₦)     ║ Stock Available   ║
 * ╠════╬══════════════════╬═══════════════╬═══════════════════╣
 * ║ 1  ║ Rice             ║ ₦500.00       ║ 20                ║
 * ║ 2  ║ Beans            ║ ₦300.00       ║ 15                ║
 * ║ 3  ║ Milk             ║ ₦1200.00      ║ 10                ║
 * ║ 4  ║ Bread            ║ ₦450.00       ║ 25                ║
 * ║ 5  ║ Eggs             ║ ₦800.00       ║ 30                ║
 * ║ 6  ║ Sugar            ║ ₦600.00       ║ 18                ║
 * ║ 7  ║ Oil              ║ ₦1500.00      ║ 12                ║
 * ║ 8  ║ Salt             ║ ₦200.00       ║ 40                ║
 * ╚════╩══════════════════╩═══════════════╩═══════════════════╝
 *
 * Enter your choice (1-6): 2
 *
 * ╔════════════════════════════════════════════╗
 * ║          ADD ITEM TO CART                  ║
 * ╚════════════════════════════════════════════╝
 * 1. Rice - ₦500.00 (Stock: 20)
 * 2. Beans - ₦300.00 (Stock: 15)
 * 3. Milk - ₦1200.00 (Stock: 10)
 * 4. Bread - ₦450.00 (Stock: 25)
 * 5. Eggs - ₦800.00 (Stock: 30)
 * 6. Sugar - ₦600.00 (Stock: 18)
 * 7. Oil - ₦1500.00 (Stock: 12)
 * 8. Salt - ₦200.00 (Stock: 40)
 *
 * Enter product ID: 1
 * Enter quantity: 5
 * ✅ SUCCESS: 5 x Rice added to cart!
 *
 * Enter your choice (1-6): 4
 *
 * ╔════════════════════════════════════════════════════════════════════╗
 * ║                        YOUR SHOPPING CART                          ║
 * ╚════════════════════════════════════════════════════════════════════╝
 * ┌────┬──────────────────┬──────────┬─────────────┬────────────────┐
 * │ No │ Product Name     │ Quantity │ Price (₦)   │ Subtotal (₦)  │
 * ├────┼──────────────────┼──────────┼─────────────┼────────────────┤
 * │ 1  │ Rice             │ 5        │ ₦500.00     │ ₦2500.00       │
 * └────┴──────────────────┴──────────┴─────────────┴────────────────┘
 *                                    CART TOTAL: ₦2500.00
 *
 * Enter your choice (1-6): 5
 *
 * ╔════════════════════════════════════════════════════════════════════╗
 * ║                            CHECKOUT                                ║
 * ╚════════════════════════════════════════════════════════════════════╝
 *
 *                         PURCHASE SUMMARY
 * ┌────┬──────────────────┬──────────┬─────────────┬────────────────┐
 * │ No │ Product Name     │ Quantity │ Price (₦)   │ Subtotal (₦)  │
 * ├────┼──────────────────┼──────────┼─────────────┼────────────────┤
 * │ 1  │ Rice             │ 5        │ ₦500.00     │ ₦2500.00       │
 * └────┴──────────────────┴──────────┴─────────────┴────────────────┘
 *
 *                         Subtotal: ₦2500.00
 *                     FINAL TOTAL: ₦2500.00
 *
 * ════════════════════════════════════════════════════════════════════
 *            ✅ PAYMENT SUCCESSFUL! THANK YOU FOR SHOPPING!
 * ════════════════════════════════════════════════════════════════════
 *
 */
