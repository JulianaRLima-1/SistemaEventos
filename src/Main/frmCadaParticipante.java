package Main;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import CadastroEventos.CadastroEventos;
import CategoriaEvento.Categorias;
import PessoaFisica.PessoaFisica;
import PessoaJuridica.PessoaJuridica;
import SistemaEventos.SistemaEventos;
import cadastroUsuario.EmpresaPessoa;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.UIManager;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

//Atributos da classe
public class frmCadaParticipante extends JFrame {

	private JComboBox<String> cmbDocumento;
	private JComboBox<String> cmbEvento;
	private SistemaEventos sistema;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNome;
	private JTextField txtDocumento;
	private JTextField txtEmail;
	private JTextField txtNascIE;
	private JTextField txtTelefone;
	private JTextField txtUF;
	private JTextField txtCidade;
	private JTextField txtBairro;
	private JTextField txtNumero;
	private JTextField txtComplemento;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {

					SistemaEventos sistema = new SistemaEventos();
					sistema.carregarTudo();

					frmCadaParticipante frame = new frmCadaParticipante(sistema);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame. Constructor
	 */
	public frmCadaParticipante(SistemaEventos sistema) {

		this.sistema = sistema;

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 451, 341);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTipoDocumento = new JLabel("Documento:");
		lblTipoDocumento.setBounds(10, 4, 97, 14);
		contentPane.add(lblTipoDocumento);
		
		JLabel lblDocumento = new JLabel("CNPJ:");
		lblDocumento.setBounds(10, 91, 46, 14);
		contentPane.add(lblDocumento);
		
		JLabel lblNascIE = new JLabel("IE:");
		lblNascIE.setBounds(165, 91, 86, 14);
		contentPane.add(lblNascIE);

		txtNome = new JTextField();
		txtNome.setBounds(10, 64, 415, 20);
		contentPane.add(txtNome);
		txtNome.setColumns(10);

		txtDocumento = new JTextField();
		txtDocumento.setBounds(10, 106, 125, 20);
		contentPane.add(txtDocumento);
		txtDocumento.setColumns(10);

		cmbDocumento = new JComboBox<>();
		cmbDocumento.setBounds(10, 20, 97, 22);
		contentPane.add(cmbDocumento);
		cmbDocumento.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String tipo = (String) cmbDocumento.getSelectedItem();

				if (tipo.equals("Fisica")) {
					lblDocumento.setText("CPF:");
					lblNascIE.setText("Nascimento:");
				} else {
					if (tipo.equals("Juridica")) {
						lblDocumento.setText("CNPJ:");
						lblNascIE.setText("IE:");
					}
				}
			}
		});

		cmbEvento = new JComboBox<>();
		cmbEvento.setBounds(292, 19, 133, 22);
		contentPane.add(cmbEvento);

		txtEmail = new JTextField();
		txtEmail.setBounds(10, 151, 415, 20);
		contentPane.add(txtEmail);
		txtEmail.setColumns(10);

		txtNascIE = new JTextField();
		txtNascIE.setBounds(165, 106, 86, 20);
		contentPane.add(txtNascIE);
		txtNascIE.setColumns(10);

		txtTelefone = new JTextField();
		txtTelefone.setBounds(282, 106, 143, 20);
		contentPane.add(txtTelefone);
		txtTelefone.setColumns(10);

		txtUF = new JTextField();
		txtUF.setBounds(10, 193, 42, 20);
		contentPane.add(txtUF);
		txtUF.setColumns(10);

		txtCidade = new JTextField();
		txtCidade.setBounds(78, 193, 173, 20);
		contentPane.add(txtCidade);
		txtCidade.setColumns(10);

		txtBairro = new JTextField();
		txtBairro.setBounds(282, 193, 143, 20);
		contentPane.add(txtBairro);
		txtBairro.setColumns(10);

		txtNumero = new JTextField();
		txtNumero.setBounds(10, 237, 86, 20);
		contentPane.add(txtNumero);
		txtNumero.setColumns(10);

		txtComplemento = new JTextField();
		txtComplemento.setBounds(138, 237, 287, 20);
		contentPane.add(txtComplemento);
		txtComplemento.setColumns(10);

		JLabel lblEvento = new JLabel("Evento:");
		lblEvento.setBounds(292, 4, 46, 14);
		contentPane.add(lblEvento);

		JLabel lblNome = new JLabel("Nome:");
		lblNome.setBounds(10, 49, 46, 14);
		contentPane.add(lblNome);

		JLabel lblTelefone = new JLabel("Telefone:");
		lblTelefone.setBounds(282, 90, 97, 14);
		contentPane.add(lblTelefone);

		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setBounds(10, 134, 46, 14);
		contentPane.add(lblEmail);

		JLabel lblUF = new JLabel("UF:");
		lblUF.setBounds(9, 177, 46, 14);
		contentPane.add(lblUF);

		JLabel lblCidade = new JLabel("Cidade:");
		lblCidade.setBounds(77, 177, 46, 14);
		contentPane.add(lblCidade);

		JLabel lblBairro = new JLabel("Bairro:");
		lblBairro.setBounds(281, 176, 46, 14);
		contentPane.add(lblBairro);

		JLabel lblNumero = new JLabel("Numero:");
		lblNumero.setBounds(9, 221, 46, 14);
		contentPane.add(lblNumero);

		JLabel lblComplemento = new JLabel("Complemento:");
		lblComplemento.setBounds(138, 221, 97, 14);
		contentPane.add(lblComplemento);

		JPanel pnlBotoes = new JPanel();
		pnlBotoes.setBorder(UIManager.getBorder("CheckBox.border"));
		pnlBotoes.setBounds(0, 268, 435, 34);
		contentPane.add(pnlBotoes);
		pnlBotoes.setLayout(null);

		JButton btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				salvarParticipante();
			}
		});
		btnSalvar.setBounds(336, 5, 89, 23);
		pnlBotoes.add(btnSalvar);

		// Carregar pessoa
		cmbDocumento.addItem("Juridica");
		cmbDocumento.addItem("Fisica");

		carregarEvento();
	};

	private void carregarEvento() {

		if (cmbEvento.getItemCount() > 0) {
			cmbEvento.removeAllItems();
		}
		;

		for (CadastroEventos evento : sistema.listarEvento()) {
			cmbEvento.addItem(evento.getNome());
		}
	};

	private void salvarParticipante() {

	    String tipo = (String) cmbDocumento.getSelectedItem();

	    String nomeEvento =
	        (String) cmbEvento.getSelectedItem();

	    CadastroEventos eventoEscolhido = null;

	    for (CadastroEventos evento : sistema.listarEvento()) {

	        if (evento.getNome().equals(nomeEvento)) {
	            eventoEscolhido = evento;
	            break;
	        }
	    }

	    EmpresaPessoa pessoa;

	    if (tipo.equals("Fisica")) {

	        String cpf = txtDocumento.getText();
	        String nascimento = txtNascIE.getText();

	        pessoa = new PessoaFisica(
	                txtNome.getText(),
	                cpf,
	                nascimento,
	                txtEmail.getText(),
	                txtUF.getText(),
	                txtCidade.getText(),
	                txtBairro.getText(),
	                txtNumero.getText(),
	                txtComplemento.getText(),
	                txtTelefone.getText());

	    } else {

	        String cnpj = txtDocumento.getText();
	        String ie = txtNascIE.getText();

	        pessoa = new PessoaJuridica(
	                txtNome.getText(),
	                cnpj,
	                ie,
	                txtEmail.getText(),
	                txtUF.getText(),
	                txtCidade.getText(),
	                txtBairro.getText(),
	                txtNumero.getText(),
	                txtComplemento.getText(),
	                txtTelefone.getText());
	    }

	    if (eventoEscolhido != null) {
	        eventoEscolhido.adicionarParticipante(pessoa);
            sistema.salvarParticipante();
	        JOptionPane.showMessageDialog(
	                this,
	                "Participante cadastrado com sucesso!");
	        
             txtNome.setText("");
             txtDocumento.setText("");
             txtNascIE.setText("");
             txtEmail.setText("");
             txtTelefone.setText("");
             txtUF.setText("");
             txtCidade.setText("");
             txtBairro.setText("");
             txtNumero.setText("");
             txtComplemento.setText("");

	    }
	}
}
