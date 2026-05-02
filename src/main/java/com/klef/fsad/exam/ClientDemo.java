package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ClientDemo implements CommandLineRunner 
{
    private final InvoiceRepository repo;

    public ClientDemo(InvoiceRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) throws Exception 
    {
        // Insert records
        repo.save(new Invoice(101, "Laptop", "2026-05-02", "Paid", 50000));
        repo.save(new Invoice(102, "Mobile", "2026-05-03", "Pending", 25000));

        // HQL equivalent using findAll()
        List<Invoice> list = repo.findAll();

        System.out.println("Invoice Records:");
        for(Invoice i : list)
        {
            System.out.println(
                i.getId()+" "+
                i.getName()+" "+
                i.getDate()+" "+
                i.getStatus()+" "+
                i.getAmount()
            );
        }
    }
}