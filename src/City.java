import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class City{
    
    private static ArrayList<City> allCities = new ArrayList<>();
    private static Map<String, City> citiesByCode = new HashMap<>();
    private String name = "";
    private String code = "";
    private double latitude = 0.0;
    private double longitude = 0.0;
    private Collection<Segment> segments = new ArrayList<>();

    public City(){
        this("", "", 0.0, 0.0);
    }

    public City(String name, String code, double latitude, double longitude){
        this.name = name;
        this.code = code;
        this.latitude = latitude;
        this.longitude = longitude;

        allCities.add(this);
        citiesByCode.put(code, this);
    }

    public static ArrayList<City> getAllCities(){
        return allCities; 
    }

    public static void loadCities(String fileName){
        try(Scanner inputFile = new Scanner(new File(fileName))){
            
            while(inputFile.hasNext()){
                String[] citiesInfo = inputFile.nextLine().split(",");
                new City(citiesInfo[0], citiesInfo[1], Double.parseDouble(citiesInfo[2]), Double.parseDouble(citiesInfo[3]));
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Your file was not found!!!");
        }
    }

    public static City byId(String id){
        return citiesByCode.get(id);
    }

    public String getName(){
        return name;
    }

    public String getCode(){
        return code;
    }

    public double getLatitude(){
        return latitude;
    }

    public double getLongitude(){
        return longitude;
    }

    public Collection<Segment> getSegments(){ 
        return segments;
    }
}