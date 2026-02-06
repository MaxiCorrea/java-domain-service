package domain.model;

import java.math.BigDecimal;
import java.util.Objects;

// Entity
public class Plan {

	private final String code;
	private final BigDecimal percentagePay;
	
	public Plan(
			final String code,
			final BigDecimal percentagePay) {
		this.code = code;
		this.percentagePay = percentagePay;
	}
	
	public String getCode() {
		return code;
	}
	
	public BigDecimal getPercentagePay() {
		return percentagePay;
	}

	@Override
	public int hashCode() {
		return Objects.hash(code);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass())
			return false;
		Plan other = (Plan) obj;
		return Objects.equals(code, other.code);
	}

}
