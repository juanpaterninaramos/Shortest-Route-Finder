import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

public class MapDisplayPane extends Pane{
    private double maxWest = -180;
    private double maxEast = 180;
    private double maxNorth = 90;
    private double maxSouth = -90;
    private double scaleX = 0;
    private double scaleY = 0;
    private double marginX = 20;
    private double marginY = 20;
    private static Map<City, Circle> dotByCity = new HashMap<>();
    private static Map<Segment, Line> lineBySegment = new HashMap<>();

    public void highlightSegment(Segment s){
        Line lineSegment = lineBySegment.get(s);
        lineSegment.setStroke(Color.RED);
        lineSegment.setStrokeWidth(5.0);
    }

    public void unHighlightSegment(Segment s){
        Line lineSegment = lineBySegment.get(s);
        lineSegment.setStroke(Color.BLACK);
        lineSegment.setStrokeWidth(1.0);
    }

    public void displaySegment(Segment s){
        City originCity = s.getOrigin();
        City destinationCity = s.getDestination();

        Circle firstPoint = dotByCity.get(originCity);
        Circle secondPoint = dotByCity.get(destinationCity);

        Line segment = new Line(firstPoint.getCenterX(), firstPoint.getCenterY(), secondPoint.getCenterX(), secondPoint.getCenterY());
        this.getChildren().add(segment);
        lineBySegment.put(s, segment);
    }  

    public void displayCity(City city){
        double xDegrees = city.getLongitude() - maxWest;
        double yDegrees = maxNorth - city.getLatitude();

        Circle point = new Circle( scaleX * xDegrees + marginX, scaleY * yDegrees + marginY, 7);
            
        Label cityCode = new Label(city.getCode());
        cityCode.setLayoutX(point.getCenterX() + 8);
        cityCode.setLayoutY(point.getCenterY() - 5);
        
        dotByCity.put(city, point);
        this.getChildren().addAll(point, cityCode);
    }

    public void displayCities(Collection<City> cities){ 
        this.setHeight(320);
        this.setWidth(320);
        
        double maxLat = -90;
        double minLat = 90;
        double maxLong = -180;
        double minLong = 180;

        for(City city : cities){
            if(city.getLatitude() > maxLat)
                maxLat = city.getLatitude();
            
            if(city.getLatitude() < minLat)
                minLat = city.getLatitude();

            if(city.getLongitude() > maxLong)
                maxLong = city.getLongitude();

            if(city.getLongitude() < minLong)
                minLong = city.getLongitude();
        }

        maxNorth = maxLat;
        maxSouth = minLat;
        maxEast = maxLong;
        maxWest = minLong;

        updateScale();
       
        Rectangle rectangle = new Rectangle(marginX, marginY, scaleX * (maxEast - maxWest), scaleY * (maxNorth - maxSouth));
        rectangle.setFill(Color.TRANSPARENT);
        this.getChildren().add(rectangle);


        for(City city : cities){
            displayCity(city);
        }

    }

    public void updateScale(){
        scaleY = (this.getHeight() - marginY * 2) / (maxNorth - maxSouth);
        scaleX = (this.getWidth() - marginX * 2) / (maxEast - maxWest);
    }
}