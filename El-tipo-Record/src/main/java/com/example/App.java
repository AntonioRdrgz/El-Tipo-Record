import java.math.BigDecimal;

void main() {

	//Utilizando el patron Creacional(Factoria) Builder
	Estudiante estudiante1 = Estudiante.builder()
			.nombre("Mario")
			.beca(new BigDecimal("3500.45"))
			.build();
			
	IO.println(estudiante1);
	
}