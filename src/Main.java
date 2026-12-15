import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Pizza pizzaPipperoni = new Pizza();
        Pizza pizzaMargharitta = new Pizza();

        pizzaPipperoni.setName("Pipperoni");
        pizzaPipperoni.setSize(25);
        pizzaPipperoni.setCookingTime(15);

        pizzaMargharitta.setName("Margharitte");
        pizzaMargharitta.setSize(30);
        pizzaMargharitta.setCookingTime(18);

        System.out.println(pizzaPipperoni.getName());
        System.out.println(pizzaPipperoni.getSize());
        System.out.println(pizzaPipperoni.getCookingTime());
        System.out.println("=====");
        System.out.println(pizzaMargharitta.getName());
        System.out.println(pizzaMargharitta.getSize());
        System.out.println(pizzaMargharitta.getCookingTime());
    }
}
