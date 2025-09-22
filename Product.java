import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;

abstract class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public abstract String getDescription();
}

class Food extends Product {
    public Food(String name, double price) { super(name, price); }
    @Override
    public String getDescription() { return "Alimento para consumo"; }
}

class Appliance extends Product {
    public Appliance(String name, double price) { super(name, price); }
    @Override
    public String getDescription() { return "Electrodomestico de uso domestico"; }
}

public class MiniTiendaPOO {

    private static final ArrayList<Product> products = new ArrayList<>();
    private static final HashMap<String, Integer> stockByName = new HashMap<>();
    private static double[] prices = new double[0];
    private static double sessionTotal = 0.0;

    public static void main(String[] args) {
        while (true) {
            String option = JOptionPane.showInputDialog(null,
                    "MINI-TIENDA POO\n\n" +
                    "1) Agregar producto\n" +
                    "2) Listar inventario\n" +
                    "3) Comprar producto\n" +
                    "4) Mostrar estadisticas (mas barato y mas caro)\n" +
                    "5) Buscar producto por nombre\n" +
                    "6) Salir con ticket final\n\n" +
                    "Elige una opcion (1-6):",
                    "Menu", JOptionPane.QUESTION_MESSAGE);
            if (option == null) showFinalTicketAndExit();
            option = option != null ? option.trim() : "";
            switch (option) {
                case "1": flowAddProduct(); break;
                case "2": flowListInventory(); break;
                case "3": flowBuyProduct(); break;
                case "4": flowStats(); break;
                case "5": flowSearch(); break;
                case "6": showFinalTicketAndExit(); break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida. Intenta de nuevo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private static void flowAddProduct() {
        String type = JOptionPane.showInputDialog(null,
                "Tipo de producto:\n1) Alimento\n2) Electrodomestico",
                "Tipo", JOptionPane.QUESTION_MESSAGE);
        if (type == null) return;
        type = type.trim();
        String name = promptNonEmptyString("Ingresa el nombre del producto:");
        if (name == null) return;
        if (findByExactName(name) != null) {
            JOptionPane.showMessageDialog(null, "El producto ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Double price = promptPositiveDouble("Ingresa el precio del producto (numero positivo):");
        if (price == null) return;
        Integer qty = promptNonNegativeInt("Ingresa el stock inicial (entero >= 0):");
        if (qty == null) return;

        Product p;
        if (type.equals("1")) p = new Food(name, price);
        else if (type.equals("2")) p = new Appliance(name, price);
        else {
            JOptionPane.showMessageDialog(null, "Tipo invalido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        addProduct(p, qty);
        JOptionPane.showMessageDialog(null, "Producto agregado correctamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void flowListInventory() {
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos en el inventario.", "Inventario", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("INVENTARIO\n\n");
        for (Product p : products) {
            int s = stockByName.getOrDefault(p.getName(), 0);
            sb.append("- ").append(p.getName())
              .append(" | Precio: ").append(formatMoney(p.getPrice()))
              .append(" | Stock: ").append(s)
              .append(" | Desc: ").append(p.getDescription()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Inventario", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void flowBuyProduct() {
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos disponibles.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String query = promptNonEmptyString("Ingresa el nombre del producto a comprar (admite coincidencia parcial):");
        if (query == null) return;

        ArrayList<Product> matches = findByPartialName(query);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontro el producto.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Product chosen;
        if (matches.size() == 1) {
            chosen = matches.get(0);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Coincidencias encontradas:\n\n");
            for (Product p : matches) {
                sb.append("- ").append(p.getName())
                  .append(" | Precio: ").append(formatMoney(p.getPrice()))
                  .append(" | Stock: ").append(stockByName.getOrDefault(p.getName(), 0))
                  .append("\n");
            }
            sb.append("\nEscribe el nombre exacto para continuar:");
            String exact = promptNonEmptyString(sb.toString());
            if (exact == null) return;
            chosen = findByExactName(exact);
            if (chosen == null) {
                JOptionPane.showMessageDialog(null, "Producto no encontrado.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        int available = stockByName.getOrDefault(chosen.getName(), 0);
        if (available <= 0) {
            JOptionPane.showMessageDialog(null, "No hay stock disponible.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Integer qty = promptPositiveInt("Cantidad a comprar. Disponible: " + available);
        if (qty == null) return;
        if (qty > available) {
            JOptionPane.showMessageDialog(null, "Stock insuficiente. Disponible: " + available, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        double subtotal = chosen.getPrice() * qty;
        int confirm = JOptionPane.showConfirmDialog(null,
                "Confirmar compra:\n\n" +
                "Producto: " + chosen.getName() + "\n" +
                "Cantidad: " + qty + "\n" +
                "Precio unitario: " + formatMoney(chosen.getPrice()) + "\n" +
                "Subtotal: " + formatMoney(subtotal),
                "Confirmacion", JOptionPane.OK_CANCEL_OPTION);
        if (confirm == JOptionPane.OK_OPTION) {
            stockByName.put(chosen.getName(), available - qty);
            sessionTotal += subtotal;
            JOptionPane.showMessageDialog(null, "Compra realizada. Total acumulado: " + formatMoney(sessionTotal), "Exito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private static void flowStats() {
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para estadisticas.", "Estadisticas", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Product min = products.get(0);
        Product max = products.get(0);
        for (Product p : products) {
            if (p.getPrice() < min.getPrice()) min = p;
            if (p.getPrice() > max.getPrice()) max = p;
        }
        String msg = "Mas barato: " + min.getName() + " | " + formatMoney(min.getPrice()) + "\n" +
                     "Mas caro: " + max.getName() + " | " + formatMoney(max.getPrice());
        JOptionPane.showMessageDialog(null, msg, "Estadisticas", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void flowSearch() {
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para buscar.", "Buscar", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String q = promptNonEmptyString("Ingresa texto para buscar por nombre:");
        if (q == null) return;
        ArrayList<Product> matches = findByPartialName(q);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Sin resultados.", "Buscar", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Resultados de busqueda:\n\n");
        for (Product p : matches) {
            sb.append("- ").append(p.getName())
              .append(" | Precio: ").append(formatMoney(p.getPrice()))
              .append(" | Stock: ").append(stockByName.getOrDefault(p.getName(), 0))
              .append(" | Desc: ").append(p.getDescription()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Buscar", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showFinalTicketAndExit() {
        JOptionPane.showMessageDialog(null,
                "TICKET FINAL\n\n" +
                "Total acumulado de compras: " + formatMoney(sessionTotal) + "\n\n" +
                "Gracias por usar la mini-tienda.",
                "Ticket", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    private static void addProduct(Product p, int qty) {
        products.add(p);
        expandPrices(products.size());
        prices[products.size() - 1] = p.getPrice();
        stockByName.put(p.getName(), qty);
    }

    private static Product findByExactName(String name) {
        for (Product p : products) if (p.getName().equalsIgnoreCase(name)) return p;
        return null;
    }

    private static ArrayList<Product> findByPartialName(String text) {
        ArrayList<Product> res = new ArrayList<>();
        String q = text.toLowerCase();
        for (Product p : products) if (p.getName().toLowerCase().contains(q)) res.add(p);
        return res;
    }

    private static void expandPrices(int newSize) {
        if (newSize <= prices.length) return;
        double[] newArr = new double[newSize];
        System.arraycopy(prices, 0, newArr, 0, prices.length);
        prices = newArr;
    }

    private static String promptNonEmptyString(String message) {
        while (true) {
            String in = JOptionPane.showInputDialog(null, message, "Entrada", JOptionPane.QUESTION_MESSAGE);
            if (in == null) return null;
            in = in.trim();
            if (!in.isEmpty()) return in;
            JOptionPane.showMessageDialog(null, "El valor no puede estar vacio.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static Double promptPositiveDouble(String message) {
        while (true) {
            String in = JOptionPane.showInputDialog(null, message, "Entrada", JOptionPane.QUESTION_MESSAGE);
            if (in == null) return null;
            in = in.trim();
            if (in.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingresa un numero valido.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            try {
                double v = Double.parseDouble(in);
                if (v > 0) return v;
                JOptionPane.showMessageDialog(null, "Debe ser un numero positivo.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Formato numerico invalido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static Integer promptNonNegativeInt(String message) {
        while (true) {
            String in = JOptionPane.showInputDialog(null, message, "Entrada", JOptionPane.QUESTION_MESSAGE);
            if (in == null) return null;
            in = in.trim();
            if (in.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingresa un entero valido.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            try {
                int v = Integer.parseInt(in);
                if (v >= 0) return v;
                JOptionPane.showMessageDialog(null, "Debe ser un entero >= 0.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Formato numerico invalido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static Integer promptPositiveInt(String message) {
        while (true) {
            String in = JOptionPane.showInputDialog(null, message, "Entrada", JOptionPane.QUESTION_MESSAGE);
            if (in == null) return null;
            in = in.trim();
            if (in.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingresa un entero valido.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            try {
                int v = Integer.parseInt(in);
                if (v > 0) return v;
                JOptionPane.showMessageDialog(null, "Debe ser un entero > 0.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Formato numerico invalido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static String formatMoney(double v) {
        return String.format("$%,.2f", v).replace(",", "#").replace(".", ",").replace("#", ".");
    }
}
