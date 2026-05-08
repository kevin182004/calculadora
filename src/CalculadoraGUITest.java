import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraGUITest {

    @org.junit.jupiter.api.Test
    void sumar()
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        int resulatado = calculadora.sumar(5,9);
        assertEquals(14,resulatado);
    }
    @ParameterizedTest
    @CsvSource({
            "3,-3,0",
            "7,9,16",
            "9,-1,8",
            "1,-8,-7",
            "4,-5,-1",
    })
    void sumarParametrizado(int num1, int num2, int esperado)
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        int resulatado = calculadora.sumar(num1,num2);
        assertEquals(esperado,resulatado);
    }

    @org.junit.jupiter.api.Test
    void restar()
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        int resulatado = calculadora.restar(10,5);
        assertEquals(5,resulatado);
    }

    @ParameterizedTest
    @CsvSource({
            "3,-3,6",
            "7,9,-2",
            "9,-1,10",
            "1,-8,9",
            "4,-5,9",
    })
    void restarParametrizado(int num1, int num2, int esperado)
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        int resulatado = calculadora.restar(num1,num2);
        assertEquals(esperado,resulatado);
    }


    @org.junit.jupiter.api.Test
    void dividir()
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        double resulatado = calculadora.dividir(5,0);
        assertEquals(0.5,resulatado, 0.5);

    }

    @ParameterizedTest
    @CsvSource({
            "3,-3,-1",
            "7,9,-0.7",
            "9,-1,-9",
            "1,-8,-0.125",
            "4,-5,-0.8",

    })
    void dividirParametrizado(int num1, int num2, int esperado)
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        double resulatado = calculadora.dividir(num1,num2);
        assertEquals(esperado,resulatado);
    }


    @org.junit.jupiter.api.Test
    void multiplicar()
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        int resulatado = calculadora.multiplicar(5,9);
        assertEquals(45,resulatado);
    }

    @ParameterizedTest
    @CsvSource({
            "3,-3,-9",
            "7,9,63",
            "9,-1,-9",
            "1,-8,-8 ",
            "4,-5,-20",

    })
    void multiclicarParametrizado(int num1, int num2, int esperado)
    {
        CalculadoraGUI calculadora = new CalculadoraGUI();
        int resulatado = calculadora.multiplicar(num1,num2);
        assertEquals(esperado,resulatado);
    }
}