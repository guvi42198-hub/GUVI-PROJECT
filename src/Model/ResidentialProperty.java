public class ResidentialProperty extends Property {
    private int bedrooms;

    public ResidentialProperty(int id, String location, double area, int bedrooms) {
        super(id, location, area);
        this.bedrooms = bedrooms;
    }

    @Override
    public double calculatePrice() {
        return area * 5500 + bedrooms * 100000;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Bedrooms: " + bedrooms + ", Price: " + calculatePrice());
    }
}
