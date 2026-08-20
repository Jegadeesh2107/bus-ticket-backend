package com.jegadeesh.BusTicketBooking.Controller;

import com.jegadeesh.BusTicketBooking.DTO.PaymentRequest;
import com.jegadeesh.BusTicketBooking.Model.Payment;
import com.jegadeesh.BusTicketBooking.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Payment savePayment(@RequestBody Payment payment){
        return paymentService.savePayment(payment);
    }

    @PostMapping("/pay")
    public Payment pay(@RequestBody PaymentRequest request){
        return paymentService.pay(request);
    }

    @GetMapping
    public List<Payment> getAllPayment(){
        return paymentService.getAllPayment();
    }

    @GetMapping("/{id}")
    public Optional<Payment> getPaymentById(@PathVariable Long id){
        return paymentService.getPaymentById(id);
    }
    @PutMapping("/{id}")
    public Payment updatePayment(@PathVariable Long id,
                                 @RequestBody Payment payment) {

        return paymentService.updatePayment(id, payment);
    }

    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Long id){
        return paymentService.deletePayment(id);
    }
}
