/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shopcheckoutsystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author micha
 */
public class ShopCheckoutSystem {
    static Scanner scanner = new Scanner(System.in);
    static final double ORANGE_PRICE = 0.25;
    static final double APPLE_PRICE = 0.60;

    
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        List<String> products;
        String shoppingItems = "";
        double shoppingTotal = 0;
        boolean isRunning = true; 
        
        while(isRunning) {
       
            //Display Menu
            System.out.println("**************************");
            System.out.println("Shopping Checkout");
            System.out.println("**************************");
            System.out.print("Please enter your shopping list of items and seperate each item by a comma (or exit to finish):");

            //User enters Products to buy
            shoppingItems = scanner.next();

            if(shoppingItems.toLowerCase().contains("exit")) {
                isRunning = false;
            }
            else {
                if(validateInput(shoppingItems)) {
                    //check if input contains multiple items
                    if(shoppingItems.contains(",")) {
                        products = Arrays.asList(shoppingItems.split(","));
                        calculateTotalBill(products);
                    }
                    else {
                        products = new ArrayList<String>();
                        products.add(shoppingItems);
                        calculateTotalBill(products);
                    }
                }
                else {
                    System.out.print("Please enter a valid shopping list!");
                }
            
            }
        }
        
    }
    
    static boolean validateInput(String userinput) {
        if(userinput == null) {
            return false;
        }
        
        if(userinput.toLowerCase().contains("apple") || userinput.toLowerCase().contains("orange")) {
           return true;
        }
        else {
            return false;
        }
    }
    
    static void calculateTotalBill(List<String> shoppinglist) {
        
        int orangeCount = 0;
        int appleCount = 0;
        double appleDiscount = 0;
        double orangeDiscount = 0;
        double billTotal = 0;
        
        for(String p : shoppinglist) {
            if(p.equalsIgnoreCase("orange")) {
                orangeCount += 1;
                //billTotal += ORANGE_PRICE;
            }
            
            if(p.equalsIgnoreCase("apple")) {
                appleCount += 1;
                //billTotal += APPLE_PRICE;
            }
        }
        
        //int count1 = orangeCount / 3;
        //int count2 = appleCount / 2;
        
        //System.out.println("orange divide: " + count1 + ", apple divide=" + count2 );

        //Apply Discounts (Step 2)
        orangeDiscount = GetDiscount("orange", orangeCount);
        appleDiscount = GetDiscount("apple", appleCount);
        billTotal = billTotal - (orangeDiscount + appleDiscount);
        
        System.out.println("");
        System.out.println("Number of Oranges: " + orangeCount);
        System.out.println("Orange Discount: " + orangeDiscount);
        System.out.println("");
        System.out.println("Number of Apples: " + appleCount);
        System.out.println("Apple Discount: " + appleDiscount);
        System.out.println("");
        System.out.println("Total Bill: " + billTotal);
        System.out.println("");
    }
    
    static double GetDiscount(String producttype, int itemcount) {
        double totaldiscount = 0;
        double totalPriceBeforeDiscount = 0;
        
        if(producttype.equals("orange")) {
            totalPriceBeforeDiscount = itemcount * ORANGE_PRICE;
            totaldiscount = (itemcount / 3) * ORANGE_PRICE;
            totaldiscount = totalPriceBeforeDiscount - totaldiscount;
            System.out.println("Total Orange Discount: " + totaldiscount);
            return totaldiscount;
        }
        else {  
            totalPriceBeforeDiscount = itemcount * APPLE_PRICE;
            totaldiscount = (itemcount / 2) * APPLE_PRICE;
            totaldiscount = totalPriceBeforeDiscount - totaldiscount;
            System.out.println("Total Apple Discount: " + totaldiscount);

            return totaldiscount;
        }
    }
}
