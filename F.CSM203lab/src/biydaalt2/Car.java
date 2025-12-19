package biydaalt2;

public class Car {
	private String code;

	public Car(String c) {
		code = c;
	}

	public boolean Check(String str) {
		return code.equals(str);
	}

}