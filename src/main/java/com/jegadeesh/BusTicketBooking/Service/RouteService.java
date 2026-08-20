package com.jegadeesh.BusTicketBooking.Service;

import com.jegadeesh.BusTicketBooking.Model.Route;
import com.jegadeesh.BusTicketBooking.Repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RouteService {

    @Autowired
    private RouteRepository routeRepository;

    public Route saveRoute(Route route){
       return routeRepository.save(route);
    }

    public List<Route> getAllRoute(){
        return routeRepository.findAll();
    }

    public Optional<Route> getRouteById(Long id){
        return routeRepository.findById(id);
    }

    public Route updateRoute(Long id,Route routeDetails){
        Route route = routeRepository.findById(id).orElseThrow(()->new RuntimeException("Route Not Found"));

        route.setSource(routeDetails.getSource());
        route.setDestination(routeDetails.getDestination());
        route.setDepartureTime(routeDetails.getDepartureTime());
        route.setArrivalTime(routeDetails.getArrivalTime());
        route.setFare(routeDetails.getFare());

        return routeRepository.save(route);
    }

    public String deleteRoute(Long id){

        routeRepository.deleteById(id);
        return "Route Deleted Successfully";
    }
}
