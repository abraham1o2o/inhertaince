public class Human extends Mammal{
    String race;
    String occupation;

    public Human(String name, int age, int weight, int height, String gender, String dietType, String placeOfReside, String race, String occupation) {
        super(name, age, weight, height, gender, dietType, placeOfReside);
        this.race = race;
        this.occupation = occupation;
    }
}
