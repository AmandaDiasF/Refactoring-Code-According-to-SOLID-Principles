package service;
import model.Invoice;

public class EmailService {
	private InvoiceFormatter formatter;
	
	public EmailService(InvoiceFormatter formatter) {
			this.formatter = new InvoiceFormatter();
	}
	
	 public void sendInvoice(Invoice invoice, String email) {
	        String formattedInvoice = formatter.format(invoice);
	        // Simulando envio de email
	        System.out.println("Sending invoice to " + email + ":\n" + formattedInvoice);
	    }

}
