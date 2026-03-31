package CadastroEventos;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import CategoriaEvento.Categorias;
import cadastroUsuario.EmpresaPessoa;

public class CadastroEventos {
	private String nome;
	private String descricao;
	private String responsavel;
	private Categorias categoria;
	private String local;
	private LocalDateTime datahora;
	
	private List<EmpresaPessoa> participantes = new ArrayList<>();
	
	public CadastroEventos(String nome, String descricao, String responsavel, Categorias categoria, String local,
			LocalDateTime datahora) {
		this.nome = nome;
		this.descricao = descricao;
		this.responsavel = responsavel;
		this.categoria = categoria;
		this.local = local;
		this.datahora = datahora;
	}
	
	public String getNome() {
		return nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public String getResponsavel() {
		return responsavel;
	}

	public Categorias getCategoria() {
		return categoria;
	}

	public String getLocal() {
		return local;
	}

	public LocalDateTime getDataHora() {
		return datahora;
	}
	
	public void adicionarParticipante(EmpresaPessoa participante) {
		participantes.add(participante);
	}
	
	public void removerParticipante(EmpresaPessoa participante) {
		participantes.remove(participante);
	}
	
	public List<EmpresaPessoa> getParticipante(){
		return participantes;
	}

	public String toFileString() {
		return nome + ";" + descricao + ";" + responsavel + ";" + categoria + ";" + local + ";" + datahora;
	}
	
	public static CadastroEventos fromFileString(String linha) {
	  
		String[] dados = linha.split(";");
		
		return new CadastroEventos(
				dados[0],
				dados[1],
				dados[2],
				Categorias.valueOf(dados[3]),
				dados[4],
			    LocalDateTime.parse(dados[5])
				);
	}
	
	@Override
	public String toString() {
		return "Evento:" + nome +
				"\nDescricao:" + descricao +
				"\nResponsavel:" + responsavel +
				"\nCategoria:" + categoria + 
				"\nLocal:" + local +
				"\nData e Hora:" + datahora +
				"\n";
	}

}
