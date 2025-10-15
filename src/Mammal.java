public class Mammal extends Animal{
    String dietType;
    String placeOfReside;

    public Mammal(String name, int age, String weight, String height,
                  String gender, String dietType, String placeOfReside) {
        super(name, age, weight, height, gender);
        this.dietType = dietType;
        this.placeOfReside = placeOfReside;
    }
}
