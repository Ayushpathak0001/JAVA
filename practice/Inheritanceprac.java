class Animal{
    void eat(){
        System.out.println("Animal eats");
    }
}
class Dog extends Animal{
    void sleeps(){
        System.out.println("Animal Sleeps");
    }
}
class Horse extends Dog{
    void run(){
        System.out.println("Animal Sleeps");
    }
}

class Inheritanceprac{
    public static void main(String args[]){
        Horse newAnimal=new Horse();
        newAnimal.sleeps();
    }
}