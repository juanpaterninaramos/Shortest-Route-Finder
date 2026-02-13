import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class RouteMapDisplay extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        BorderPane mainPane = new BorderPane();
        
        MapDisplayPane myMap = new MapDisplayPane();
        mainPane.setCenter(myMap);

        City.loadCities("Airports.txt");
        myMap.displayCities(City.getAllCities());
        Segment.loadSegments("Segments.txt");

        for(Segment segment : Segment.getAllSegments()){
            myMap.displaySegment(segment);
        }

        City originCity = City.byId("BOS");
        City destinationCity = City.byId("LAX");

        HBox buttonsBox = new HBox(15);
        Button bestRouteButton = new Button("BOS -> LAX");
        bestRouteButton.setOnAction(e -> {
            
            Route bestRoute = new RouteInfo(originCity).findBestRoute(destinationCity);
            for(Segment segment : bestRoute.getSegments()){
                myMap.highlightSegment(segment);
            }
        });
        
        Button resetButton = new Button("Reset");
        resetButton.setOnAction(e -> {
            Route bestRoute = new RouteInfo(originCity).findBestRoute(destinationCity);
            for(Segment segment : bestRoute.getSegments()){
                myMap.unHighlightSegment(segment);
            }
        });

        buttonsBox.getChildren().addAll(bestRouteButton, resetButton);

        mainPane.setBottom(buttonsBox);

        Scene scene = new Scene(mainPane, 400, 320);
        primaryStage.setTitle("System Map");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String [] args){
        launch(args);
    }
    
}
