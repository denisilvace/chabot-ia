package br.com.iasenacaldeota;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

// IMPORTS DO GOOGLE (Certifique-se de atualizar o Maven)
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.oauth2.Oauth2;
import com.google.api.services.oauth2.model.Userinfo;

public class telalogin {

	private JFrame frame;
	private JTextField txtlogin;
	private JPasswordField txtsenha;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					telalogin window = new telalogin();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public telalogin() {
		initialize();
	}
	public void visivel() {
		telalogin window = new telalogin();
		window.frame.setVisible(true);
	}
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 465, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setResizable(false);
	
		JButton btnNewButton = new JButton("");
		btnNewButton.setIcon(new ImageIcon(telalogin.class.getResource("/imagens/logogoogle (2).png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				new Thread(() -> {
					realizarLoginGoogle();
				}).start();
			}
		});
		
		JLabel lblgoogle = new JLabel("Conecte com sua conta do google");
		lblgoogle.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblgoogle.setForeground(new Color(255, 255, 255));
		lblgoogle.setBounds(102, 236, 195, 14);
		frame.getContentPane().add(lblgoogle);
		btnNewButton.setBounds(305, 228, 34, 29);
		frame.getContentPane().add(btnNewButton);
		
		txtlogin = new JTextField();
		txtlogin.setHorizontalAlignment(SwingConstants.CENTER);
		txtlogin.setFont(new Font("Arial", Font.PLAIN, 12));
		txtlogin.setBounds(128, 104, 195, 20);
		frame.getContentPane().add(txtlogin);
		txtlogin.setColumns(10);
		txtlogin.setBorder(BorderFactory.createLineBorder(Color.white));
		
		txtsenha = new JPasswordField();
		txtsenha.setHorizontalAlignment(SwingConstants.CENTER);
		txtsenha.setForeground(Color.BLACK);
		txtsenha.setBounds(128, 163, 195, 20);
		frame.getContentPane().add(txtsenha);
		txtsenha.setBorder(BorderFactory.createLineBorder(Color.white));
		
		JCheckBox checksenha = new JCheckBox("Mostrar Senha");
		checksenha.setForeground(new Color(255, 255, 255));
		checksenha.setOpaque(false);
		checksenha.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(checksenha.isSelected()) {
					txtsenha.setEchoChar((char)0);
				} else {
					txtsenha.setEchoChar('*');
				}
			}
		});
		checksenha.setBounds(335, 162, 114, 23);
		frame.getContentPane().add(checksenha);
		
		JButton btnLogin = new JButton("");
		btnLogin.setOpaque(false);
		btnLogin.setIcon(new ImageIcon(telalogin.class.getResource("/imagens/Botão login.png")));
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				realizarLoginNormal();
			}
		});
		btnLogin.setBounds(113, 194, 108, 23);
		frame.getContentPane().add(btnLogin);
		
		JButton btnCad = new JButton("");
		btnCad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				telacad tel = new telacad();
				tel.visivel();
				frame.dispose();
			}
		});
		btnCad.setOpaque(false);
		btnCad.setIcon(new ImageIcon(telalogin.class.getResource("/imagens/Botao_cadastro.png")));
		btnCad.setBounds(231, 194, 108, 23);
		frame.getContentPane().add(btnCad);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon(telalogin.class.getResource("/imagens/Background telalogin.png")));
		lblNewLabel_2.setBounds(0, 0, 449, 261);
		frame.getContentPane().add(lblNewLabel_2);
	}

	
	private void realizarLoginNormal() {
		String user = txtlogin.getText();
		String senha = new String(txtsenha.getPassword());
		BancoDeDados banc = new BancoDeDados();
		banc.conectar();
		if(banc.estaConectado()) {
			if(banc.validarUsuario(user, senha)) {
				abrirChat();
			} else {
				JOptionPane.showMessageDialog(null, "Usuário ou senha inválida", "Aviso", 0);
			}
		}
	}

	
	private void realizarLoginGoogle() {
		try {
			JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();
			NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();

			
			InputStream in = new FileInputStream("src/main/resources/credentials.json");
			GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(in));

			List<String> scopes = Arrays.asList("https://www.googleapis.com/auth/userinfo.email", "https://www.googleapis.com/auth/userinfo.profile");

			GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
					HTTP_TRANSPORT, JSON_FACTORY, clientSecrets, scopes)
					.setDataStoreFactory(new FileDataStoreFactory(new File("tokens")))
					.setAccessType("offline")
					.build();

			
			LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(8888).build();
			Credential credential = new AuthorizationCodeInstalledApp(flow, receiver).authorize("user");

			
			Oauth2 oauth2 = new Oauth2.Builder(HTTP_TRANSPORT, JSON_FACTORY, credential).setApplicationName("MeuApp").build();
			Userinfo userinfo = oauth2.userinfo().get().execute();

			String email = userinfo.getEmail();
			BancoDeDados banc = new BancoDeDados();
			banc.conectar();
			if(banc.estaConectado()) {
				if(banc.validaremail(email)) {
					JOptionPane.showMessageDialog(null, "Logado via Google: " + email);
					abrirChat();
				}else {
					JOptionPane.showMessageDialog(null, "Usuário não cadastrado: ");
					telacad tel = new telacad();
					tel.visivel();
					frame.dispose();
				}
			}
			
			

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Erro na autenticação Google.");
		}
	}

	private void abrirChat() {
		telachat tel = new telachat();
		tel.visivel();
		frame.dispose();
	}
}