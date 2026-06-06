package Main;

import CadastroEventos.CadastroEventos;
import SistemaEventos.SistemaEventos;
import cadastroUsuario.EmpresaPessoa;
import CategoriaEvento.Categorias;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextPane;
import javax.swing.JTextArea;
import java.awt.FlowLayout;
import java.awt.CardLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.UIManager;

public class Menu extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Menu frame = new Menu();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Menu() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 423, 367);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		SistemaEventos sistema = new SistemaEventos();
		sistema.carregarTudo();

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 79, 387, 215);
		contentPane.add(scrollPane);

		JTextArea txtResultado = new JTextArea();
		scrollPane.setViewportView(txtResultado);

		JButton btnIncluirEvento = new JButton("Incluir Evento");
		btnIncluirEvento.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			//	sistema.carregarEventos();
				frmCadastroEvento telaCadastroEvento = new frmCadastroEvento(sistema);
				telaCadastroEvento.setVisible(true);
			}
		});
		btnIncluirEvento.setBounds(10, 11, 119, 23);
		contentPane.add(btnIncluirEvento);

		JButton btnVisualizarEvento = new JButton("Visualizar Eventos");
		btnVisualizarEvento.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				txtResultado.append("");

				for (CadastroEventos evento : sistema.listarEvento()) {
					txtResultado.append(evento.toString());
					txtResultado.append("\n\n");
				}
			}
		});
		btnVisualizarEvento.setBounds(10, 45, 119, 23);
		contentPane.add(btnVisualizarEvento);

		JButton btnIncluirParticipante = new JButton("Incluir Participante");
		btnIncluirParticipante.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sistema.carregarParticipante();
				frmCadaParticipante cadastrarParticipante = new frmCadaParticipante(sistema);
				cadastrarParticipante.setVisible(true);
			}
		});
		btnIncluirParticipante.setBounds(260, 11, 137, 23);
		contentPane.add(btnIncluirParticipante);

		JButton btnEventosPassados = new JButton("Eventos Passados");
		btnEventosPassados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				txtResultado.setText(sistema.mostrarEventosPassados());
			}
		});
		btnEventosPassados.setBounds(132, 45, 125, 23);
		contentPane.add(btnEventosPassados);

		JButton btnVisualizarParticipante = new JButton("Visualizar Participante");
		btnVisualizarParticipante.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

			//	sistema.carregarTudo();

				txtResultado.setText("");

				for (CadastroEventos evento : sistema.listarEvento()) {

					txtResultado.append("EVENTO: " + evento.getNome() + "\n");

					for (EmpresaPessoa p : evento.getParticipantes()) {
						txtResultado.append(p.toString());
						txtResultado.append("\n\n");
					}
				}

				txtResultado.append("-------------------------\n");
			}
		});

		btnVisualizarParticipante.setBounds(260, 45, 137, 23);
		contentPane.add(btnVisualizarParticipante);

		JButton btnEventosOcorrendo = new JButton("Eventos Ocorrendo");
		btnEventosOcorrendo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				txtResultado.setText(sistema.mostrarEventoOcorrendoAgora());
			}
		});
		btnEventosOcorrendo.setBounds(132, 11, 125, 23);
		contentPane.add(btnEventosOcorrendo);
		
		JPanel pnlBotao = new JPanel();
		pnlBotao.setBorder(UIManager.getBorder("CheckBox.border"));
		pnlBotao.setBounds(0, 297, 407, 30);
		contentPane.add(pnlBotao);
		pnlBotao.setLayout(null);
		
		JButton btnLimpatTxt = new JButton("Limpar");
		btnLimpatTxt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtResultado.setText("");
			}
		});
		btnLimpatTxt.setBounds(308, 3, 89, 23);
		pnlBotao.add(btnLimpatTxt);

	}
}
