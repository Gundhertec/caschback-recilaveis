package br.edu.infinet.emanoelapi;

import java.io.BufferedReader;

import java.io.FileReader;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import br.edu.infinet.emanoelapi.model.domain.Usuario;
@Component
public class UsuarioLoader implements ApplicationRunner{
	public static void main(String[] args) {
		
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		FileReader arquivo = new FileReader("usuario.txt");
		BufferedReader leitura = new BufferedReader(arquivo);
		
		String linha = leitura.readLine();
		String[] campos = null;
		
		while (linha != null) {
			
			campos = linha.split(";");    
			
			Usuario usuario = new Usuario();
			
			usuario.setNome(campos[0]);
			usuario.setInscricao (Integer.valueOf(campos[1]));
			usuario.setCash (Double.valueOf(campos[2]));
			usuario.setAtivo (Boolean.valueOf(campos[3]));
			
			System.out.println(usuario);
			linha = leitura.readLine();
			//comentarios ativos
			
		}
		
		
		
		
		leitura.close();
		

		
	}
}
