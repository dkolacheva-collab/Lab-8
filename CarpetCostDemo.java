import java.util.Scanner;

/**
 * CarpetCostDemo asks:
 * 1) Create a Scanner to get user input.
 * 2) Write a program that will create a masterRoom CarpetCost object and a livingRoom object.
 * 3) Pritn masterRoom and livingRoom.
 * 4) Close Scanner.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 11/16/2025
 */
public class CarpetCostDemo{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter Room Name: ");
        String name = keyboard.nextLine();
        
        System.out.print("Enter room length: ");
        double length = keyboard.nextDouble();
        
        System.out.print("Enter room width: ");
        double width = keyboard.nextDouble();
        
        System.out.print("Enter cost per square foot: ");
        double cost = keyboard.nextDouble();
        
        RoomSize temp = new RoomSize(name, length, width);
        
        CarpetCost masterRoom = new CarpetCost(temp, cost);
        
        System.out.println();
        System.out.println(masterRoom);
        keyboard.nextLine();
        
        System.out.println();
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();
        
        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();
        
        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();
        
        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();
        
        System.out.println();
        CarpetCost livingRoom = new CarpetCost(new RoomSize(name, length, width), cost);
        
        System.out.println(livingRoom);
        
        keyboard.close();
    }
}