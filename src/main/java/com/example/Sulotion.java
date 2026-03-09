package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sulotion {
    public static List<String> task01(){
        List <String> citylist = new ArrayList<>();
        try(Scanner sc = new Scanner(System.in);){

            String city;
            do{
                System.out.print("Település: ");
                city = sc.nextLine();
                if (!city.equals("vege")) {
                citylist.add(city);   
                }
                
            }while(!city.equals("vege"));

        }
        System.out.println(citylist.size());
        return citylist;
        
    }
    public static void prontCities(List<String> cityList) {
        for(String city : cityList){
            System.out.printf("%15s\n", city);

        }

    }
}
    
