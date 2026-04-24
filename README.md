# ProjetoWEB
## Descrição
Aplicação web em Java baseada no padrão MVC (Model-View-Controller), desenvolvida com Servlets e JSP para fins de estudo.

O projeto demonstra o fluxo completo entre Controller, Model e View, incluindo operações básicas de CRUD e integração com banco de dados.

---

## Funcionalidades
- CRUD de clientes (cadastro, consulta, edição e exclusão)
- Autenticação básica (login/logout)
- Navegação via controlador central
- Integração com banco de dados usando Hibernate/JPA

---

## Tecnologias
- Java (Servlet API)
- JSP
- Apache Tomcat
- Maven
- Hibernate / JPA
- Oracle Database

---

## Estrutura do projeto
- `src/` — código-fonte (controllers e regras de negócio)
- `WebContent/` — páginas JSP e recursos estáticos
- `WEB-INF/` — configurações da aplicação web
- `META-INF/` — configurações de persistência
- `pom.xml` — gerenciamento de dependências com Maven

---

## Pré-requisitos
- JDK 11 ou superior
- Apache Tomcat 9 ou superior
- Maven (opcional)
- Banco de dados Oracle
- Driver JDBC do Oracle (ex: ojdbc8)

---

## Configuração do Banco
Atualize as credenciais nos arquivos:

META-INF/hibernate.cfg.xml
META-INF/persistence.xml

Exemplo de URL:
jdbc:oracle:thin:@//HOST:PORT/SERVICE_NAME

---

## Como executar

### Via Eclipse
1. Importe o projeto:
   - File > Import > Existing Maven Projects (se houver pom.xml)
   - ou Existing Projects into Workspace
2. Configure o Tomcat
3. Execute: Run As > Run on Server

### Via terminal
- mvn clean package
- Copie o arquivo `.war` gerado em `target/` para a pasta `webapps/` do Tomcat
- Inicie o servidor

---

## Acesso
http://localhost:8080/ProjetoWEB

Exemplos:
- `/login.jsp`
- `/clientes/`

---

## Melhorias realizadas
- Atualização e correção de código legado
- Ajustes para compatibilidade com versões mais recentes
- Migração para Maven para gerenciamento de dependências
- Remoção da necessidade de configuração manual de bibliotecas no Tomcat

---

## Melhorias futuras
- Implementar testes automatizados
- Criar API REST
- Adicionar Docker para facilitar execução
- Melhorar interface (UI/UX)

---

## Observações
Projeto com fins educacionais baseado em curso, adaptado para utilização de ferramentas e práticas mais atuais.
