package PessoaFisica;

import cadastroUsuario.EmpresaPessoa;

public class PessoaFisica extends EmpresaPessoa {

	protected String cpf;
	protected String idade;

	public PessoaFisica(String nome, String cpf, String idade, String email, String estado, String cidade,
			String bairro, String numero, String complemento, String telefone) {
		super(nome, email, estado, cidade, bairro, numero, complemento, telefone);
		this.cpf = cpf;
		this.idade = idade;

	}

	public String getCpf() {
		return cpf;
	}

	public String getIdade() {
		return idade;
	}

//	@Override
//	public void mostrarDados() {
//		super.mostrarDados();
//		System.out.println("CPF: " + cpf);
//		System.out.println("Idade: " + idade);
	
	@Override
	public String toString() {
	    return "Pessoa Física" +
	           "\nNome: " + nome +
	           "\nCPF: " + cpf +
	           "\nIdade: " + idade +
	           "\nEmail: " + email +
	           "\nTelefone: " + telefone +
	           "\nUF: " + estado +
	           "\nCidade: " + cidade +
	           "\nBairro: " + bairro +
	           "\nNumero: " + numero +
	           "\nComplemento: " + complemento;

	}}
