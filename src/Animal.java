public class Animal {
    String name;
    int age;
    String weight;
    String height;
    String gender;

    public Animal(String name, int age, String weight, String height, String gender) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.gender = gender;
        boolean isAlive = true;
    }
      void showAnimalAttributes() {
          System.out.println("Animal: " + name + " ,age: " + age + " ,weight: " + weight +
           " ,height: " + height + " ,gender: " + gender);
      }

}
