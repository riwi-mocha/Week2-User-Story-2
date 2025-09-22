public class Food extends Product {
    
    private double weight; // in kilograms
    private double calories; // in kcal

    public Food(String name, double price, double weight, double calories) {
        super(name, price);
        this.weight = weight;
        this.calories = calories;
    }

    @Override
    public String getDescription() {
        return "Alimento: " + getName() + ", Precio: $" + getPrice() + ", Peso: " + weight + "kg, Calorías: " + calories + "kcal";
    }

    public double getWeight() {
        return weight;
    }

    public double getCalories() {
        return calories;
    }

    public void setWeight(double weight) {
        if(weight >= 0) {
            this.weight = weight;
        }
    }

    public void setCalories(double calories) {
        if(calories >= 0) {
            this.calories = calories;
        }
    }
}
