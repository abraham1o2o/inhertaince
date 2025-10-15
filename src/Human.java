public class Human extends Mammal{
    String Nationality;
    String occupation;

    public Human(String name, int age, String weight, String height, String gender,
       String dietType, String placeOfReside, String Nationality, String occupation) {
        super(name, age, weight, height, gender, dietType, placeOfReside);
        this.Nationality = Nationality;
        this.occupation = occupation;
    }
    void showAnimalAttributes() {
        System.out.println("Animal: " + name + " age: " + age + " weight: " + weight + " height: " +
                height + " gender: " + gender + " Diet: " + dietType + " Lives in: " + placeOfReside +
                " is From: " + Nationality + " Works in: " + occupation);
    }
}
