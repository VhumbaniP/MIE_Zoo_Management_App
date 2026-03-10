/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.zooappmanagemetsystem;

import java.util.Scanner;

/**
 *
 * @author STUDIO 19-01
 */
public class ZooAppManagemetSystem {

    public static void main(String[] args) {
        
        String name;
        String species;
        
        System.out.println("Welcome to the Zoo Management System \n"
                + "1. View Animals \n"
                + "2. Add Animal \n"
                + "3. Search Animal \n"
                + "4. Exit ");
        
        Scanner kb = new Scanner(System.in);
        
        
        System.out.println("Enter animal name: ");
        name = kb.next();
        
        System.out.println("Enter animal species: ");
        species = kb.next();
        
        
        
        
        
    }
}
