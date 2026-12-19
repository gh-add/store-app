
[JAVA__BADGE]: https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk&logoColor=white
[SPRING__BADGE]:https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white
[POSTGRESQL__BADGE]:https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white
[DOCKER__BADGE]:https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white
[AWS__BADGE]:https://img.shields.io/badge/AWS_S3-569A31?style=for-the-badge&logo=amazons3&logoColor=white
<h1 align="center" style="font-weight: bold;">store-app</h1>

<div align="center">
![java][JAVA__BADGE]
![springboot][SPRING__BADGE]
![postgresql][POSTGRESQL__BADGE]
![docker][DOCKER__BADGE]
![aws s3][AWS__BADGE]
</div>

<div align="center">
[Sobre](#sobre) • [Tecnologias](#tecnologias) • [Como rodar o projeto?](#como-rodar-o-projeto) • [Endpoints](#endpoints) • [Licença](#licença)
</div>

<p align="center">
  <a href="#started">Sobre</a> •
  <a href="#tech">Tecnologias</a> •
  <a href="#run">Como rodar o projeto?</a> •
  <a href="#endpoints">Endpoints</a> •
  <a href="#licence">Licença</a>
</p>

<h2 id="started">Sobre</h2>

<!-- Adicione aqui prints ou diagramas do projeto. Exemplo:
<p align="center">
  <a href="projeto/img/swagger.png" target="_blank">
    <img src="docs/img/swagger.png" alt="Swagger UI" width="600px">
    </a>
</p>
-->

<p align="justify">
  O <b>store-app</b> é uma API REST desenvolvida em Java com Spring Boot para gerenciar lojas virtuais.
  Cada loja possui suas próprias seções e produtos (com imagens armazenadas no Amazon S3), e os clientes
  podem montar um carrinho de compras identificado por sessão, sem precisar de login.
</p>

<h3 id="funcionalidades">Funcionalidades</h3>

<ul>
  <li>Cadastro, consulta, atualização e remoção de lojas</li>
  <li>Organização dos produtos por seções dentro de cada loja</li>
  <li>CRUD de produtos com upload de imagens (<code>multipart/form-data</code>) para o Amazon S3</li>
  <li>Ativação e desativação de produtos, com listagem separada de produtos ativos</li>
  <li>Carrinho de compras identificado pelo header <code>X-Cart-Session</code></li>
  <li>Validação dos dados de entrada com Bean Validation</li>
  <li>Versionamento do banco de dados com migrações Flyway</li>
  <li>Documentação interativa da API com Swagger UI (springdoc-openapi)</li>
  <li>Execução em container com Docker (build multi-stage)</li>
</ul>

<h2 id="tech">Tecnologias</h2>

<b>Backend</b>

<ul>
  <li>Java 25</li>
  <li>Spring Boot 4.2.0 (Web MVC, Data JPA, Validation)</li>
  <li>Lombok</li>
</ul>

<b>Banco de dados</b>

<ul>
  <li>PostgreSQL</li>
  <li>Flyway — controle de migrações</li>
</ul>

<b>Armazenamento de arquivos</b>

<ul>
  <li>AWS SDK for Java v2 (S3) — armazenamento das imagens dos produtos</li>
</ul>

<b>Documentação</b>

<ul>
  <li>springdoc-openapi (Swagger UI)</li>
</ul>

<b>Infraestrutura</b>

<ul>
  <li>Docker</li>
  <li>Maven (Maven Wrapper incluso)</li>
</ul>

<h2 id="run">Como rodar o projeto?</h2>

Para rodar o projeto localmente, você vai precisar dos itens abaixo.

<h3 id="pré-requisitos">Pré-requisitos</h3>

<ul>
  <li><a href="https://adoptium.net/">Java 25 (JDK)</a></li>
  <li><a href="https://git-scm.com/downloads">Git</a></li>
  <li><a href="https://www.postgresql.org/download/">PostgreSQL</a></li>
  <li>Uma conta na <a href="https://aws.amazon.com/">AWS</a> com um bucket S3 criado</li>
  <li><a href="https://docs.docker.com/get-docker/">Docker</a> (opcional, apenas para rodar em container)</li>
</ul>


<h3 id="clonar-repositório">Clonar repositório</h3>

Clone o projeto para sua máquina:

```bash
git clone https://github.com/gh-add/store-app
```

<h3 id="configurando-as-variáveis-de-ambiente">Configurando as variáveis de ambiente</h3>

Entre na pasta do projeto e crie o arquivo `.env` a partir do modelo:

```bash
cd store-app
 
cp .env.example .env
```

Depois, edite o `.env` com os seus dados:

<table align="center">
  <thead>
    <tr>
      <th>Variável</th>
      <th>Descrição</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><code>PORT</code></td>
      <td>Porta em que a aplicação vai rodar (padrão: <code>8080</code>)</td>
    </tr>
    <tr>
      <td><code>ACTIVE_PROFILE</code></td>
      <td>Perfil do Spring a ser usado</td>
    </tr>
    <tr>
      <td><code>DB_URL</code></td>
      <td>URL JDBC do PostgreSQL, ex.: <code>jdbc:postgresql://localhost:5432/store</code></td>
    </tr>
    <tr>
      <td><code>DB_USER</code></td>
      <td>Usuário do banco de dados</td>
    </tr>
    <tr>
      <td><code>DB_PASSWORD</code></td>
      <td>Senha do banco de dados</td>
    </tr>
    <tr>
      <td><code>AWS_REGION</code></td>
      <td>Região do bucket S3 (padrão: <code>us-east-1</code>)</td>
    </tr>
    <tr>
      <td><code>AWS_BUCKET_NAME</code></td>
      <td>Nome do bucket S3 onde as imagens serão salvas</td>
    </tr>
    <tr>
      <td><code>AWS_ACCESS_KEY</code></td>
      <td>Access key da AWS</td>
    </tr>
    <tr>
      <td><code>AWS_SECRET_KEY</code></td>
      <td>Secret key da AWS</td>
    </tr>
  </tbody>
</table>

<h3 id="configurando-o-banco-de-dados">Configurando o banco de dados</h3>

Crie um banco de dados vazio no PostgreSQL (o nome deve bater com o usado em `DB_URL`):

```sql
CREATE DATABASE store;
```

As tabelas são criadas automaticamente pelo Flyway na primeira vez que a aplicação for iniciada.

<h3 id="rodando-o-servidor">Rodando o servidor</h3>

Carregue as variáveis do `.env` e inicie a aplicação com o Maven Wrapper:

```bash
# Carrega as variáveis do .env no terminal (Linux/macOS)
set -a
source .env
set +a
 
# Inicia a aplicação
./mvnw spring-boot:run
# No Windows, use: mvnw.cmd spring-boot:run
```

A API estará disponível em <a href="http://localhost:8080/">http://localhost:8080/</a> (ou na porta definida em `PORT`).

A documentação interativa fica em <a href="http://localhost:8080/swagger-ui/index.html">http://localhost:8080/swagger-ui/index.html</a>.

<h3 id="rodando-com-docker">Rodando com Docker</h3>

Se preferir, você pode rodar a aplicação em um container:

```bash
# Gera a imagem
docker build -t demo:1.0 .
 
# Cria a rede usada pelo container (apenas na primeira vez)
docker network create store-net
 
# Sobe o container usando as variáveis do .env
./run.sh
```

> Se o PostgreSQL também estiver rodando em um container, conecte-o à rede `store-net` e use o nome do container em `DB_URL`.

<h2 id="endpoints">Endpoints</h2>

As rotas do carrinho usam o header `X-Cart-Session` para identificar a sessão do cliente.

<details>
<summary><b>Loja</b> — <code>/store</code></summary>

<br>

| Método   | Rota          | Descrição              |
| -------- | ------------- | ---------------------- |
| `GET`    | `/store`      | Lista todas as lojas   |
| `GET`    | `/store/{id}` | Busca uma loja         |
| `POST`   | `/store`      | Cria uma loja          |
| `PUT`    | `/store/{id}` | Atualiza uma loja      |
| `DELETE` | `/store/{id}` | Remove uma loja        |

</details>

<details>
<summary><b>Seção</b> — <code>/section</code></summary>

<br>

| Método   | Rota                     | Descrição                   |
| -------- | ------------------------ | --------------------------- |
| `GET`    | `/section/all/{storeId}` | Lista as seções de uma loja |
| `GET`    | `/section/{id}`          | Busca uma seção             |
| `POST`   | `/section`               | Cria uma seção              |
| `PUT`    | `/section/{id}`          | Atualiza uma seção          |
| `DELETE` | `/section/{id}`          | Remove uma seção            |

</details>

<details>
<summary><b>Produto</b> — <code>/product</code></summary>

<br>

| Método   | Rota                            | Descrição                                   |
| -------- | ------------------------------- | ------------------------------------------- |
| `GET`    | `/product/all/{storeId}`        | Lista todos os produtos de uma loja         |
| `GET`    | `/product/all/active/{storeId}` | Lista apenas os produtos ativos             |
| `GET`    | `/product/{id}`                 | Busca um produto                            |
| `POST`   | `/product`                      | Cria um produto (`multipart/form-data`)     |
| `PUT`    | `/product/{id}`                 | Atualiza um produto (`multipart/form-data`) |
| `PATCH`  | `/product/status/{id}`          | Ativa ou desativa um produto                |
| `DELETE` | `/product/{id}`                 | Remove um produto                           |

</details>

<details>
<summary><b>Carrinho</b> — <code>/cart</code></summary>

<br>

| Método   | Rota                   | Descrição                        |
| -------- | ---------------------- | -------------------------------- |
| `GET`    | `/cart`                | Consulta o carrinho da sessão    |
| `POST`   | `/cart/item/{storeId}` | Adiciona um item ao carrinho     |
| `PATCH`  | `/cart/item/{id}`      | Atualiza a quantidade de um item |
| `DELETE` | `/cart/item/{id}`      | Remove um item do carrinho       |

</details>

<h2 id="licence">Licença</h2>

<!-- Adicione um arquivo LICENSE ao repositório e ajuste o link abaixo. -->

O software está disponível sobre a seguinte licença:

<ul>
  <li><a href="https://github.com/gh-add/store-app/blob/main/LICENSE">MIT</a></li>
</ul>