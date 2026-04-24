# ProjetoWEB

Exemplos de um projeto web MVC em Java usados nas aulas do curso "Projeto Web MVC com Java + Orçamentação APF".

Visão geral
-----------
- Projeto com exemplos de controladores, páginas JSP e integração com um simples modelo de dados.
- Ideal para estudar fluxo MVC (Controller -> Model -> View) usando servlets/JSP.

Estrutura do projeto
--------------------
- `src/` - código-fonte Java (pacotes `controlador`, `com.abctreinamentos`, etc.).
- `WebContent/` - JSPs, páginas de login, pastas `clientes/`, `cursos/`, `erro/` e `WEB-INF/`.
- `pom.xml` - arquivo Maven (quando presente) com dependências.
- `target/` - saída do build (não versionar).

Requisitos
----------
- Java JDK 11+ (ou versão compatível usada nas aulas).
- Maven (opcional) ou Eclipse com suporte a projetos dinâmicos web.
- Tomcat 9+ recomendado para compatibilidade com as APIs usadas.

Como rodar localmente
---------------------
Opção A — via Eclipse:
1. `File > Import > Existing Maven Projects` (se houver `pom.xml`) ou `Existing Projects into Workspace`.
2. Configure o server runtime (Tomcat) nas propriedades do projeto.
3. Rode o projeto pelo Eclipse: `Run As > Run on Server`.

Opção B — com Maven (linha de comando):

```
mvn clean package
```

Copie o WAR em `target/` para a pasta `webapps/` do Tomcat e inicie o servidor.

Notas sobre desenvolvimento e versionamento
-----------------------------------------
- Não subir `target/`, `build/`, arquivos de configuração específicos do IDE (`.project`, `.classpath`, `.settings/`).
- Inclua um `README.md` (este arquivo) e um `LICENSE` se for tornar público.
- Use branches para features/experimentações: `main` como branch principal, `feature/<nome>` para trabalho em progresso.

Sugestão de `.gitignore`
------------------------
Veja o `.gitignore` sugerido no README do outro projeto; o mesmo conjunto de regras se aplica aqui.

CI / Build
----------
Se desejar configurar integração contínua com GitHub Actions, um workflow básico que roda `mvn -B package` já ajuda a garantir que o projeto compile a cada push.

Contato / Créditos
------------------
Material baseado nas aulas do curso. Ajuste e reutilize conforme necessário para estudos e portfólio.

-----
Se quiser, posso também criar o `.gitignore` e um arquivo de workflow (`.github/workflows/maven.yml`) para este projeto.
