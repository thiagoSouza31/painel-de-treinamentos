\# Painel de Treinamentos — Prontosoft



Sistema de controle de treinamentos desenvolvido como projeto de estágio na \*\*Prontosoft\*\*.







\## Tecnologias



\*\*Backend\*\*

\- Java 21

\- Spring Boot 4.1

\- Spring Data JPA

\- Oracle Database 23ai Free



\*\*Frontend\*\*

\- Vue.js 3

\- Vite

\- Axios







\## Funcionalidades



\- Cadastro de clientes com validação de CPF/CNPJ

\- Listagem e busca de clientes por razão social

\- Edição e exclusão de clientes

\- Validação de documentos no backend e frontend







\## Como configurar



\### Pré-requisitos

\- Java 21

\- Maven

\- Oracle Database 23ai Free

\- Node.js 18+



\### Backend



1\. Clone o repositório

2\. Acesse a pasta `treinamentos/`

3\. Copie o arquivo de exemplo das configurações: 



&#x09;cp src/main/resources/application.properties.example 

&#x09;src/main/resources/application.properties



4\. Edite o `application.properties` com suas credenciais do Oracle

5\. Rode o projeto: mvn spring-boot:run



A API estará disponível em `http://localhost:8080`



\### Frontend



1\. Acesse a pasta `treinamentos-frontend/`

2\. Instale as dependências: npm install

3\. Rode o projeto: npm run dev



O frontend estará disponível em `http://localhost:5173`







\## Estrutura do Projeto



PainelDeTreinamentos/



├── treinamentos/               ← Backend Spring Boot



│   └── src/main/java/com/prontosoft/treinamentos/



│       ├── controller/         ← Endpoints REST



│       ├── service/            ← Regras de negócio



│       ├── repository/         ← Acesso ao banco



│       ├── entity/             ← Entidades JPA



│       ├── dto/                ← Data Transfer Objects



│       ├── validation/         ← Validação CPF/CNPJ



│       └── exception/          ← Tratamento de erros



└── treinamentos-frontend/      ← Frontend Vue.js



└── src/



├── views/              ← Telas



├── services/           ← Chamadas à API



├── router/             ← Rotas



└── assets/             ← Estilos globais





\## Autor



Thiago Souza — Estágio Prontosoft / UniFil



