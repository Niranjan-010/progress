//java packages
//package progress.lab_2; 
import java.util.Scanner;

abstract class Vehicle{
    abstract void register();
    abstract void list_vehicles();
    abstract void dispatch();
}
 class vehicle_management extends Vehicle{
String vehicle_name,vehicle_model,vehicle_color,vehicle_type;
int vehicle_quantity,vehicle_price;
    // method to register a vehicle
    void register()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter vehicle type: ");
        vehicle_type = sc.nextLine();
        System.out.println("Enter vehicle model: ");
        vehicle_model = sc.nextLine();
        System.out.println("Enter vehicle color: ");
        vehicle_color = sc.nextLine();
        System.out.println("Enter vehicle name: ");
        vehicle_name = sc.nextLine();
        System.out.println("Enter vehicle quantity: ");
        vehicle_quantity = sc.nextInt();
        System.out.println("Enter vehicle price: ");
        vehicle_price = sc.nextInt();
    }
    void list_vehicles()
    {
        System.out.println("Vehicle Type: " + vehicle_type);
        System.out.println("Vehicle Model: " + vehicle_model);
        System.out.println("Vehicle Color: " + vehicle_color);
        System.out.println("Vehicle Name: " + vehicle_name);
        System.out.println("Vehicle Quantity: " + vehicle_quantity);
        System.out.println("Vehicle Price: " + vehicle_price);
    }
    void dispatch()
    {
        if(vehicle_quantity > 0)
        {
            vehicle_quantity--;
            System.out.println("Vehicle dispatched successfully.");
        }
        else
        {
            System.out.println("Vehicle not available.");
        }
    }
    public static void main(String[] args)
    {
        vehicle_management vm = new vehicle_management();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter command (register/list/dispatch): ");
        String choice = sc.nextLine();
        switch (choice) 
        {
            case "register":
                vm.register();
                break;
            case "list":
                vm.list_vehicles();
                break;
            case "dispatch":
                vm.dispatch();
                break;
            default:
                System.out.println("Invalid command.");
        }
    }
 }
