import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class RouteInfo {
    
    private Map<City, Route> bestRouteByCity = new HashMap<>(); 

    private Comparator<City>  cityComparator = (City c1, City c2) -> { 
        return compareCities(c1, c2);
    };
    
    private PriorityQueue<City> unvisited = new PriorityQueue<City>(cityComparator);

    private void setBestRoute(City c, Route r){
        bestRouteByCity.put(c, r);
    }

    private Route getBestRoute(City c){
        return bestRouteByCity.get(c);
    }

    private int compareCities(City c1, City c2){
        Route routeC1 = getBestRoute(c1);
        Route routeC2 = getBestRoute(c2);

        if(routeC1 == null || routeC2 ==  null){
            if(routeC1 == routeC2)
                return 0;
            else
                return routeC2 == null ? -1 : 1;
        }
        else{
            if(routeC1.getLength() == routeC2.getLength())
                return 0;
            else
                return routeC1.getLength() < routeC2.getLength() ? -1 : 1;
        }
            
    }

    public RouteInfo(City origin){
        bestRouteByCity.put(origin, new Route());
        
        for(City city : City.getAllCities()){
            unvisited.add(city);
        }
    }

    public Route findBestRoute(City destination){
        if(unvisited.isEmpty())
            return null;
        
        City c;
        Route r = null;

        while(!unvisited.isEmpty()){
             c = unvisited.poll();
             r = getBestRoute(c);

            if (r == null)
                break;

            if(c == destination)
                return r;
            
            for(Segment s : c.getSegments()){
                City d = s.getDestination();

                if(unvisited.contains(d)){
                    if(getBestRoute(d) == null || r.getLength() + s.getLength() < getBestRoute(d).getLength()){
                        Route r2 = r.extend(s);
                        setBestRoute(d, r2);
                        unvisited.remove(d);
                        unvisited.add(d);
                    }
                }
            }
        }
        
        return r;
    }
}
