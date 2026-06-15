package com.hospitalmanagement.hospitalApp.Service;


import com.hospitalmanagement.hospitalApp.Entity.Invoice;

import com.hospitalmanagement.hospitalApp.Entity.Patient;
import com.hospitalmanagement.hospitalApp.Repository.InvoiceRepository;
import com.hospitalmanagement.hospitalApp.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class InvoiceService {


    private InvoiceRepository repository;

    public InvoiceService(InvoiceRepository repository) {
        this.repository = repository;
    }
    @Autowired
    private PatientRepository repositoryP;
    public List<Invoice> getAllInvoice(){
        return repository.findAll();
    }
    public Invoice getInvoice (Long id){
        return repository.findById(id).orElse(null);
    }
    public Invoice saveInvoice(Long pId ,Invoice invoice){
        Patient existingP = repositoryP.findById(pId).orElse(null);

        if (existingP ==null ){
            throw new RuntimeException(" No patient ");
        }
        invoice.setPatient(existingP);
        return repository.save(invoice);
    }
    public Invoice updateInvoice(Long id,Invoice updatedInvoice){
        Invoice existingInvoice = repository.findById(id).orElse(null);
        if (existingInvoice!=null){
            existingInvoice.setAmount(updatedInvoice.getAmount());
            existingInvoice.setPaymentStatus(updatedInvoice.getPaymentStatus());
        }
        return repository.save(existingInvoice);

    }
    public void deleteInvoice(Long id){
        repository.deleteById(id);
    }





}
