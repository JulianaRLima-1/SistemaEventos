package cadastroUsuario;

public class EmpresaPessoa {
	protected String nome;
	protected String cpfpj;
	protected String email;
	protected String estado;
	protected String cidade;
	protected String bairro;
	protected String numero;
	protected String complemento;
	protected String telefone;
	
	public EmpresaPessoa(String nome, String cpfpj, String email, String estado, String cidade, String bairro, String numero, String 
			complemento, String telefone) {
	this.nome = nome;
	this.cpfpj = cpfpj;
	this.email = email;
	this.estado =estado;
	this.cidade = cidade;
	this.bairro = bairro;
	this.numero = numero;
	this.complemento = complemento;
	this.telefone = telefone;

}

 public String getNome() {
	 return nome;
 }

 public String getCpfpj() {
	 return cpfpj;
 }
 
 public String getEmail() {
	 return email;
 }
  
 public String getEstado() {
	 return estado;
 }

 public String getCidade() {
	 return cidade;
 }

 public String getBairro() {
	 return bairro;
 }

 public String getNumero() {
	 return numero;
 }

 public String getComplemento() {
	 return complemento;
 }

 public String getTelefone() {
	 return telefone;
 }
 
 public void MostrarDados() {
	 System.out.println("Nome:" + nome);
	 System.out.println("Cpf/CNPJ:" + cpfpj);
	 System.out.println("Email:" + email);
	 System.out.println("Estado:" + estado);
	 System.out.println("Cidade:" + cidade);
	 System.out.println("Bairro:" + bairro);
	 System.out.println("Numero:" + numero);
	 System.out.println("Complemento:" + complemento);
	 System.out.println("Telefone:" + telefone);
 }
}

 
 
