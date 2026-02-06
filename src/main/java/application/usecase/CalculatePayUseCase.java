package application.usecase;

import domain.model.Affiliate;
import domain.model.Benefit;
import domain.model.CalculatePay;
import domain.model.Money;

public class CalculatePayUseCase {

	private final CalculatePay calculatePay;
	
	public CalculatePayUseCase() {
		calculatePay = new CalculatePay();
	}
	
	public Money execute(
			final Affiliate affiliate,
			final Benefit benefit,
			final Money baseValue) {
		return calculatePay.calculate(
				affiliate, benefit, baseValue);
	}
	
}
