package domain.model;

import java.util.Objects;

// Value Object
public final class Benefit {

	private final String code;
	private final boolean complex;
	
	public Benefit(
			final String code,
			final boolean complex) {
		this.code = code;
		this.complex = complex;
	}
	
	public String getCode() {
		return code;
	}
	
	public boolean isComplex() {
		return complex;
	}

	@Override
	public int hashCode() {
		return Objects.hash(code, complex);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Benefit other = (Benefit) obj;
		return Objects.equals(code, other.code) && complex == other.complex;
	}
	
}
