package Main;

import java.time.LocalDateTime;
import java.util.Scanner;
import SistemaEventos.SistemaEventos;
import cadastroUsuario.EmpresaPessoa;
import CategoriaEvento.Categorias;
import PessoaFisica.PessoaFisica;
import PessoaJuridica.PessoaJuridica;
import CadastroEventos.CadastroEventos;

public class Main {

	public static void main(String[] args) {

		String cpf = null;
		String idade = null;
		String cnpj = null;
		String ie = null;

		Scanner scan = new Scanner(System.in);
		SistemaEventos sistema = new SistemaEventos();

		sistema.carregarTudo();

		int opcao;

		do {
			System.out.println("--- AMBIENTE DE EVENTOS ---");
			System.out.println("1 - Cadastrar evento");
			System.out.println("2 - Cadastrar participante");
			System.out.println("3 - Listar Participantes");
			System.out.println("4 - Listar eventos");
			System.out.println("5 - Eventos passados");
			System.out.println("6 - Eventos ocorrendo agora");
			System.out.println("0 - Sair");

			opcao = scan.nextInt();
			scan.nextLine();

			switch (opcao) {
			case 1:
				System.out.print("Nome: ");
				String nome = scan.nextLine();

				System.out.print("Responsável: ");
				String responsavel = scan.nextLine();

				System.out.print("Categoria (FESTIVAL, ESPORTIVO, CULINARIA, CULTURAL, NEGOCIOS, EDUCACIONAL, OUTROS)");
				Categorias categoria = Categorias.valueOf(scan.nextLine().toUpperCase());

				System.out.print("Local: ");
				String local = scan.nextLine();

				System.out.print("Ano: ");
				int ano = scan.nextInt();

				System.out.print("Mês: ");
				int mes = scan.nextInt();

				System.out.print("Dia: ");
				int dia = scan.nextInt();

				System.out.print("Hora: ");
				int hora = scan.nextInt();

				scan.nextLine();

				System.out.print("Descrição: ");
				String descricao = scan.nextLine();

				LocalDateTime data = LocalDateTime.of(ano, mes, dia, hora, 0);

				CadastroEventos evento = new CadastroEventos(nome, descricao, responsavel, categoria, local, data);

				sistema.adicionarEvento(evento);

				break;

			case 2:

				System.out.println("Escolha um evento:");
				for (int i = 0; i < sistema.listarEvento().size(); i++) {
					System.out.println(i + " - " + sistema.listarEvento().get(i).getNome());
				}

				int idxEvento = scan.nextInt();
				scan.nextLine();

				CadastroEventos eventoEscolhido = sistema.listarEvento().get(idxEvento);

				System.out.println("Tipo do participante");
				System.out.println("1 - Pessoa Física");
				System.out.println("2 - Pessoa Jurídica");

				int tipoPessoa = scan.nextInt();
				scan.nextLine();

				System.out.print("Nome participante: ");
				String nomeParticipante = scan.nextLine();

				if (tipoPessoa == 1) {
					System.out.println("CPF: ");
					cpf = scan.nextLine();
					System.out.println("Idade: ");
					idade = scan.nextLine();
				} else {
					System.out.println("CNPJ: ");
					cnpj = scan.nextLine();
					System.out.println("IE: ");
					ie = scan.nextLine();

				}

				System.out.print("Email: ");
				String email = scan.nextLine();

				System.out.print("Telefone: ");
				String telefone = scan.nextLine();

				System.out.print("Estado: ");
				String estado = scan.nextLine();

				System.out.print("Cidade: ");
				String cidade = scan.nextLine();

				System.out.print("Bairro: ");
				String bairro = scan.nextLine();

				System.out.print("Numero: ");
				String numero = scan.nextLine();

				System.out.print("Complemento: ");
				String complemento = scan.nextLine();

				EmpresaPessoa pessoa;

				if (tipoPessoa == 1) {
					pessoa = new PessoaFisica(nomeParticipante, cpf, idade, email, estado, cidade, bairro, numero,
							complemento, telefone);
				} else {
					pessoa = new PessoaJuridica(nomeParticipante, cnpj, ie, email, estado, cidade, bairro, numero,
							complemento, telefone);
				}

				eventoEscolhido.adicionarParticipante(pessoa);

				System.out.println("Participante adicionado!");

				break;

			case 3:

				System.out.println("Escolha um evento:");
				for (int i = 0; i < sistema.listarEvento().size(); i++) {
					System.out.println(i + " - " + sistema.listarEvento().get(i).getNome());
				}

				int idx = scan.nextInt();
				scan.nextLine();

				CadastroEventos evento1 = sistema.listarEvento().get(idx);

				for (EmpresaPessoa p : evento1.getParticipantes()) {
					p.mostrarDados();
				}

				break;

			case 4:
				sistema.ordenarEventos();

				for (CadastroEventos e : sistema.listarEvento()) {
					System.out.println(e);
				}
				break;

			case 5:
				sistema.mostrarEventosPassados();
				break;

			case 6:
				sistema.mostrarEventoOcorrendoAgora();
				break;

			}
		} while (opcao != 0);

		sistema.salvarEventos();
		sistema.salvarParticipante();
		scan.close();
		System.out.println("Sistema encerrado.");
	}

}
