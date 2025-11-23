public class CommercialProperty extends Property {
    private boolean hasParking;

    public CommercialProperty(int id, String location, double area, boolean hasParking) {
        super(id, location, area);
        this.hasParking = hasParking;
    }

    @Override
    public double calculatePrice() {
        return area * 8000 + (hasParking ? 200000 : 0);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Parking: " + hasParking + ", Price: " + calculatePrice());
    }
}
