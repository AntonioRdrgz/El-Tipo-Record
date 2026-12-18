import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;

void main() {
	
	 // Ejemplo del tipo BigDecimal, especialmente creado para almacenar currency (moneda)
	 
	BigDecimal salario;
	
	salario = new BigDecimal(3500.45);
	 
	// imprimir salario como en java 25, io.println("Salario: " + salario);
	
	IO.println("Salario: " + salario);
	

	// Tres estudiantes: dos hombres y una mujer
	Estudiante estudiante1 = new Estudiante(
			"Juan",
			"García",
			"López",
			Genero.HOMBRE,
			6,
			LocalDate.of(2024, 9, 1),
			LocalDate.of(2003, 5, 14),
			Facultad.INFORMATICA,
			new BigDecimal(1200.00));
	Estudiante estudiante2 = new Estudiante(
			"Pedro",
			"Martínez",
			"Ruiz",
			Genero.HOMBRE,
			5,
			LocalDate.of(2024, 9, 1),
			LocalDate.of(2002, 11, 3),
			Facultad.INGENIERIA,
			new BigDecimal(0.00));
	Estudiante estudiante3 = new Estudiante(
			"María",
			"Fernández",
			"Sánchez",
			Genero.MUJER,
			7,
			LocalDate.of(2024, 9, 1),
			LocalDate.of(2004, 2, 28),
			Facultad.BIOLOGIA,
			new BigDecimal(1500.50));

	List<Estudiante> estudiantes = List.of(estudiante1, estudiante2, estudiante3);
	estudiantes.forEach(IO::println);
	
}