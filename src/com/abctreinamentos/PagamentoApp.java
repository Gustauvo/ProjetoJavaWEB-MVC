package com.abctreinamentos;

import java.util.List;
import java.util.Scanner;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

public class PagamentoApp {

	public static void main(String[] args) {
		try {
			Scanner entrada = new Scanner(System.in);
			int opcao = 0;
			long cpf, cdcurso;
			String datainscricao;
			EntityManagerFactory emf = Persistence.createEntityManagerFactory("JPAApp");
			EntityManager em = emf.createEntityManager();
			EntityTransaction tx = em.getTransaction();

			while (opcao != 6) {
				System.out.println("\nSistema de Gerenciamento de Pagamentos");
				System.out.println("====================================");
				System.out.println("[1] Consultar Todos os Pagamentos");
				System.out.println("[2] Consultar Pagamentos por CPF");
				System.out.println("[3] Cadastrar um Novo Pagamento");
				System.out.println("[4] Alterar um Pagamento (via ID)");
				System.out.println("[5] Excluir um Pagamento (via ID)");
				System.out.println("[6] Sair");
				System.out.println("====================================");
				opcao = entrada.nextInt();

				switch (opcao) {
				case 1:
					TypedQuery<Pagamento> queryAll = em.createQuery("Select p from Pagamento p", Pagamento.class);
					List<Pagamento> pagamentos = queryAll.getResultList();
					pagamentos.forEach(System.out::println);
					break;

				case 2:
					System.out.println("Informar o CPF >>>");
					cpf = entrada.nextLong();
					TypedQuery<Pagamento> queryCpf = em.createQuery("Select p from Pagamento p where p.cpf = :cpf", Pagamento.class);
					queryCpf.setParameter("cpf", cpf);
					List<Pagamento> lista = queryCpf.getResultList();
					if (lista.isEmpty()) System.out.println("Nenhum pagamento encontrado.");
					else lista.forEach(System.out::println);
					break;

				case 3:
					System.out.println("CPF >>>");
					cpf = entrada.nextLong();
					System.out.println("CDCURSO >>>");
					cdcurso = entrada.nextLong();
					entrada.nextLine(); 
					System.out.println("DATA (dd/mm/aaaa) >>>");
					datainscricao = entrada.nextLine();
					
					Pagamento novoPgto = new Pagamento(cpf, cdcurso, datainscricao);
					tx.begin();
					em.persist(novoPgto);
					tx.commit();
					System.out.println("Pagamento Cadastrado! ID Gerado: " + novoPgto.getId());
					break;

				case 4:
					System.out.println("Informe o ID do pagamento que deseja alterar >>>");
					long idAlt = entrada.nextLong();
					Pagamento pgtoAlt = em.find(Pagamento.class, idAlt);
					if (pgtoAlt != null) {
						entrada.nextLine();
						System.out.println("Nova Data >>>");
						pgtoAlt.setDatainscricao(entrada.nextLine());
						tx.begin();
						em.merge(pgtoAlt);
						tx.commit();
						System.out.println("Alterado!");
					} else System.out.println("ID não encontrado.");
					break;

				case 5:
					System.out.println("Informe o ID do pagamento que deseja excluir >>>");
					long idExc = entrada.nextLong();
					Pagamento pgtoExc = em.find(Pagamento.class, idExc);
					if (pgtoExc != null) {
						tx.begin();
						em.remove(pgtoExc);
						tx.commit();
						System.out.println("Excluído!");
					} else System.out.println("ID não encontrado.");
					break;

				case 6:
					em.close();
					break;
				}
			}
			entrada.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}