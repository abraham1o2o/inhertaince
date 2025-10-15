public class Human extends Mammal{
    String Nationality;
    String occupation;

    public Human(String name, int age, String weight, String height, String gender,
       String dietType, String placeOfReside, String Nationality, String occupation) {
        super(name, age, weight, height, gender, dietType, placeOfReside);
        this.Nationality = Nationality;
        this.occupation = occupation;
    }

    @Override
    void showAnimalAttributes() {
        super.showAnimalAttributes();
        System.out.print(" ,Diet: " + dietType + " ,Lives in: " + placeOfReside +
           " ,Place of origin: " + Nationality + " ,Works in: " + occupation);
    }
}
