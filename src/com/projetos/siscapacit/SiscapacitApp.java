package com.projetos.siscapacit;

import java.util.LinkedList;
import java.util.List;

import javax.swing.JOptionPane;

public class SiscapacitApp {
	
	List<ServidorPublico> Servidores = new LinkedList<>();
	List<Curso> Cursos = new LinkedList<>();

	
	
	public void adicionarServidorPublico( ) {
		
		int matricula = Integer.parseInt(JOptionPane.showInputDialog("Digite a matricula"));
        String nome = JOptionPane.showInputDialog("Digite o nome");
        String cargo = JOptionPane.showInputDialog("Digite o cargo ");
        String orgao = JOptionPane.showInputDialog("Digite o orgao");
        String lotacao = JOptionPane.showInputDialog("Digite a lotacao");
        String email = JOptionPane.showInputDialog("Digite o email");
        Double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite o salario"));
        
        
       ServidorPublico servidor = new ServidorPublico (matricula, nome, cargo, orgao, lotacao, email, salario);
      Servidores.add(servidor);
	}
	
	
	public void lidtarSeervidoresPublicos() {
		
		for(ServidorPublico servidor : Servidores)
			System.out.println(servidor);
	}
	
public void lidtarSeervidoresPublicos(int matricula) {
	
	boolean encontrou = false;
		
		for(ServidorPublico servidor : Servidores) {
			
			
			if(servidor.getMatricula() == matricula) {
				
				System.out.println(servidor);
				encontrou = true;
				break;
				
			}
		
			
		
		}
		
		if(! encontrou);
		System.out.println("o servidor publico com a martricula informada não existe");
	}

public void  alterarServidorPublico(ServidorPublico ServidorAlterado) {
	  
	  
	  boolean encontrou = false;
		
		for(ServidorPublico servidor : Servidores) {
			
			
			if(servidor.getMatricula() == ServidorAlterado.getMatricula()) {
				
				Servidores.remove(servidor);
				Servidores.add(ServidorAlterado);
				encontrou = true;
				break;
				
			}
		
			
		
		}
		
		if(! encontrou)
		System.out.println("o servidor publico com a martricula informada não existe");
		
		else
			System.out.println("alteração do serevidor com matriula:" + ServidorAlterado + " realizada com sucesso");
		  
		  
}
		
		
   


  public void  excluirServidorPublico(int matricula) {
	  
	  
	  boolean encontrou = false;
		
		for(ServidorPublico servidor : Servidores) {
			
			
			if(servidor.getMatricula() == matricula) {
				
				servidor.remove(servidor);
				encontrou = true;
				break;
				
			}
		
			
		
		}
		
		if(! encontrou)
		System.out.println("o servidor publico com a martricula informada não existe");
		
		else
			System.out.println("exclusão do serevidor com matriula:" +matricula+ " realizada com sucesso");
		  
		  
	}
	  
  public void calcularFolhaServidoresPublicos() {
	  
	  
	  double folhaSalarial = 0;
	  
	  for(ServidorPublico servidor : Servidores) {
		  folhaSalarial = folhaSalarial + servidor.getSalario();
		  
		  System.out.println("A folha salarial é :" + folhaSalarial);
		  
	  }
	  
  }
 
	  
	

	public static void main(String[] args) {
		
		SiscapacitApp sistema = new SiscapacitApp();
		sistema.adicionarServidorPublico();
		sistema.adicionarServidorPublico();
		ServidorPublico servidorAlterado = new ServidorPublico(4, "jhonnata", "RBF", "auditor", "paraíba", "jhonnata@gmail.com" , 3000);
		sistema.alterarServidorPublico(servidorAlterado);
		sistema.lidtarSeervidoresPublicos();
		sistema.lidtarSeervidoresPublicos(1);
		sistema.lidtarSeervidoresPublicos(4);
		sistema.calcularFolhaServidoresPublicos();
		

	}

}
