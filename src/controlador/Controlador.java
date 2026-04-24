package controlador;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.abctreinamentos.Cliente;
import com.abctreinamentos.Curso;
import com.abctreinamentos.Pagamento;

@WebServlet("/Controlador")
public class Controlador extends HttpServlet {
	private static final long serialVersionUID = 1L;
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("JPAApp");
	EntityManager em = emf.createEntityManager();

	public Controlador() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		this.doPost(req, resp);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		int idformulario; 
		int tipoformulario; 
		String cpfmascara;
		long cpf, cdcurso, valor;
		String nome, email;
		String nomecurso, url;
		String datainscricao;

		idformulario = Integer.parseInt(request.getParameter("idformulario"));
		tipoformulario = Integer.parseInt(request.getParameter("tipoformulario"));
		EntityTransaction tx = em.getTransaction();
		HttpSession session = request.getSession();

		if (idformulario == 1) // Clientes
		{
			switch (tipoformulario) {
				case 11: // Consultar Todos
					TypedQuery<Cliente> query = em.createQuery("Select c from Cliente c", Cliente.class);
					List<Cliente> clientes = query.getResultList();
					session.setAttribute("mensagem", "Total de Cliente(s): " + clientes.size());
					session.setAttribute("clientes", clientes);
					response.sendRedirect("clientes/consultaTodos.jsp");
					break;

				case 12: // Consultar
					cpfmascara = request.getParameter("cpf").replaceAll("[.-]", "");
					cpf = Long.parseLong(cpfmascara);
					Cliente cliente = em.find(Cliente.class, cpf);
					session.setAttribute("mensagem", cliente != null ? "Cliente " + cpf + " Encontrado!" : "Cliente " + cpf + " Não Encontrado!");
					session.setAttribute("cliente", cliente);
					response.sendRedirect("clientes/resultado.jsp");
					break;

				case 13: // Cadastrar
					cpfmascara = request.getParameter("cpf").replaceAll("[.-]", "");
					cpf = Long.parseLong(cpfmascara);
					nome = request.getParameter("nome");
					email = request.getParameter("email");
					Cliente novoCli = new Cliente(cpf, nome, email);
					tx.begin();
					em.persist(novoCli);
					tx.commit();
					session.setAttribute("mensagem", "Cliente " + cpf + " Cadastrado!");
					session.setAttribute("cliente", novoCli);
					response.sendRedirect("clientes/resultado.jsp");
					break;

				case 14: // Alterar
					cpfmascara = request.getParameter("cpf").replaceAll("[.-]", "");
					cpf = Long.parseLong(cpfmascara);
					Cliente cliAlt = em.find(Cliente.class, cpf);
					if (cliAlt != null) {
						cliAlt.setNome(request.getParameter("nome"));
						cliAlt.setEmail(request.getParameter("email"));
						tx.begin();
						em.merge(cliAlt);
						tx.commit();
						session.setAttribute("mensagem", "Cliente " + cpf + " Alterado!");
						session.setAttribute("cliente", cliAlt);
					} else {
						session.setAttribute("mensagem", "Cliente não encontrado.");
					}
					response.sendRedirect("clientes/resultado.jsp");
					break;

				case 15: // Excluir
					cpfmascara = request.getParameter("cpf").replaceAll("[.-]", "");
					cpf = Long.parseLong(cpfmascara);
					Cliente cliExc = em.find(Cliente.class, cpf);
					if (cliExc != null) {
						tx.begin();
						em.remove(cliExc);
						tx.commit();
						session.setAttribute("mensagem", "Cliente " + cpf + " Excluído!");
					}
					response.sendRedirect("clientes/resultado.jsp");
					break;
			}
		} 
		else if (idformulario == 2) // Cursos
		{
			switch (tipoformulario) {
				case 21: // Consultar Todos
					TypedQuery<Curso> queryC = em.createQuery("Select c from Curso c", Curso.class);
					List<Curso> cursos = queryC.getResultList();
					session.setAttribute("mensagem", "Total de Curso(s): " + cursos.size());
					session.setAttribute("cursos", cursos);
					response.sendRedirect("cursos/consultaTodos.jsp");
					break;

				case 22: // Consultar
					cdcurso = Long.parseLong(request.getParameter("cdcurso"));
					Curso curso = em.find(Curso.class, cdcurso);
					session.setAttribute("mensagem", curso != null ? "Curso " + cdcurso + " Encontrado!" : "Curso não encontrado.");
					session.setAttribute("curso", curso);
					response.sendRedirect("cursos/resultado.jsp");
					break;

				case 23: // Cadastrar
					cdcurso = Long.parseLong(request.getParameter("cdcurso"));
					nomecurso = request.getParameter("nome");
					valor = Long.parseLong(request.getParameter("valor"));
					url = request.getParameter("site");
					Curso novoCurso = new Curso(cdcurso, nomecurso, valor, url);
					tx.begin();
					em.persist(novoCurso);
					tx.commit();
					session.setAttribute("mensagem", "Curso " + cdcurso + " Cadastrado!");
					session.setAttribute("curso", novoCurso);
					response.sendRedirect("cursos/resultado.jsp");
					break;

				case 24: // Alterar
					cdcurso = Long.parseLong(request.getParameter("cdcurso"));
					Curso cAlt = em.find(Curso.class, cdcurso);
					if (cAlt != null) {
						cAlt.setNome(request.getParameter("nome"));
						cAlt.setValor(Long.parseLong(request.getParameter("valor")));
						cAlt.setUrl(request.getParameter("site"));
						tx.begin();
						em.merge(cAlt);
						tx.commit();
						session.setAttribute("mensagem", "Curso " + cdcurso + " Alterado!");
						session.setAttribute("curso", cAlt);
					}
					response.sendRedirect("cursos/resultado.jsp");
					break;

				case 25: // Excluir
					cdcurso = Long.parseLong(request.getParameter("cdcurso"));
					Curso cExc = em.find(Curso.class, cdcurso);
					if (cExc != null) {
						tx.begin();
						em.remove(cExc);
						tx.commit();
						session.setAttribute("mensagem", "Curso " + cdcurso + " Excluído!");
					}
					response.sendRedirect("cursos/resultado.jsp");
					break;
			}
		} 
		else if (idformulario == 3) // Pagamentos (REFATORADO)
		{
			switch (tipoformulario) {
				case 31: // Consultar Todos
					TypedQuery<Pagamento> queryP = em.createQuery("Select p from Pagamento p", Pagamento.class);
					List<Pagamento> pagamentos = queryP.getResultList();
					session.setAttribute("mensagem", "Total de Pagamento(s): " + pagamentos.size());
					session.setAttribute("pagamentos", pagamentos);
					response.sendRedirect("pagamentos/consultaTodos.jsp");
					break;

				case 32: // Consultar por ID
					long idBusca = Long.parseLong(request.getParameter("idpagamento"));
					Pagamento p = em.find(Pagamento.class, idBusca);
					session.setAttribute("mensagem", p != null ? "Pagamento " + idBusca + " Encontrado!" : "Pagamento não encontrado.");
					session.setAttribute("pagamento", p);
					response.sendRedirect("pagamentos/resultado.jsp");
					break;

				case 33: // Cadastrar
					cpfmascara = request.getParameter("cpf").replaceAll("[.-]", "");
					cpf = Long.parseLong(cpfmascara);
					cdcurso = Long.parseLong(request.getParameter("cdcurso"));
					datainscricao = request.getParameter("datainscricao");
					
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
					LocalDate date = LocalDate.parse(datainscricao, formatter);
					DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

					if (em.find(Cliente.class, cpf) != null && em.find(Curso.class, cdcurso) != null) {
						Pagamento novoP = new Pagamento(cpf, cdcurso, fmt.format(date));
						tx.begin();
						em.persist(novoP);
						tx.commit();
						session.setAttribute("mensagem", "Pagamento Registrado com ID: " + novoP.getId());
						session.setAttribute("pagamento", novoP);
					} else {
						session.setAttribute("mensagem", "Erro: Cliente ou Curso não localizado.");
					}
					response.sendRedirect("pagamentos/resultado.jsp");
					break;

				case 34: // Alterar (Data)
					long idAlt = Long.parseLong(request.getParameter("idpagamento"));
					Pagamento pAlt = em.find(Pagamento.class, idAlt);
					if (pAlt != null) {
						LocalDate d = LocalDate.parse(request.getParameter("datainscricao"), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
						pAlt.setDatainscricao(d.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
						tx.begin();
						em.merge(pAlt);
						tx.commit();
						session.setAttribute("mensagem", "Pagamento " + idAlt + " Alterado!");
						session.setAttribute("pagamento", pAlt);
					}
					response.sendRedirect("pagamentos/resultado.jsp");
					break;

				case 35: // Excluir
					long idExc = Long.parseLong(request.getParameter("idpagamento"));
					Pagamento pExc = em.find(Pagamento.class, idExc);
					if (pExc != null) {
						tx.begin();
						em.remove(pExc);
						tx.commit();
						session.setAttribute("mensagem", "Pagamento " + idExc + " Excluído!");
					}
					response.sendRedirect("pagamentos/resultado.jsp");
					break;
			}
		}
	}
}