package Suma;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
class sumaNumerosTest {
@Test
@DisplayName("Prueba del método de suma con números positivos")
void testAddPositiveNumbers() {

sumaNumeros calculator = new sumaNumeros();

int expectedResult = 15;
int actual = calculator.sumar(7, 8);
assertEquals(expectedResult, actual, "El método de suma debería funcionar correctamente con números positivos.");
}
@Test
@DisplayName("Prueba del método de suma con un número positivo y un negativo")
void testAddPositiveNegativeNumbers() {

sumaNumeros calculator = new sumaNumeros();

int expectedResult = 2;
int actual = calculator.sumar(10, -8);
assertEquals(expectedResult, actual, "El método de suma debería funcionar correctamente con números positivos y negativos.");
}

//This is an example to see a failed Method
@Test
@DisplayName("Prueba del método de suma con números negativos")
void testAddNegativeNumbers() {

sumaNumeros calculator = new sumaNumeros();

int expectedResult = 2;
int actual = calculator.sumar(-10, -8);
assertEquals(expectedResult, actual, "El método de suma debería funcionar correctamente con números negativos.");
}
}