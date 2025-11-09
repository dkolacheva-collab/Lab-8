
/**
 * CarpetCost asks:
 * 1) Write a program using aggregation.
 * 2) Create two fields: a RoomSize object and cost of the carpet per square foot.
 * 3) Create a method that returns the total cost of the carpet.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 11/16/2025
 */
public class CarpetCost{
    private RoomSize size;
    private double costPerSqFt;
    
    /**
     * This constructor initializes the RoomSize area and cost.
     * @param RoomSize The size of the room.
     * @param cost The cost of the room per sq ft.
     */
    public CarpetCost(RoomSize area, double cost){
        size = new RoomSize(area);
        costPerSqFt = cost;
    }
    
    
    /**
     * getArea method
     * @return The total cost of the carpet.
     */
    public double getCost(){
        return size.getArea()*costPerSqFt;
    }
    
    /**
     * toString method
     * @return A string containing the cost per sq ft and total cost of the carpet.
     */
    public String toString(){
        double totalCost = getCost();
        return size.toString() + "\nThe cost per sq ft is: $" + String.format("%.2f", costPerSqFt) +
                                 "\nThe total cost is: $" + String.format("%,.2f", totalCost);
    }
}