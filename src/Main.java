public class Main {
    public static void main(String[] args) {

        PropertyManager<Property> manager = new PropertyManager<>();
        PropertyDAO dao = new PropertyDAO();

        ResidentialProperty r1 = new ResidentialProperty(1, "Delhi", 1200, 3);
        CommercialProperty c1 = new CommercialProperty(2, "Mumbai", 2000, true);

        manager.addProperty(r1);
        manager.addProperty(c1);

        manager.showAll();

        dao.insertProperty(r1);
        dao.insertProperty(c1);

        System.out.println("Fetched from DB:");
        System.out.println(dao.fetchAll());
    }
}
