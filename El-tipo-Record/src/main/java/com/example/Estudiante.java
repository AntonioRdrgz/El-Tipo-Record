/*El tipo Record no lo busques en la documentación de Java 8, porque es posterior.
 *
 * Automatiza todo lo que normalmente hacemos con una clase bien diseñada, que:
 * 1. Automaticamente a las propiedades les pone modificador de acceso privado.
 * 2. Genera los metodos de acceso con el mismo nombre que las propiedades del Record(solo equivalente a getter).
 * 3. Genera los constructores sin parametros y el que incluye todos los campos del Record.
 * 4. Genera los metodos toString(), equals and hashCode().
 * 
 * Entonces, ¿Se necesitan ya las clases? Si, se siguen necesitando en aquellas situaciones donde sea necesario
 * modificar el objeto creado porque el record es INMUTABLE (una vez creado no se puede modificar).
 * El Record tampoco se puede heredar ni él hereda de nadie.
 * El Record si puede implementar interfaces (Aun no las hemos estudiado).
 * Es especialmente util para los DTOs (Data Transfer Objects) que tampoco hemos visto todavia.
 * 
 * ¿Para qué el Record necesita de Lombok?. En princio para nada, pero si utilizas el patron Builder de Lombok
 * te facilita la creacion o instanciacion
 */

package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Builder;


@Builder
public record Estudiante(
		String nombre,
		String apellido1,
		String apellido2,
		Genero genero,
		int totalAsignaturas,
		LocalDate fechaAlta,
		LocalDate fechaNacimiento,
		Facultad facultad,
		BigDecimal beca
		) {

}