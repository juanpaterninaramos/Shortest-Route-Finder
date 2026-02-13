import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Segment {
    
    private static ArrayList<Segment> allSegments = new ArrayList<>();
    private static Map<Integer,Segment> segmentsByID = new HashMap<>();
    private static int numberOfSegments = 0;
    private City origin;
    private City destination;
    private double length;
    private int id = 0;

    public static Segment byId(int id){
        return segmentsByID.get(id);
    }

    public Segment(City origin, City destination){
        this.origin = origin;
        this.destination = destination;
        length = Haversine.milesBetween(origin.getLatitude(), origin.getLongitude(), destination.getLatitude(), destination.getLongitude());
        id = numberOfSegments++;
        segmentsByID.put(id, this);
        allSegments.add(this);
        origin.getSegments().add(this); 
    }

    public Segment(String originCode, String destinationCode){
        this(City.byId(originCode), City.byId(destinationCode));
    }

    public static void loadSegments(String filename){
        
        try(Scanner inputFile = new Scanner(new File(filename))){
            while(inputFile.hasNext()){
                City city1 = City.byId(inputFile.next());
                City city2 = City.byId(inputFile.next());
                new Segment(city1, city2);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Your file was not found!!!");
        }
    }

    public static ArrayList<Segment> getAllSegments(){
        return allSegments; 
    }

    public int getID(){
        return id;
    }

    public City getOrigin(){
        return origin;
    }

    public City getDestination(){
        return destination;
    }

    public double getLength(){
        return length;
    }
}
