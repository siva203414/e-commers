package objectoreatation;

public class DogApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog dog1 = new Dog();
		Dog dog2 = new Dog();
		
		dog1.name = "Jimmy";
		dog1.breed = "Golden Retriever";
		dog1.cost = 59999.99;
		
		dog2.name = "Whisky";
		dog2.breed = "Seiberian Husky";
		dog2.cost = 99999.99;
		
		System.out.println("Name: " + dog1.name + "\nBreed: " + dog1.breed + "\nCost: " + dog1.cost+"/-");
		dog1.eat();
		dog1.bark();
		System.out.println();
		System.out.println("Name: " + dog2.name + "\nBreed: " + dog2.breed + "\nCost: " + dog2.cost+"/-");
		dog2.eat();
		dog2.bark();
	}

}
