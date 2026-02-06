package domain.model;

import java.math.BigDecimal;
import java.util.Objects;

// Value Object
public class Money {

	private final BigDecimal value;
	
	public Money(
			final BigDecimal value) {
		this.value = value;
	}
	
	public BigDecimal getValue() {
		return value;
	}
	
	public Money applyPersentage(
			final BigDecimal percentage){
		return new Money(value.multiply(percentage)
				.divide(BigDecimal.valueOf(100)));
	}

	@Override
	public int hashCode() {
		return Objects.hash(value);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass()) return false;
		Money other = (Money) obj;
		return Objects.equals(value, other.value);
	}

}
