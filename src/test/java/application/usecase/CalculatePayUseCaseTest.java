package application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import domain.model.Affiliate;
import domain.model.Benefit;
import domain.model.Money;
import domain.model.Plan;

class CalculatePayUseCaseTest {

	@Test
	void calculatePaySuccessfuly() {
		Plan plan = new Plan("CODE", new BigDecimal("20")); 
		Affiliate affiliate = new Affiliate(50, plan);
		Benefit benefit = new Benefit("code", false);
		Money baseValue = new Money(new BigDecimal("1000"));
		CalculatePayUseCase usecase = new CalculatePayUseCase();
		Money result = usecase.execute(affiliate, benefit, baseValue);
		assertEquals( new Money(new BigDecimal("200")), result);
	}

}
