package SistemaEventos;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import CadastroEventos.CadastroEventos;
import cadastroUsuario.EmpresaPessoa;

public class SistemaEventos {
 private List<CadastroEventos> eventos = new ArrayList<>();
 private final String ARQUIVO = "events.data";
 
 public void adicionarEvento(CadastroEventos evento) {
	 eventos.add(evento);
	 System.out.println("Evento cadastrado com sucesso!");
 }
 
 public List<CadastroEventos> listarEvento(){
	 return eventos;
 }
 
 public void ordenarEventos() {
	 eventos.sort(Comparator.comparing(CadastroEventos::getDataHora));
 }
 
 public void mostrarEventosPassados() {
	 LocalDateTime agora = LocalDateTime.now();
	 
	 for (CadastroEventos e : eventos) {
		 if (e.getDataHora().isBefore(agora)) {
			 System.out.println(e);
		 }
	 }
 }
 
 public void mostrarEventoOcorrendoAgora() {
	 LocalDateTime agora = LocalDateTime.now();
	 
	 for (CadastroEventos e : eventos) {
		 if (e.getDataHora().getHour() == agora.getHour()) {
			 System.out.println("Evento acontecendo agora:");
			 System.out.println(e);
		 }
	 }
 }
 
 public void salvarEventos() {
	 try (BufferedWriter write = new BufferedWriter(new FileWriter(ARQUIVO))){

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
	 try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))){
		 String linha;
		  while ((linha = reader.readLine()) !=null){
			  eventos.add(CadastroEventos.fromFileString(linha));
		  }
	 } catch (IOException e) {
		 e.printStackTrace();
	 }
 }
 
 public void salvarParticipante() {
	 
	 try (BufferedWriter writer = new BufferedWriter(new FileWriter("participante.data"))){
		for (CadastroEventos e : eventos) {
			for (EmpresaPessoa p : e.getParticipante()) {
				writer.write(
						e.getNome() + ";" +
				        p.getNome() + ";" +
                        p.getCpfpj() + ";" +
				        p.getEmail() + ";" +
                        p.getTelefone() + ";" +
				        p.getEstado() + ";" +
                        p.getCidade() + ";" +
				        p.getBairro() + ";" +
                        p.getComplemento() + ";" +
				        p.getNumero()
				        );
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

	            if (dados.length < 10) continue;

	            String nomeEvento = dados[0];
	            String nomeParticipante = dados[1];
	            String cpfpj = dados[2];
	            String email = dados[3];
	            String telefone = dados[4];
	            String estado = dados[5];
	            String cidade = dados[6];
	            String bairro = dados[7];
	            String complemento = dados[8];
	            String numero = dados[9];

	            EmpresaPessoa participante = new EmpresaPessoa(
	                    nomeParticipante, cpfpj, email, estado, cidade,
	                    bairro, numero, complemento, telefone
	            );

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
