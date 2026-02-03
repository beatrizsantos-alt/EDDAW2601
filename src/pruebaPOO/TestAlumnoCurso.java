package pruebaPOO;

public class TestAlumnoCurso {

	public static void main(String[] args) {
	
		Curso C1 = new Curso();
		Curso C2 = new Curso(342);
		Curso C3 = new Curso(348, "DAW3", true);
	
		Alumno Al1= new Alumno();
		Alumno Al2= new Alumno(143);
		Alumno Al3= new Alumno(122, "7939987Q", "Juán", "López", 50.0, true, C1);
		Alumno Al4= new Alumno(123, "5667878U", "Pepe", "García", 100.0, false, new Curso (443, "ASI3", false));
		
		Curso C4= Al2.getCursoMatriculado();
		System.out.println(C4);

		
	

	}

}
