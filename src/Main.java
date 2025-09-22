import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class Main {
    static int quantityProductsBought = 0;
    static double totalSalesAmount = 0.0;

    public static void main(String[] args) {

        JFrame frame = new JFrame("MiniTienda");
        JPanel panel = new JPanel();
        JButton addButton = new JButton("Agregar Producto");
        JButton listButton = new JButton("Listar Inventario");
        JButton buyButton = new JButton("Comprar Producto");
        JButton statsButton = new JButton("Estadisticas");
        JButton searchButton = new JButton("Buscar Producto");
        JButton exitButton = new JButton("Salir");

        panel.add(addButton);
        panel.add(listButton);
        panel.add(buyButton);
        panel.add(statsButton);
        panel.add(searchButton);
        panel.add(exitButton);

        frame.add(panel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        // Center the main window on screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Add product logic
        addButton.addActionListener(e -> {

            // product type logic
            Object[] options = { "Alimento", "Electrodoméstico" };
            String choice = (String) JOptionPane.showInputDialog(frame, "Seleccione el tipo de producto", "Ventana",
                    JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

            if (choice == null) {
                return;
            }

            String productType = choice;

            

            // name logic
            boolean passProductName = false;
            String productName = "";
            do {
                productName = JOptionPane.showInputDialog(frame, "Ingrese el nombre del producto:");
                if (productName == null) {
                    return;
                }
                if (productName.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "El nombre no puede estar vacío.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    passProductName = true;
                }
            } while (!passProductName);

            
            for(Product p : Product.getAllProducts()){
                if(p.getName().equalsIgnoreCase(productName)){
                    JOptionPane.showMessageDialog(frame, "El producto ya existe.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // price logic
            boolean passPrice = false;
            double productPrice = 0;
            do {
                String priceStr = JOptionPane.showInputDialog(frame, "Ingrese el precio del producto:");
                if (priceStr == null) {
                    return;
                }
                try {
                    productPrice = Double.parseDouble(priceStr);
                    if (productPrice < 0) {
                        JOptionPane.showMessageDialog(frame, "El precio no puede ser negativo.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        passPrice = true;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Precio inválido. Por favor ingrese un número.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } while (!passPrice);

            // stock logic
            boolean passStock = false;
            int productStock = 0;
            do {
                String stockStr = JOptionPane.showInputDialog(frame, "Ingrese el stock del producto:");
                if (stockStr == null) {
                    return;
                }
                try {
                    productStock = Integer.parseInt(stockStr);
                    if (productStock < 0) {
                        JOptionPane.showMessageDialog(frame, "El stock no puede ser negativo.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        passStock = true;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Stock inválido. Por favor ingrese un número entero.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } while (!passStock);

            if (productType.equals("Alimento")) {
                // weight logic
                boolean passWeight = false;
                double productWeight = 0;
                do {
                    String weightStr = JOptionPane.showInputDialog(frame, "Ingrese el peso del alimento (kg):");
                    if (weightStr == null) {
                        return;
                    }
                    try {
                        productWeight = Double.parseDouble(weightStr);
                        if (productWeight < 0) {
                            JOptionPane.showMessageDialog(frame, "El peso no puede ser negativo.", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                        } else {
                            passWeight = true;
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Peso inválido. Por favor ingrese un número.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } while (!passWeight);

                // calories logic
                boolean passCalories = false;
                double productCalories = 0;
                do {
                    String caloriesStr = JOptionPane.showInputDialog(frame,
                            "Ingrese las calorías del alimento (kcal):");
                    if (caloriesStr == null) {
                        return;
                    }
                    try {
                        productCalories = Double.parseDouble(caloriesStr);
                        if (productCalories < 0) {
                            JOptionPane.showMessageDialog(frame, "Las calorías no pueden ser negativas.", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                        } else {
                            passCalories = true;
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Calorías inválidas. Por favor ingrese un número.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } while (!passCalories);

                Food newFood = new Food(productName, productPrice, productWeight, productCalories);
                Product.addProduct(newFood, productStock);
                JOptionPane.showMessageDialog(frame, "Producto agregado exitosamente:\n" + newFood.getDescription(),
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);

            } else if (productType.equals("Electrodoméstico")) {
                // brand logic
                boolean passBrand = false;
                String productBrand = "";
                do {
                    productBrand = JOptionPane.showInputDialog(frame, "Ingrese la marca del electrodoméstico:");
                    if (productBrand == null) {
                        return;
                    }
                    if (productBrand.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "La marca no puede estar vacía.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        passBrand = true;
                    }
                } while (!passBrand);

                // model logic
                boolean passModel = false;
                String productModel = "";
                do {
                    productModel = JOptionPane.showInputDialog(frame, "Ingrese el modelo del electrodoméstico:");
                    if (productModel == null) {
                        return;
                    }
                    if (productModel.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "El modelo no puede estar vacío.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        passModel = true;
                    }
                } while (!passModel);

                Appliance newAppliance = new Appliance(productName, productPrice, productBrand, productModel);
                Product.addProduct(newAppliance, productStock);
                JOptionPane.showMessageDialog(frame,
                        "Producto agregado exitosamente:\n" + newAppliance.getDescription(), "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        });

        // List products logic
        listButton.addActionListener(e -> {
            if (Product.getAllProducts().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No hay productos registrados.", "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            DefaultTableModel model = new DefaultTableModel();

            model.addColumn("Producto");
            model.addColumn("Precio");
            model.addColumn("Stock");

            for (Product product : Product.getAllProducts()) {
                String name = product.getName();
                double price = product.getPrice();
                int stock = Product.getProductStock().get(product.getName());

                model.addRow(new Object[] { name, price, stock });
            }

            JTable table = new JTable(model);

            JScrollPane scroll = new JScrollPane(table);

            JOptionPane.showMessageDialog(frame, scroll);

        });

        // Buy product logic
        buyButton.addActionListener(e -> {
            if (Product.getAllProducts().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No hay productos registrados.", "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean passProductName = false;
            String productName = "";
            do {
                productName = JOptionPane.showInputDialog(frame, "Ingrese el nombre del producto a comprar:");
                if (productName == null) {
                    return;
                }
                if (productName.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "El nombre no puede estar vacío.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    passProductName = true;
                }
            } while (!passProductName);

            // Check if product exists
            boolean productExists = false;
            for (Product p : Product.getAllProducts()) {
                if (p.getName().equalsIgnoreCase(productName)) {
                    productExists = true;
                    break;
                }
            }

            if (!productExists) {
                JOptionPane.showMessageDialog(frame, "El producto no existe.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // quantity logic
            boolean passQuantity = false;
            int quantity = 0;
            do {
                String quantityStr = JOptionPane.showInputDialog(frame, "Ingrese la cantidad a comprar:");
                if (quantityStr == null) {
                    return;
                }
                try {
                    quantity = Integer.parseInt(quantityStr);
                    if (quantity <= 0) {
                        JOptionPane.showMessageDialog(frame, "La cantidad debe ser mayor a cero.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        passQuantity = true;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Cantidad inválida. Por favor ingrese un número entero.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } while (!passQuantity);

            // Check stock
            int currentStock = Product.getProductStock().get(productName);
            if (quantity > currentStock) {
                JOptionPane.showMessageDialog(frame, "Stock insuficiente. Disponible: " + currentStock, "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Process purchase
            Product.reduceStock(productName, quantity);
            JOptionPane.showMessageDialog(frame, "Compra realizada con éxito.", "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
            


            double priceProduct = 0;
            for(Product p : Product.getAllProducts()){
                if(p.getName().equalsIgnoreCase(productName)){
                    priceProduct = p.getPrice();
                    break;
                }
            }
            

            JOptionPane.showMessageDialog(frame, "Cantidad total de producto: " + quantity +
                    "\nTotal: $" + String.format("%.2f", (priceProduct * quantity)), "Resumen de Compra", JOptionPane.INFORMATION_MESSAGE);

            quantityProductsBought += quantity;
            totalSalesAmount += priceProduct * quantity;
        });
    
        // Statistics logic
        statsButton.addActionListener(e -> {
            
            //mostrar producto mas caro y mas barato
            if (Product.getAllProducts().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No hay productos registrados.", "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            Product mostExpensiveProduct = null;
            Product leastExpensiveProduct = null;

            for (Product p : Product.getAllProducts()) {
                if (mostExpensiveProduct == null || p.getPrice() > mostExpensiveProduct.getPrice()) {
                    mostExpensiveProduct = p;
                }
                if (leastExpensiveProduct == null || p.getPrice() < leastExpensiveProduct.getPrice()) {
                    leastExpensiveProduct = p;
                }
            }

            String statsMessage = "Producto más caro: " + (mostExpensiveProduct != null ? mostExpensiveProduct.getName() + " - $" + String.format("%.2f", mostExpensiveProduct.getPrice()) : "N/A") +
                                  "\nProducto más barato: " + (leastExpensiveProduct != null ? leastExpensiveProduct.getName() + " - $" + String.format("%.2f", leastExpensiveProduct.getPrice()) : "N/A");
            JOptionPane.showMessageDialog(frame, statsMessage, "Estadísticas", JOptionPane.INFORMATION_MESSAGE);
        });
        
        // Search product logic
        searchButton.addActionListener(e -> {

            
            if (Product.getAllProducts().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No hay productos registrados.", "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            boolean passProductName = false;
            String productName = "";

            do {
                productName = JOptionPane.showInputDialog(frame, "Ingrese el nombre del producto a buscar:");
                if (productName == null) {
                    return;
                }
                if (productName.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "El nombre no puede estar vacío.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    passProductName = true;
                }
            } while (!passProductName);

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Producto");
            model.addColumn("Precio");
            model.addColumn("Stock");

            for (Product p : Product.getAllProducts()) {
                if (p.getName().toLowerCase().contains(productName.toLowerCase())) {
                    model.addRow(new Object[]{p.getName(), String.format("%.2f", p.getPrice()), Product.getProductStock().get(p.getName())});
                }
            }
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(frame, "No se encontraron productos que coincidan con la búsqueda.", "Resultado de Búsqueda",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            JTable table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);
            JOptionPane.showMessageDialog(frame, scrollPane);

        });
    

        // Exit logic
        exitButton.addActionListener(e -> {
            String finalMessage = "Cantidad total de productos comprados: " + quantityProductsBought +
                                  "\nMonto total de ventas: $" + String.format("%.2f", totalSalesAmount) ;

            JOptionPane.showMessageDialog(frame, finalMessage, "Ticket Final", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);

        });
    }
}
