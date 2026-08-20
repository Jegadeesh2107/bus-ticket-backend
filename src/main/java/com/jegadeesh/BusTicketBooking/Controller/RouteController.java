package com.jegadeesh.BusTicketBooking.Controller;

import com.jegadeesh.BusTicketBooking.Model.Route;
import com.jegadeesh.BusTicketBooking.Service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @PostMapping
    public Route saveRoute(@RequestBody Route route){
        return routeService.saveRoute(route);
    }

    @GetMapping
    public List<Route> getAllRoute(){
        return routeService.getAllRoute();
    }

    @GetMapping("/{id}")
    public Optional<Route> getRouteById(@PathVariable Long id){
        return routeService.getRouteById(id);
    }

    @PutMapping("/{id}")
    public Route updateRoute(@PathVariable Long id,@RequestBody Route route){
        return routeService.updateRoute(id,route);
    }

    @DeleteMapping("/{id}")
    public String deleteRoute(@PathVariable Long id){
        return routeService.deleteRoute(id);
    }
}
