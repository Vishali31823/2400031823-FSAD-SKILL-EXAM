package com.klef.fsad.exam;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

	private final PaymentRepository pr;
	
	public PaymentService(PaymentRepository paymentRepository) {
        this.pr = paymentRepository;
    }

	
    public Payment addPayment(Payment payment) {
        return pr.save(payment);
    }

    
    public List<Payment> getAllPayments(){
    	return pr.findAll();
    }

}