import java.util.ArrayList;

public class Route {
    private ArrayList<Segment> segments;

    public Route(){
        segments = new ArrayList<>();
    }

    public City getOrigin(){
        return segments.get(0).getOrigin();
    }

    public City getDestination(){
        return segments.get(segments.size() - 1).getDestination();
    }

    public double getLength(){
        double length = 0;
        
        for(Segment segment : this.segments){
            length += segment.getLength();
        }

        return length;
    }

    public void addSegment(Segment newSeg){
        segments.add(newSeg);
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Segment> getSegments(){
        return (ArrayList<Segment>)segments.clone(); 
    }

    public Route extend(Segment newSeg){
        Route newRoute = new Route();

        for(Segment segment : this.segments){
            newRoute.segments.add(segment);
        }

        newRoute.segments.add(newSeg);

        return newRoute;
    }
}
