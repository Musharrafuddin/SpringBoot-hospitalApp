package com.hospitalmanagement.hospitalApp.Controller;

import com.hospitalmanagement.hospitalApp.Entity.Invoice;

import com.hospitalmanagement.hospitalApp.Service.InvoiceService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    private InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }
    @GetMapping
    public List<Invoice> getAllInvoice(){
        return service.getAllInvoice();
    }
    @GetMapping("/{id}")
    public Invoice getPatient(@PathVariable Long id){
        return service.getInvoice(id);
    }
    @PostMapping
    public Invoice saveInvoice( @RequestParam Long pId,@RequestBody Invoice invoice){
        return service.saveInvoice(pId,invoice);
    }
    @PutMapping("/{id}")
    public Invoice updateInvoice(@PathVariable long id, @RequestBody Invoice invoice){
        return service.updateInvoice(id,invoice);
    }
    @DeleteMapping("/{id}")
    public void deleteInvoice(@PathVariable long id){
        service.deleteInvoice(id);
}
}


