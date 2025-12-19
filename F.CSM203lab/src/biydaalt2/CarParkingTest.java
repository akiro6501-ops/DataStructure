package biydaalt2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CarParking тестүүд")
public class CarParkingTest {

	private CarParking parking;

	@BeforeEach
	public void setUp() {
		parking = new CarParking();
	}

	@Nested
	@DisplayName("Машин оруулах тестүүд")
	class InputTests {

		@Test
		@DisplayName("Эхний машин оруулах")
		void testInputFirstCar() {
			String result = parking.Input("UB01-23");
			assertEquals("There is room", result);
		}

		@Test
		@DisplayName("Олон машин оруулах")
		void testInputMultipleCars() {
			parking.Input("UB01-23");
			parking.Input("UB02-34");
			parking.Input("UB03-45");

			assertEquals(3, parking.park.size());
		}

		@Test
		@DisplayName("Зогсоол дүүрсэн үед машин оруулах")
		void testInputGarageFull() {

			for (int i = 0; i < 10; i++) {
				parking.Input("CAR" + i);
			}

			String result = parking.Input("CAR11");
			assertEquals("Garage full, this car cannot enter.", result);
		}

		@Test
		@DisplayName("Зогсоолын багтаамж шалгах")
		void testParkCapacity() {
			for (int i = 0; i < 10; i++) {
				String result = parking.Input("CAR" + i);
				assertEquals("There is room", result);
			}
			assertEquals(10, parking.park.size());
		}
	}

	@Nested
	@DisplayName("Машин гаргах тестүүд")
	class OutputTests {

		@Test
		@DisplayName("Хамгийн дээд машин гаргах")
		void testOutputFirstCar() {
			parking.Input("UB01-23");
			String result = parking.Output("UB01-23");
			assertEquals("1 cars moved out", result);
		}

		@Test
		@DisplayName("Зогсоолд байхгүй машин гаргах")
		void testOutputCarNotInPark() {
			parking.Input("UB01-23");
			parking.Input("UB02-34");

			String result = parking.Output("UB99-99");
			assertEquals("This car no inside this park", result);
		}

		@Test
		@DisplayName("Дунд байрлалаас машин гаргах")
		void testOutputMiddleCar() {

			parking.Input("CAR1");
			parking.Input("CAR2");
			parking.Input("CAR3");

			String result = parking.Output("CAR2");
			assertEquals("2 cars moved out", result);

			assertEquals(2, parking.park.size());
		}

		@Test
		@DisplayName("Хамгийн доод машин гаргах")
		void testOutputBottomCar() {

			for (int i = 1; i <= 5; i++) {
				parking.Input("CAR" + i);
			}

			String result = parking.Output("CAR1");
			assertEquals("5 cars moved out", result);

			assertEquals(4, parking.park.size());
		}

		@Test
		@DisplayName("Дүүрсэн зогсоолоос машин гаргасны дараа шинэ машин оруулах")
		void testOutputAfterFullAndRemoval() {

			for (int i = 0; i < 10; i++) {
				parking.Input("CAR" + i);
			}

			parking.Output("CAR5");

			String result = parking.Input("NEW01");
			assertEquals("There is room", result);
		}

		@Test
		@DisplayName("Хоосон зогсоолоос машин гаргах")
		void testEmptyParkOutput() {
			String result = parking.Output("UB01-23");
			assertEquals("This car no inside this park", result);
		}
	}

	@Nested
	@DisplayName("Process функцийн тестүүд")
	class ProcessTests {

		@Test
		@DisplayName("Машин ирэх процесс (Arrival)")
		void testProcessArrival() {
			parking.Process("A", "UB01-23");
			assertEquals(1, parking.park.size());
		}

		@Test
		@DisplayName("Машин явах процесс (Departure)")
		void testProcessDeparture() {
			parking.Input("UB01-23");
			parking.Process("D", "UB01-23");
			assertEquals(0, parking.park.size());
		}

		@Test
		@DisplayName("Файлын эхний мөрүүдийг боловсруулах")
		void testComplexScenario() {
			parking.Process("A", "AR48-50");
			parking.Process("A", "UB21-22");
			parking.Process("A", "UB11-11");
			parking.Process("D", "AR48-50");

			assertEquals(2, parking.park.size());
		}
	}

	@Nested
	@DisplayName("Car классын тестүүд")
	class CarTests {

		@Test
		@DisplayName("Машины дугаар тохирох эсэхийг шалгах")
		void testCarCheck() {
			Car car = new Car("UB01-23");
			assertTrue(car.Check("UB01-23"));
			assertFalse(car.Check("UB99-99"));
		}

		@Test
		@DisplayName("Өөр өөр дугаартай машинууд")
		void testDifferentCarCodes() {
			Car car1 = new Car("UB01-23");
			Car car2 = new Car("AR48-50");

			assertTrue(car1.Check("UB01-23"));
			assertTrue(car2.Check("AR48-50"));
			assertFalse(car1.Check("AR48-50"));
			assertFalse(car2.Check("UB01-23"));
		}
	}

	@Nested
	@DisplayName("Туслах зогсоолын тестүүд")
	class ParkBackTests {

		@Test
		@DisplayName("parkBack цэвэрлэгдэх эсэхийг шалгах")
		void testParkBackClearedAfterOperation() {

			parking.Input("CAR1");
			parking.Input("CAR2");
			parking.Input("CAR3");

			parking.Output("CAR2");

			assertEquals(0, parking.parkBack.size());
		}

		@Test
		@DisplayName("Машин гаргасны дараах дараалал шалгах")
		void testOrderAfterRemoval() {
			parking.Input("CAR1");
			parking.Input("CAR2");
			parking.Input("CAR3");
			parking.Input("CAR4");

			parking.Output("CAR3");

			String result = parking.Output("CAR4");
			assertEquals("1 cars moved out", result);
		}
	}

	@Nested
	@DisplayName("Нарийн төвөгтэй сценариуд")
	class ComplexScenarios {

		@Test
		@DisplayName("Олон үйлдлийн дараалал")
		void testMultipleOperations() {
			parking.Input("CAR1");
			parking.Input("CAR2");
			parking.Input("CAR3");

			parking.Output("CAR1");
			assertEquals(2, parking.park.size());

			parking.Input("CAR4");
			assertEquals(3, parking.park.size());

			parking.Output("CAR2");
			assertEquals(2, parking.park.size());
		}

		@Test
		@DisplayName("Бүх машинуудыг гаргах")
		void testRemoveAllCars() {
			for (int i = 1; i <= 5; i++) {
				parking.Input("CAR" + i);
			}

			for (int i = 5; i >= 1; i--) {
				parking.Output("CAR" + i);
			}

			assertEquals(0, parking.park.size());
		}

		@Test
		@DisplayName("Файл дахь бодит кейс")
		void testRealFileScenario() {
			parking.Process("A", "AR48-50");
			parking.Process("A", "UB21-22");
			parking.Process("A", "UB11-11");
			assertEquals(3, parking.park.size());

			parking.Process("D", "AR48-50");
			assertEquals(2, parking.park.size());

			parking.Process("A", "HO66-66");
			parking.Process("A", "UB00-01");
			assertEquals(4, parking.park.size());

			parking.Process("D", "UB11-11");
			assertEquals(3, parking.park.size());
		}
	}
}