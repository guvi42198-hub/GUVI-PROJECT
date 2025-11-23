public abstract class Property implements PropertyActions {
    protected int id;
    protected String location;
    protected double area;

    public Property(int id, String location, double area) {
        this.id = id;
        this.location = location;
        this.area = area;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + id + ", Location: " + location + ", Area: " + area);
    }
}

