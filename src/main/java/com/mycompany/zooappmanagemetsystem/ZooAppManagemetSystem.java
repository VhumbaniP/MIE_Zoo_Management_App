/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.zooappmanagemetsystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author STUDIO 19-01
 */
public class ZooAppManagemetSystem {

    static ArrayList<Animal> animals = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;

        do {
            System.out.println("\nWelcome to the Zoo Management System");
            System.out.println("1. View Animals");
            System.out.println("2. Add Animal");
            System.out.println("3. Search Animal");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            try {


                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        viewAnimals();
                        break;

                    case 2:
                        addAnimal();
                        break;

                    case 3:
                        searchAnimal();
                        break;

                    case 4:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {

                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // clears bad input

            }


        } while (choice != 4);
    }// main method ended

    //viewing the animals
    public static void viewAnimals() {

        if (animals.isEmpty()) {
            System.out.println("No animals in the zoo.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Animal List\n----------------\n");

        for (Animal animal : animals) {
            builder.append("Name: ").append(animal.getName()).append("\n");
            builder.append("Species: ").append(animal.getSpecies()).append("\n");
            builder.append("Sound: ");
            // Call the animal's own makeSound() method and capture output
            System.out.println(builder.toString());
            builder.setLength(0); // clear builder for next animal
            builder.append("\n");
            animal.makeSound();
        }

    }

    // Add Animal
    public static void addAnimal() {

        System.out.print("Enter animal name: ");
        String name = scanner.nextLine();

        System.out.print("Enter animal type (Lion/Elephant/Bird): ");
        String type = scanner.nextLine();

        Animal animal ;

        if (type.equalsIgnoreCase("Lion")) {
            animal = new Lion(name, type);
        } else if (type.equalsIgnoreCase("Elephant")) {
            animal = new Elephant(name, type);
        } else if (type.equalsIgnoreCase("Bird")) {
            animal = new Bird(name, type);
        } else {

            System.out.println("Unknown animal type. Creating generic animal.");
            animal = new Animal(name, type);

        }

        animals.add(animal);

        System.out.println("Animal added successfully!");

    }

    // Search Animal
    public static void searchAnimal() {

        System.out.print("Enter animal name to search: ");
        String name = scanner.nextLine();

        boolean found = false;

        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(name)) {
                animal.displayInfo();
                animal.makeSound();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Animal not found.");
        }

    }



}//main class ended

