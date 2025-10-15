public class Main {
    public static void main(String[] args) {
        Human human1 =  new Human(
                "Joe", 31,
                "70Kg","180Cm",
                "Male","omnivorous",
                "Africa", "Kenya",
                "Teacher");
        human1.showAnimalAttributes();

        Dog dog1 = new Dog("simon", 10,"30KG",
         "30cm", "Male", "herbivore","Africa", "Wild dog");

        dog1.showAnimalAttributes();
    }
    }

