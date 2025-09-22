public class Appliance extends Product {
    private String brand;
    private String model;

    public Appliance(String name, double price, String brand, String model) {
        super(name, price);
        this.brand = brand;
        this.model = model;
    }

    @Override
    public String getDescription() {
        return "Electrodoméstico: " + getName() + ", Precio: $" + getPrice() + ", Marca: " + brand + ", Modelo: " + model;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public void setBrand(String brand) {
        if(brand != null && !brand.isEmpty()) {
            this.brand = brand;
        }
    }

    public void setModel(String model) {
        if(model != null && !model.isEmpty()) {
            this.model = model;
        }
    }

}
