package controllers;

import java.util.Date;
import java.util.Scanner;
import java.util.UUID;

import entities.Atendimento;
import interfaces.AtendimentoRepository;
import repositories.AtendimentoRepositoryJson;
import repositories.AtendimentoRepositoryXml;

public class AtendimentoController {
	
	private AtendimentoRepository repository;

	public void realizarAtendimento() throws Exception{
	
		var scanner = new Scanner(System.in);
		
		System.out.println("\nSEJA BEM VINDO AO ATENDENTE VIRTUAL!\n");
		System.out.println("Tire suas dúvidas de suporte de TI\n");
		
		var atendimento = new Atendimento();
		
		atendimento.setId(UUID.randomUUID());
		atendimento.setDataHora(new Date());
		
		System.out.println("Informe seu nome..........:");
		atendimento.setNomeUsuario(scanner.nextLine());
		
		System.out.println("Digite sua pergunta.......:");
		atendimento.setPergunta(scanner.nextLine());
		
		System.out.println("Como deseja gravar este atendimento? (1) JSON (2) XML");
		var opcao = Integer.parseInt(scanner.nextLine());
		
		switch (opcao) {
		case 1:
			repository = new AtendimentoRepositoryJson(); break;
		case 2:
			repository = new AtendimentoRepositoryXml(); break;
		default:
			System.out.println("Opção inválida");
			break;
		}
		
		if(repository != null) {
			repository.exportarAtendimento(atendimento);
		}
		
		scanner.close();
		
	}
	
}
