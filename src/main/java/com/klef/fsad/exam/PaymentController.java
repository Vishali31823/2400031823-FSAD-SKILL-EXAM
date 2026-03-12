package com.klef.fsad.exam;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

	private final PaymentService ps;


	public PaymentController(PaymentService paymentService) {
		this.ps = paymentService;
	}


	@PostMapping("/add")
	public Payment addPayment(@RequestBody Payment payment) {
		return ps.addPayment(payment);
	}

	@GetMapping("/display")
	public List<Payment> getAllPayments() {
		return ps.getAllPayments();
	}

}