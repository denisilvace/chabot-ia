package br.com.iasenacaldeota;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.awt.event.ActionEvent;

public class telacad {

	private JFrame frame;
	private JTextField textFieldnome;
	private JTextField textFieldsobrenome;
	private JTextField textFieldemail;
	private JTextField textFieldsenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					telacad window = new telacad();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public telacad() {
		initialize();
	}

	public static boolean ehSenhaValida(String senha) {
		String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(senha);
		if (!matcher.matches()) {
			return false;
		}
		if (temSequencia(senha)) {
			return false;
		}
		return true;
	}

	private static boolean temSequencia(String senha) {
		for (int i = 0; i < senha.length() - 2; i++) {
			char c1 = senha.charAt(i);
			char c2 = senha.charAt(i + 1);
			char c3 = senha.charAt(i + 2);
			if ((c2 == c1 + 1 && c3 == c2 + 1)) {
				return true;
			}
		}
		return false;
	}
	public void visivel() {
		telacad window = new telacad();
		window.frame.setVisible(true);
	}
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 516, 404);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setResizable(false);
		JButton btnNewButton_1 = new JButton("");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				telalogin tel = new telalogin();
				tel.visivel();
				frame.dispose();
			}
		});
		btnNewButton_1.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Botao_voltar.png")));
		btnNewButton_1.setBounds(315, 331, 89, 23);
		frame.getContentPane().add(btnNewButton_1);

		textFieldsenha = new JTextField();
		textFieldsenha.setHorizontalAlignment(SwingConstants.LEFT);
		textFieldsenha.setFont(new Font("Arial", Font.PLAIN, 12));
		textFieldsenha.setColumns(10);
		textFieldsenha.setBorder(BorderFactory.createLineBorder(Color.white));
		textFieldsenha.setBounds(136, 289, 329, 20);
		frame.getContentPane().add(textFieldsenha);

		textFieldemail = new JTextField();
		textFieldemail.setHorizontalAlignment(SwingConstants.LEFT);
		textFieldemail.setFont(new Font("Arial", Font.PLAIN, 12));
		textFieldemail.setColumns(10);
		textFieldemail.setBorder(BorderFactory.createLineBorder(Color.white));
		textFieldemail.setBounds(134, 224, 329, 20);
		frame.getContentPane().add(textFieldemail);

		textFieldsobrenome = new JTextField();
		textFieldsobrenome.setHorizontalAlignment(SwingConstants.LEFT);
		textFieldsobrenome.setFont(new Font("Arial", Font.PLAIN, 12));
		textFieldsobrenome.setColumns(10);
		textFieldsobrenome.setBorder(BorderFactory.createLineBorder(Color.white));
		textFieldsobrenome.setBounds(137, 150, 329, 20);
		frame.getContentPane().add(textFieldsobrenome);

		textFieldnome = new JTextField();
		textFieldnome.setHorizontalAlignment(SwingConstants.LEFT);
		textFieldnome.setFont(new Font("Arial", Font.PLAIN, 12));
		textFieldnome.setColumns(10);
		textFieldnome.setBorder(BorderFactory.createLineBorder(Color.white));
		textFieldnome.setBounds(137, 81, 329, 20);
		frame.getContentPane().add(textFieldnome);

		JLabel lblcampo1 = new JLabel("");
		lblcampo1.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Retangulocampo.png")));
		lblcampo1.setBounds(127, 70, 363, 39);
		frame.getContentPane().add(lblcampo1);

		JLabel lblTitulo = new JLabel("");
		lblTitulo.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Texto Cad.png")));
		lblTitulo.setBounds(148, 11, 228, 59);
		frame.getContentPane().add(lblTitulo);

		JLabel lblNome = new JLabel("Nome");
		lblNome.setForeground(new Color(53, 64, 212));
		lblNome.setFont(new Font("Arial Black", Font.PLAIN, 14));
		lblNome.setBounds(20, 84, 49, 14);
		frame.getContentPane().add(lblNome);

		JLabel lblcampo2 = new JLabel("");
		lblcampo2.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Retangulocampo.png")));
		lblcampo2.setBounds(127, 140, 363, 39);
		frame.getContentPane().add(lblcampo2);

		JLabel lblcampo3 = new JLabel("");
		lblcampo3.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Retangulocampo.png")));
		lblcampo3.setBounds(127, 215, 363, 39);
		frame.getContentPane().add(lblcampo3);

		JLabel lblcampo4 = new JLabel("");
		lblcampo4.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Retangulocampo.png")));
		lblcampo4.setBounds(127, 279, 363, 39);
		frame.getContentPane().add(lblcampo4);

		JLabel lblemail = new JLabel("Email");
		lblemail.setForeground(new Color(53, 64, 212));
		lblemail.setFont(new Font("Arial Black", Font.PLAIN, 14));
		lblemail.setBounds(20, 224, 84, 14);
		frame.getContentPane().add(lblemail);

		JLabel lblsobrenome = new JLabel("Sobrenome");
		lblsobrenome.setForeground(new Color(53, 64, 212));
		lblsobrenome.setFont(new Font("Arial Black", Font.PLAIN, 14));
		lblsobrenome.setBounds(20, 154, 84, 14);
		frame.getContentPane().add(lblsobrenome);

		JLabel lblsenha = new JLabel("Senha");
		lblsenha.setForeground(new Color(53, 64, 212));
		lblsenha.setFont(new Font("Arial Black", Font.PLAIN, 14));
		lblsenha.setBounds(20, 294, 84, 14);
		frame.getContentPane().add(lblsenha);

		JButton btnNewButton = new JButton("");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				BancoDeDados banc = new BancoDeDados();
				banc.conectar();
				if (banc.estaConectado()) {
					String nome = textFieldnome.getText().trim().toLowerCase();
					String sobrenome = textFieldsobrenome.getText().trim().toLowerCase();
					String email = textFieldemail.getText();
					String senha = textFieldsenha.getText();
					if (nome.isEmpty() == false) {
						if (sobrenome.isEmpty() == false) {
							if (email.isEmpty() == false) {
								if (senha.isEmpty() == false) {
									String regexnome = "^[A-Za-zÀ-ÖØ-öø-ÿ\\s]{3,}$";
									String regexemail = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
									if (nome.matches(regexnome)) {
										if (sobrenome.matches(regexnome)) {
											if (email.matches(regexemail)) {
												if (ehSenhaValida(senha)) {
													try {
												        email servicoEmail = new email();
												        
												        java.util.Random r = new java.util.Random();
												        String codigoGerado = String.valueOf(100000 + r.nextInt(900000));
												        
												       
												        servicoEmail.enviar(email, "Código de Confirmação", 
												                "Olá " + nome + ",\n\nSeu código de verificação é: " + codigoGerado);
												        
												        boolean verificado = false;
												        boolean cancelar = false;

												       
												        while (!verificado && !cancelar) {
												            String codigoDigitado = JOptionPane.showInputDialog(null, 
												                    "Um código foi enviado para: " + email + "\nDigite o código para confirmar:",
												                    "Verificação de E-mail", JOptionPane.QUESTION_MESSAGE);

												            
												            if (codigoDigitado == null) {
												                cancelar = true;
												                JOptionPane.showMessageDialog(null, "Cadastro cancelado pelo usuário.");
												            } 
												            
												            else if (codigoDigitado.equals(codigoGerado)) {
												                verificado = true;
												                banc.inserircadastro(nome, sobrenome, email, senha);
												                JOptionPane.showMessageDialog(null, "Cadastro realizado com sucesso!");
												            } 
												          
												            else {
												                JOptionPane.showMessageDialog(null, "Código inválido! Tente novamente.", "Erro", JOptionPane.ERROR_MESSAGE);
												               
												            }
												        }
												      

												    } catch (Exception e) {
												        JOptionPane.showMessageDialog(null, "Erro ao processar verificação: " + e.getMessage(), "Erro", 0);
												    }
												} else {
													JOptionPane.showMessageDialog(null,
															"Campo senha está inválido. A senha deve conter letras maiúscuas e minúsculas, deve conter números, mínimo 8 caracteres e não pode ter sequência",
															"Aviso", 2);
												}
											} else {
												JOptionPane.showMessageDialog(null, "Campo email está inválido",
														"Aviso", 2);
											}
										} else {
											JOptionPane.showMessageDialog(null, "Campo sobrenome está inválido",
													"Aviso", 2);
										}
									} else {
										JOptionPane.showMessageDialog(null, "Campo nome está inválido", "Aviso", 2);
									}
								} else {
									JOptionPane.showMessageDialog(null, "Campo senha Não pode ficar vazio", "Aviso", 2);
								}
							} else {
								JOptionPane.showMessageDialog(null, "Campo email Não pode ficar vazio", "Aviso", 2);
							}
						} else {
							JOptionPane.showMessageDialog(null, "Campo sobrenome Não pode ficar vazio", "Aviso", 2);
						}
					} else {
						JOptionPane.showMessageDialog(null, "Campo nome Não pode ficar vazio", "Aviso", 2);
					}

				}
			}
		});
		btnNewButton.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Botão Cadastrar.png")));
		btnNewButton.setBounds(201, 331, 89, 23);
		frame.getContentPane().add(btnNewButton);

		JLabel lblbackcad = new JLabel("");
		lblbackcad.setIcon(new ImageIcon(telacad.class.getResource("/imagens/Fundo_telachat.png")));
		lblbackcad.setBounds(0, 0, 500, 513);
		frame.getContentPane().add(lblbackcad);
	}
}
