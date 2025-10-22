package Relações_entre_classes2;

public class MainLivros {

	public static void main(String[] args) {
		Livro livro = new Livro("Harry Poter", "J. K. Rowling");

		System.out.println(livro.getTitulo() + " criado pela autora " + livro.getAutor());
	}

}
