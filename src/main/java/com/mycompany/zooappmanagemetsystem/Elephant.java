/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zooappmanagemetsystem;

/**
 *
 * @author STUDIO 19-01
 */
public class Elephant extends Animal{

    public Elephant(String name, String species) {
        super(name, "Elephant");
    }
    @Override
    public void makeSound() {
        System.out.println("Trumpet!");
    }
}
