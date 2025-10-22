package Relações_entre_classes2;

public class MainEmpresa {

	public static void main(String[] args) {
		
		Empresa empresa = new Empresa("JavaLand", null);
		Departamento departamento = new Departamento("RH");

		System.out.println("Empresa é: " + empresa.getNome() + " e o departamento " + departamento.getTipo());
	
	}

}
