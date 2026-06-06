package PessoaJuridica;

import cadastroUsuario.EmpresaPessoa;

public class PessoaJuridica extends EmpresaPessoa {
	protected String cnpj;
	protected String ie;

	public PessoaJuridica(String nome, String cnpj, String ie, String email, String estado, String cidade,
			String bairro, String numero, String complemento, String telefone) {
		super(nome, email, estado, cidade, bairro, numero, complemento, telefone);
		this.cnpj = cnpj;
		this.ie = ie;

	}

	public String getCnpj() {
		return cnpj;
	}

	public String getIe() {
		return ie;
	}

	@Override
//	public void mostrarDados() {
//		super.mostrarDados();
//		System.out.println("CNPJ: " + cnpj);
//  	System.out.println("IE: " + ie);
	
	public String toString() {
	    return "Pessoa Física" +
		           "\nNome: " + nome +
		           "\nCNPJ: " + cnpj +
		           "\nIE: " + ie +
		           "\nEmail: " + email +
		           "\nTelefone: " + telefone +
		           "\nUF: " + estado +
		           "\nCidade: " + cidade +
		           "\nBairro: " + bairro +
		           "\nNumero: " + numero +
		           "\nComplemento: " + complemento;
	}

}
