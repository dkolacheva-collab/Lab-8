
/**
 * RoomSize asks:
 * 1) Write a program using aggregation.
 * 2) Create three fields: name, length, and width.
 * 3) Create a method that returns the area of the room.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 11/16/2025
 */
public class RoomSize{
    private String name;
    private double length;
    private double width;

    /**
     * This constructor initializes the roomName, length, and width of the room.
     * @param inName The name of the room.
     * @param inLen The length of the room.
     * @param inWidth The width of the room.
     */
    public RoomSize(String inName, double inLen, double inWidth){
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * This constructor initializes the object as a copy of another RoomSize object.
     * @param object2 The object to copy.
     */
    public RoomSize(RoomSize object2){
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }
    
    /**
     * getArea method
     * @return The area of the object.
     */
    public double getArea(){
        return length*width;
    }
    
    /**
     * toString method
     * @return A string containing the room information.
     */
    public String toString(){
        double area = getArea();
        return "Room Name: " + name +
               "\nLength: " + length +
               "\nWidth: " + width +
               "\nArea: " + String.format("%.2f", area);
    }
}