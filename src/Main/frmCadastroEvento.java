package Main;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import CadastroEventos.CadastroEventos;
import CategoriaEvento.Categorias;
import SistemaEventos.SistemaEventos; 

import java.time.format.DateTimeFormatter;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.UIManager;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JSeparator;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import javax.swing.JOptionPane;

public class frmCadastroEvento extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNomeEvento;
	private JTextField txtResponsavelEvento;
	private JTextField txtLocalEvento;
	private JTextField txtDataEvento;
	private JTextField txtHoraEvento;
	
	private String nome;
	private String descricao;
	private String responsavel;
	private Categorias categoria;
	private String local;
	private LocalDateTime datahora;
	
	private String data;
	private String hora;
	private JTextField txtDescricao;
	private SistemaEventos sistema;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					
					SistemaEventos sistema = new SistemaEventos();
					sistema.carregarTudo();
					
					frmCadastroEvento frame = new frmCadastroEvento(sistema);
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
	public frmCadastroEvento(SistemaEventos sistema) {
		
		this.sistema = sistema;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 311, 342);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtNomeEvento = new JTextField();
		txtNomeEvento.setBounds(10, 20, 281, 20);
		contentPane.add(txtNomeEvento);
		txtNomeEvento.setColumns(10);
		
		txtResponsavelEvento = new JTextField();
		txtResponsavelEvento.setBounds(10, 62, 281, 20);
		contentPane.add(txtResponsavelEvento);
		txtResponsavelEvento.setColumns(10);
		
		JComboBox cmbCategoriaEvento = new JComboBox();
		cmbCategoriaEvento.setBounds(9, 240, 106, 22);
		contentPane.add(cmbCategoriaEvento);
		
		for (Categorias categoria : Categorias.values()) {
			cmbCategoriaEvento.addItem(categoria);
		}
		
		txtLocalEvento = new JTextField();
		txtLocalEvento.setBounds(10, 101, 281, 20);
		contentPane.add(txtLocalEvento);
		txtLocalEvento.setColumns(10);
		
		txtDataEvento = new JTextField();
		txtDataEvento.setBounds(124, 241, 94, 20);
		contentPane.add(txtDataEvento);
		txtDataEvento.setColumns(10);
		
		txtHoraEvento = new JTextField();
		txtHoraEvento.setBounds(230, 240, 61, 20);
		contentPane.add(txtHoraEvento);
		txtHoraEvento.setColumns(10);
		
		JLabel lblNomeEvento = new JLabel("Nome:");
		lblNomeEvento.setBounds(10, 6, 46, 14);
		contentPane.add(lblNomeEvento);
		
		JLabel lblResponsavelEvento = new JLabel("Responsável:");
		lblResponsavelEvento.setBounds(10, 47, 98, 14);
		contentPane.add(lblResponsavelEvento);
		
		JLabel lblCategoriaEvento = new JLabel("Categoria:");
		lblCategoriaEvento.setBounds(11, 224, 86, 14);
		contentPane.add(lblCategoriaEvento);
		
		JLabel lblLocalEvento = new JLabel("Local:");
		lblLocalEvento.setBounds(10, 86, 46, 14);
		contentPane.add(lblLocalEvento);
		
		JLabel lblDataEvento = new JLabel("Data:");
		lblDataEvento.setBounds(124, 224, 46, 14);
		contentPane.add(lblDataEvento);
		
		JLabel lblHoraEvento = new JLabel("Hora:");
		lblHoraEvento.setBounds(230, 224, 46, 14);
		contentPane.add(lblHoraEvento);
						
		JButton btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Categorias categoriaSelecionada = (Categorias) cmbCategoriaEvento.getSelectedItem();
				
				nome = txtNomeEvento.getText();
				descricao = txtDescricao.getText();
				responsavel = txtResponsavelEvento.getText();
				local = txtLocalEvento.getText();
				data = txtDataEvento.getText();
				hora = txtHoraEvento.getText();
				categoria = categoriaSelecionada;
				
				DateTimeFormatter formatar = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
				
				datahora = LocalDateTime.parse(data + " " + hora, formatar);
				
				CadastroEventos cadastrarEvento = new CadastroEventos(nome, descricao, responsavel, categoria, local, datahora);
				
				sistema.adicionarEvento(cadastrarEvento);
				sistema.salvarEventos();				
				JOptionPane.showMessageDialog(null, "Evento incluído com sucesso!");
				
				txtNomeEvento.setText("");
				txtDescricao.setText("");
				txtResponsavelEvento.setText("");
				txtLocalEvento.setText("");
				txtDataEvento.setText("");
				txtHoraEvento.setText("");
								
			}
		});
		btnSalvar.setBounds(202, 272, 89, 25);
		contentPane.add(btnSalvar);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(0, 266, 309, 7);
		contentPane.add(separator);
		
		JLabel lblDescricao = new JLabel("Descrição:");
		lblDescricao.setBounds(11, 125, 61, 14);
		contentPane.add(lblDescricao);
		
		txtDescricao = new JTextField();
		txtDescricao.setBounds(11, 140, 280, 78);
		contentPane.add(txtDescricao);
		txtDescricao.setColumns(10);

	}
}
