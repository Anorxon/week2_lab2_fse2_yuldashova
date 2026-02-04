import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //problem 1
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the quantity of cappuccinos and muffins: ");
        double cappuccino = input.nextDouble();
        double muffin = input.nextDouble();
        double total = (cappuccino*4.5+muffin*3)*1.08+5;
        System.out.println("Grand total: "+String.format("%.2f", total));

        //problem 2
        int distance = 570;
        double fuel = (570/100)*8.5;
        double price = fuel*12500;
        System.out.println("Distance: " + distance);
        System.out.println("Fuel needed: " + String.format("%.2f", fuel));
        System.out.println("Total cost: " + String.format("%.2f", price));

        //problem 3
        System.out.print("Enter amount of time in seconds: ");
        int seconds = input.nextInt();
        int sec = seconds%60;
        int minutes = seconds/60;
        int min = minutes%60;
        int hours = minutes /60;
        System.out.println(hours + " hours, " + min + " minutes, " + sec + " seconnds");

         //problem 4
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        if (age >=0 && age <=12){
            System.out.println("Ticket price: $7");
        }else if ( age <= 13 && age >=17){
            System.out.println("Ticket price: $10");
        }else if ( age >=18 && age <= 64){
            System.out.println("Ticket price: $15";
        }else if ( age >65){
            System.out.println("Ticket price: $10");
        }

       //problem 5
        System.out.print("Enter the year: ");
        int year = input.nextInt();
        if ( year % 4 == 0){
            if (year % 100 != 0){
                System.out.println(year + " Leap year");
            }else{
                System.out.println(year + " Not leap year");
            }
        }

        //problem 6
        System.out.print("Enter the weight in kilos: ");
        double weight = input.nextDouble();
        double price = 0;
        if (weight <= 2){
            System.out.print("Total price: $5");
        }else if (weight > 2 && weight <= 10){
            System.out.print("Total price: $10");
        } else if (weight > 10) {
            price = 10 + (weight-10)*2;
            System.out.print("Total price: $" + String.format("%.2f", price));
        }

        //problem 7
        int password = 1234;
        System.out.print("ENTER PIN: ");
        int i = 1;
        while ( i < 4){
            int pin = input.nextInt();
            if ( password == pin){
                System.out.print(pin + " Access granted");
            }else{
                System.out.print("Try again: ");
            }
            i++;
        }
        System.out.println("Account locked.");

        //problem 8
        int population = 100000;
        int count = 1;
        while ( population < 200000){
            population = population * 105 /100;
            System.out.println("Year " + count + ": " + population);
        }


        //problem 9
        for (int i=1; i<=50; i++){
            if ( i % 5 != 00 && i % 3 != 0){
                System.out.print(i);
            }else if ( i % 15 == 0){
                System.out.print("FizzBuzz");
            }else if ( i % 3 == 0){
                System.out.print("Fizz");
            }else if ( i % 5 == 0){
                System.out.print("Buzz");
            }
            System.out.print(", ");
        }

        //problem 10
        double deposit = 1000.0;
        System.out.print("Enter the number of years: ");
        int years = input.nextInt();
        for (int i=1; i<=years; i++){
            deposit = deposit * 1.05;
            System.out.println("Year " + i + ": " + String.format("%.2f", deposit));
        }






    }
}
