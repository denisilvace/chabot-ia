package br.com.iasenacaldeota;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.FileInputStream;
import java.util.Properties;

public class email {

    public void enviar(String emailDestino, String assunto, String texto) {
        
        Properties props = new Properties();

        try {
         
            FileInputStream file = new FileInputStream("config.properties");
            props.load(file);
            file.close(); 

            final String usuario = props.getProperty("mail.user");
            final String senha = props.getProperty("mail.pass");

            
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

           
            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(usuario, senha);
                }
            });

           
            Message mensagem = new MimeMessage(session);
            mensagem.setFrom(new InternetAddress(usuario));
            mensagem.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailDestino));
            mensagem.setSubject(assunto);
            mensagem.setText(texto);

            Transport.send(mensagem);
            System.out.println("Email enviado com sucesso!");

        } catch (Exception e) {
           
            System.err.println("Erro ao enviar e-mail: " + e.getMessage());
            e.printStackTrace();
        }
    }
}