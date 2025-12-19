package biydaalt2;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import lab3.MyStack;

public class CarParking {

	MyStack park;

	MyStack parkBack;

	public CarParking() {
		park = new MyStack();
		parkBack = new MyStack();
	}

	void Start() {

		try {
			File file = new File("cars.txt");
			FileReader reader = new FileReader(file);
			BufferedReader read = new BufferedReader(reader);
			try {
				while (true) {
					String[] str = read.readLine().split(" ");

					Process(str[0], str[1]);
				}
			} catch (Exception e) {

			}
			read.close();
		} catch (Exception e) {

		}
	}

	void Process(String progress, String code) {

		String result;
		if (progress.equals("A")) {
			result = Input(code);
		} else {
			result = Output(code);
		}

		System.out.println((progress.equals("A") ? "Arrival  " : "Departure") + " " + code + " -> " + result);
	}

	String Input(String code) {

		if (park.size() == 10) {
			return "Garage full, this car cannot enter.";
		}

		Car c = new Car(code);
		park.push(c);
		return "There is room";
	}

	String Output(String code) {
		int num = 0;
		while (park.size() > 0) {
			num++;
			Car c = (Car) park.pop();

			if (c.Check(code)) {

				while (parkBack.size() > 0) {
					park.push(parkBack.pop());
				}
				return num + " cars moved out";
			}

			parkBack.push(c);
		}

		while (parkBack.size() > 0) {
			park.push(parkBack.pop());
		}
		return "This car no inside this park";
	}
}