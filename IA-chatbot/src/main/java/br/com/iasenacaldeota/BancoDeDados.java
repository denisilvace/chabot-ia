package br.com.iasenacaldeota;
import java.sql.Connection;//gerencia a conexão
import java.sql.DriverManager;// gerencia o driver
import java.sql.PreparedStatement;
import java.sql.ResultSet; //Armazena as consultas no banco com o select;
import java.sql.SQLException;
import java.sql.Statement; //gerencia as consultas
import java.util.Properties;

import javax.swing.JOptionPane;

public class BancoDeDados {
	private Connection connection = null; //cria uma variável como vazia
	private Statement statement = null;//cria uma variável como vazia
	private ResultSet resultset = null;//cria uma variável como vazia
	public void conectar() {
		Properties props = new Properties();
		String servidor = "jdbc:mysql://denis-ia-chatbot-ia.i.aivencloud.com:12827/iadenis";
		String usuario = "avnadmin";
		String senha = props.getProperty("db.password");
		String driver = "com.mysql.cj.jdbc.Driver";
		try {
			Class.forName(driver);
			this.connection = DriverManager.getConnection(servidor,usuario,senha);
			this.statement = this.connection.createStatement();
		}catch(Exception e){
			JOptionPane.showMessageDialog(null,"Erro ao validar usuário: " + e.getMessage(),"erro",-1);
		}
	}
	public boolean estaConectado() {
		if(this.connection!=null) {
			return true;
		}else {
			return false;
		}
	}
	public void inserircadastro(String nome,String sobrenome,String email, String senha) {
        String query = "INSERT INTO caduseria (nome, sobrenome,email,senha) VALUES (?,?,?,?)";
        try (PreparedStatement pstmt = this.connection.prepareStatement(query)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, sobrenome);
            pstmt.setString(3,email);
            pstmt.setString(4, senha);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Erro ao inserir contato: " + e.getMessage());
        }
    }
	public boolean validarUsuario(String email, String senha) {
        String sql = "SELECT * FROM caduseria WHERE email = ? AND senha = ?"; 
        try (PreparedStatement pstmt = this.connection.prepareStatement(sql)) {
            pstmt.setString(1, email);
            pstmt.setString(2, senha);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return true; 
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Erro ao validar usuário: " + e.getMessage(),"erro",-1);
        }
        return false;
    }
	public boolean validaremail(String email) {
        String sql = "SELECT * FROM caduseria WHERE email = ? "; 
        try (PreparedStatement pstmt = this.connection.prepareStatement(sql)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return true; 
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Erro ao validar usuário: " + e.getMessage(),"erro",-1);
        }
        return false;
    }
	
	
	
	public void desconectar() {
		try {
			this.connection.close();
		}catch(Exception e) {
			System.out.println("Erro"+e.getMessage());
		}
	}
	
}
