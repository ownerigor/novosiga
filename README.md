# NovoSiga

Portal acadêmico com consulta pública de cursos e uma loja da Atlética. Estudantes e familiares podem consultar a descrição e a carga horária dos cursos. Quem tem conta pode acessar o catálogo, adicionar produtos ao carrinho pessoal e voltar ao produto selecionado. O catálogo usa o cadastro de produtos do sistema. O carrinho permite selecionar e remover itens, com uma unidade de cada produto.

**Integrante:** Igor Covizzi Queirantes  
**Disciplina:** Projeto de Encontrabilidade, Tecnologia em Sistemas para Internet  
**Apresentação:** [Slides da avaliação final (PDF)](docs/encontrabilidade.pdf)

## Executar localmente

1. Instale o JDK 17 e o PostgreSQL. Inicie o serviço do banco e crie uma base exclusiva para o projeto. No pgAdmin ou no psql, conectado a uma base administrativa, execute:

   ```sql
   CREATE DATABASE db_novosiga;
   ```

2. Abra um terminal na raiz do projeto. Informe a conexão e use uma conta do PostgreSQL com permissão de criar tabelas nessa base. Exemplo para PowerShell:

   ```powershell
   $env:SPRING_DATASOURCE_URL = 'jdbc:postgresql://localhost:5432/db_novosiga'
   $env:SPRING_DATASOURCE_USERNAME = Read-Host 'Usuário do PostgreSQL'
   $env:SPRING_DATASOURCE_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host 'Senha do PostgreSQL' -AsSecureString)).Password
   .\mvnw.cmd spring-boot:run
   ```

   No Linux ou macOS, exporte as mesmas variáveis e execute `sh mvnw spring-boot:run`. O Maven Wrapper baixa as dependências na primeira execução. O Hibernate cria ou atualiza as tabelas ao iniciar.

3. Abra [o portal local](http://localhost:8080). Use **Conhecer a faculdade** para consultar cursos. Para acessar a loja, escolha **Criar conta** e entre com o login cadastrado.

## Recursos de encontrabilidade

| Recurso | Implementação no NovoSiga | O que demonstrar |
| --- | --- | --- |
| SEO (item 5) | A rota pública `/faculdade` entrega HTML com título próprio, descrição da página, um título principal e os cursos renderizados no servidor. | Compare o título da aba inicial com o da página da faculdade. Abra o código-fonte desta página e localize `<title>`, `name="description"` e o nome do curso. A demonstração local permite verificar o HTML que um buscador pode ler. |
| Links relacionados (item 9) | Na página da faculdade, o bloco de links leva à loja e ao cadastro. No carrinho, o nome de cada produto aponta ao respectivo cartão do catálogo. O Thymeleaf usa o mesmo ID do banco no fragmento do link e no atributo `id` do cartão. O CSS destaca o destino com `:target`. | Com a sessão aberta, siga **Loja da Atlética**, adicione um produto e abra **Ver carrinho**. Clique no nome do item e confira o cartão destacado e o fragmento `#produto-…` no endereço. |

### Preparar a demonstração em uma base vazia

Após o login, use **Cursos** no painel para cadastrar um curso com descrição e carga horária. Em **Produtos**, cadastre dois produtos com descrições diferentes, marca, modelo e valor. A foto é opcional. Abra a página da faculdade e siga o roteiro da tabela. Use o segundo produto para mostrar que o link do carrinho seleciona o cartão correto mesmo com vários resultados.

## Tecnologias e referências no código

- Java 17, Spring Boot 4.0.5 e Spring MVC recebem as requisições. O Thymeleaf renderiza as páginas em HTML e o CSS define os estilos.
- PostgreSQL, Spring Data JPA e Hibernate persistem cursos, produtos e a associação entre usuário e produtos do carrinho. Spring Security identifica a sessão. O projeto também usa Lombok e OpenHTMLToPDF para os relatórios.
- [Página pública e metadados](src/main/resources/templates/faculdade/informacoes.html) · [Controller da faculdade](src/main/java/com/novosiga/novosiga/controller/FaculdadeController.java)
- [Origem do link no carrinho](src/main/resources/templates/atletica/carrinho.html) · [Destino no catálogo](src/main/resources/templates/atletica/listarProdutos.html) · [Estilo do cartão selecionado](src/main/resources/static/css/style.css)

Para executar os testes dos módulos usados na demonstração, use `.\mvnw.cmd "-Dtest=FaculdadeControllerTest,AtleticaControllerTest,CarrinhoServiceTest" test`. A suíte completa inclui testes que acessam banco de dados.
