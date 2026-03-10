/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zooappmanagemetsystem;

/**
 *
 * @author STUDIO 19-01
 */
public class Animal {
    
    private String name;
    private String species;

    // Constructor
    public Animal(String name, String species) {
        this.name = name;
        this.species = species;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for species
    public String getSpecies() {
        return species;
    }

    // Animal sound (default)
    public void makeSound() {
        System.out.println("This animal makes a sound.");
    }

    // Display animal information
    public void displayInfo() {
        System.out.println("Name: " + name + " \n" +
                " Species: " + species);
    }
}
