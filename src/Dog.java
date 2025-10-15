public class Dog extends Mammal{
    String breed;

    public Dog(String name, int age, String weight, String height, String gender,
               String dietType, String placeOfReside, String breed) {
        super(name, age, weight, height, gender, dietType, placeOfReside);
        this.breed = breed;
    }

    @Override
    void showAnimalAttributes() {
        super.showAnimalAttributes();
        System.out.print(" ,Breed: " + breed);
    }
}
