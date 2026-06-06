package SistemaEventos;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import CadastroEventos.CadastroEventos;
import PessoaFisica.PessoaFisica;
import PessoaJuridica.PessoaJuridica;
import cadastroUsuario.EmpresaPessoa;

public class SistemaEventos {
	private List<CadastroEventos> eventos = new ArrayList<>();
	private final String ARQUIVO = "events.data";

	public void adicionarEvento(CadastroEventos evento) {
		eventos.add(evento);
//		System.out.println("Evento cadastrado com sucesso!");
	}

	public List<CadastroEventos> listarEvento() {
		return eventos;
	}

	public void ordenarEventos() {
		eventos.sort(Comparator.comparing(CadastroEventos::getDataHora));
	}

	public String mostrarEventosPassados() {

	    StringBuilder texto = new StringBuilder();

	    LocalDateTime agora = LocalDateTime.now();

	    for (CadastroEventos e : eventos) {

	        if (e.getDataHora().isBefore(agora)) {
	            texto.append(e.toString());
	            texto.append("\n");
	        }
	    }

	    return texto.toString();
	}
	
	public String mostrarEventoOcorrendoAgora() {

	    StringBuilder texto = new StringBuilder();

	    LocalDateTime agora = LocalDateTime.now();

	    boolean encontrou = false;

	    for (CadastroEventos e : eventos) {

	        if (e.getDataHora().getHour() == agora.getHour()) {

	            texto.append("Evento acontecendo agora:\n");
	            texto.append(e.toString());
	            texto.append("\n");

	            encontrou = true;
	        }
	    }

	    if (!encontrou) {
	        texto.append("Sem eventos ocorrendo no momento.");
	    }

	    return texto.toString();
	}
	
	public void salvarEventos() {

	    File file = new File(ARQUIVO);

	    try (BufferedWriter write =
	            new BufferedWriter(new FileWriter(file))) {

	        for (CadastroEventos e : eventos) {
	            write.write(e.toFileString());
	            write.newLine();
	        }

	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	public void carregarEventos() {
	    File file = new File(ARQUIVO);

	    if (!file.exists())
	        return;

	    eventos.clear();

	    try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {

	        String linha;

	        while ((linha = reader.readLine()) != null) {

	            CadastroEventos evento =
	                    CadastroEventos.fromFileString(linha);

	            if (evento != null) {
	                eventos.add(evento);
	            }
	        }

	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	public void salvarParticipante() {

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("participante.data"))) {
			
			for (CadastroEventos e : eventos) {
				for (EmpresaPessoa p : e.getParticipantes()) {
					
					String tipo = p.getClass().getSimpleName();
					
					String documento = "";
					String extra = "";
					
					if (p instanceof PessoaFisica) {
						PessoaFisica pf = (PessoaFisica) p;
						documento = pf.getCpf();
						extra = pf.getIdade();
					} 
					else
					 if (p instanceof PessoaJuridica) {
						PessoaJuridica pj = (PessoaJuridica) p;
						documento = pj.getCnpj();
						extra = pj.getIe();	
					}
					
					writer.write(
							e.getNome() + ";" + 
					        tipo + ";" + 
						    p.getNome() + ";" +
					        documento + ";" +
						    extra + ";" +
						    p.getEmail() + ";" + 
					        p.getTelefone() + ";" +
							p.getEstado() + ";" + 
					        p.getCidade() + ";" + 
							p.getBairro() + ";" + 
					        p.getComplemento() + ";" +
							p.getNumero());
					writer.newLine();
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void carregarParticipante() {

		File file = new File("participante.data");
		if (!file.exists())
			return;

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

			String linha;

			while ((linha = reader.readLine()) != null) {

				String[] dados = linha.split(";");

				if (dados.length < 12)
					continue;

				String nomeEvento = dados[0];
				String tipo = dados[1];
				String nomeParticipante = dados[2];
				String documento = dados[3];
				String extra = dados[4];
				String email = dados[5];
				String telefone = dados[6];
				String estado = dados[7];
				String cidade = dados[8];
				String bairro = dados[9];
				String complemento = dados[10];
				String numero = dados[11];

				EmpresaPessoa participante;
				
				if (tipo.equals("PessoaFisica")) {
					participante = new PessoaFisica(
							nomeParticipante,
							documento,
							extra,
							email,
							estado,
							cidade,
							bairro,
							numero, 
							complemento,
							telefone);
				} else {
					participante = new PessoaJuridica(
							nomeParticipante,
							documento,
							extra,
							email,
							estado,
							cidade,
							bairro,
							numero,
							complemento,
							telefone);
				}

				for (CadastroEventos e : eventos) {
					if (e.getNome().equals(nomeEvento)) {
						e.adicionarParticipante(participante);
					}
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void carregarTudo() {
		carregarEventos();
		carregarParticipante();
	}

}
