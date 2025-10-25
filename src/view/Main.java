package view;

import model.Invoice;
import model.Item;
import service.EmailService;
import service.InvoiceFormatter;

public class Main {
    public static void main(String[] args) {
       
        Invoice invoice = new Invoice("Amanda Dias");
        
        invoice.addItem(new Item("Produto A", 2, 50));
        invoice.addItem(new Item("Produto B", 3, 30));

        
        InvoiceFormatter formatter = new InvoiceFormatter();
        String formattedInvoice = formatter.format(invoice);
        System.out.println(formattedInvoice);
        System.out.println("\n---\n");

        
        EmailService emailService = new EmailService(formatter);
        emailService.sendInvoice(invoice, "amanda@email.com");
    }
}
