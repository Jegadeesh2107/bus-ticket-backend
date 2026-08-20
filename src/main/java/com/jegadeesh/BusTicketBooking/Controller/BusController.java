package com.jegadeesh.BusTicketBooking.Controller;


import com.jegadeesh.BusTicketBooking.DTO.BusSearchResult;
import com.jegadeesh.BusTicketBooking.Model.Bus;
import com.jegadeesh.BusTicketBooking.Service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/buses")
public class BusController {
     @Autowired
     private BusService busService;

     @PostMapping
     public Bus saveBus(@RequestBody Bus bus){
         return busService.saveBus(bus);
     }

     @GetMapping
     public List<Bus> getAllBuses(){
         return busService.getAllBus();
     }

     // Returns buses joined with route + live seat-availability info.
     // Called with no params to list every bus (admin table), or with
     // source/destination to power the passenger search page.
     @PutMapping("/{busId}/route/{routeId}")
     public Bus assignRoute(@PathVariable Long busId, @PathVariable Long routeId){
         return busService.assignRoute(busId, routeId);
     }

     @GetMapping("/search")
     public List<BusSearchResult> searchBuses(
             @RequestParam(required = false) String source,
             @RequestParam(required = false) String destination) {
         return busService.searchBuses(source, destination);
     }

     @GetMapping("/{id}")
     public Optional<Bus> getBusById(@PathVariable Long id){
         return busService.getBusById(id);
     }

     @PutMapping("/{id}")
     public Bus UpdateBus(@PathVariable Long id,@RequestBody Bus bus){
         return busService.UpdateBus(id,bus);
     }

     @DeleteMapping("/{id}")
     public String deleteBus(@PathVariable Long id){
         return busService.deleteBus(id);
     }
}
