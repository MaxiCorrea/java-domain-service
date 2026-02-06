package domain.model;

import static java.math.BigDecimal.ZERO;

// Domain Service
public class CalculatePay {

	public Money calculate(
			final Affiliate affiliate,
			final Benefit benefit,
			final Money baseValue) {
		
		validateComplex(benefit, affiliate);
		validateAge(affiliate);
		return baseValue.applyPersentage(
				affiliate.getPlan().getPercentagePay());
	}

	private void validateComplex(
			final Benefit benefit, 
			final Affiliate affiliate) {
		if(benefit.isComplex() && affiliate.getPlan()
				.getPercentagePay().compareTo(ZERO) == 0) {
			throw new IllegalStateException();
		}
	}

	private void validateAge(
			final Affiliate affiliate) {
		if(affiliate.getAge() > 65)
			throw new IllegalStateException();
	}
	
}
