
package taller.notas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class CalculadoraNotasTest {

    private final CalculadoraNotas calculadora = new CalculadoraNotas();

    @Test
    public void elPromedioEsLaMediaDeLasDosNotas() {
        Estudiante e = new Estudiante("Prueba", 8.0, 6.0);
        assertEquals(7.0, calculadora.calcularPromedio(e), 0.001);
    }

    @Test
    public void conPromedioSieteApruebaJusto() {
        Estudiante e = new Estudiante("Prueba", 7.0, 7.0);
        assertEquals("APROBADO", calculadora.determinarEstado(e));
    }

    @Test
    public void conPromedioSeisVaASupletorio() {
        Estudiante e = new Estudiante("Prueba", 6.0, 6.0);
        assertEquals("SUPLETORIO", calculadora.determinarEstado(e));
    }

    @Test
    public void conPromedioCincoVaASupletorioJusto() {
        Estudiante e = new Estudiante("Prueba", 5.0, 5.0);
        assertEquals("SUPLETORIO", calculadora.determinarEstado(e));
    }

    @Test
    public void conPromedioMenorACincoReprueba() {
        Estudiante e = new Estudiante("Prueba", 4.0, 5.0);
        assertEquals("REPROBADO", calculadora.determinarEstado(e));
    }

    @Test
    public void unaNotaMayorADiezNoSeAcepta() {
        Estudiante e = new Estudiante("Prueba", 11.0, 8.0);
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularPromedio(e));
    }

    @Test
    public void unaNotaNegativaNoSeAcepta() {
        Estudiante e = new Estudiante("Prueba", -1.0, 8.0);
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularPromedio(e));
    }

    @Test
    public void conPromedioNueveOMasEsExcelente() {
        Estudiante e1 = new Estudiante("Prueba 9.0", 9.0, 9.0);
        Estudiante e2 = new Estudiante("Prueba 9.5", 9.5, 9.5);

        assertEquals("EXCELENTE", calculadora.determinarEstado(e1));
        assertEquals("EXCELENTE", calculadora.determinarEstado(e2));
    }
}
