package structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class DeveloperFactory {
    private static final Map<String, Developer> developers = new HashMap<>();

    public Developer getDeveloperBySpeciality(String speciality) {
        Developer developer = developers.get(speciality);
        if (developer == null) {
            if (speciality.equals("java")) {
                System.out.println("Hiring Java Developer....");
                developer = new JavaDeveloper();
            } else if (speciality.equals("c++")) {
                System.out.println("Hiring C++ Developer....");
                developer = new CppDeveloper();
            } else {
                throw new IllegalArgumentException("Unknown speciality: " + speciality);
            }
        }
        developers.put(speciality, developer);
        return developer;
    }
}
