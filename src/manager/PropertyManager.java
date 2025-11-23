package manager;
import java.util.ArrayList;
import java.util.List;

import exceptions.PropertyNotFoundException;

public class PropertyManager<T extends Property> {

    private List<T> properties = new ArrayList<>();

    public void addProperty(T property) {
        properties.add(property);
    }

    public T getPropertyById(int id) throws PropertyNotFoundException {
        for (T p : properties) {
            if (p.id == id)
                return p;
        }
        throw new PropertyNotFoundException("Property with ID " + id + " not found");
    }

    public void showAll() {
        properties.forEach(Property::displayDetails);
    }
}
