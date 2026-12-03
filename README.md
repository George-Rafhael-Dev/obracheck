# 🏗️ ObraCheck

**Plataforma de acompanhamento e fiscalização de obras públicas em Recife - PE.**

## 📌 Sobre o Projeto

O ObraCheck é um sistema desenvolvido com o objetivo de facilitar o acesso da população às informações relacionadas às obras públicas da cidade do Recife.

A plataforma busca proporcionar mais transparência, permitindo que os cidadãos acompanhem o andamento das obras, consultem informações importantes e tenham maior participação na fiscalização dos investimentos públicos.

## 🎯 Objetivos

- Facilitar o acesso às informações sobre obras públicas.
- Permitir o acompanhamento do andamento das obras.
- Promover a transparência na gestão pública.
- Incentivar a participação da população na fiscalização.
- Centralizar informações relevantes em uma única plataforma.

## ⚙️ Funcionalidades

- Consulta de obras públicas cadastradas.
- Visualização dos detalhes de cada obra.
- Acompanhamento do status e percentual de conclusão.
- Consulta de endereço, datas e órgãos responsáveis.
- Recursos de fiscalização e acompanhamento pela população.

## 💻 Tecnologias Utilizadas

### Backend
- Java
- Spring Boot
- Maven

### Frontend
- HTML
- CSS
- JavaScript

### Ferramentas
- Git
- GitHub
- Visual Studio Code

## 📂 Estrutura do Projeto

```text
ObraCheck/
├── src/
│   └── main/
│       └── java/
│           └── com/obracheck/
│               ├── controller/
│               ├── dto/
│               ├── model/
│               ├── repository/
│               └── service/
├── pom.xml
└── README.md
```

## 🚀 Como Executar o Projeto

### Pré-requisitos

- Java JDK instalado.
- Maven.
- Visual Studio Code ou outra IDE compatível.

### Executando o Backend

1. Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

2. Entre na pasta do projeto:

```bash
cd ObraCheck/obracheck
```

3. Execute a aplicação:

```bash
./mvnw spring-boot:run
```

No Windows, utilize:

```bash
mvnw.cmd spring-boot:run
```

4. A aplicação poderá ser acessada em:

```text
http://localhost:8080
```

O frontend (`index.html` e `style.css`) é servido pelo próprio Spring Boot. Por padrão, a aplicação usa um banco H2 local persistente em `obracheck/data` e preenche um banco vazio com quatro obras fictícias para demonstração. Para usar PostgreSQL, coloque o `.env` na raiz do repositório ou na pasta `obracheck` e ative o perfil `postgres` antes de iniciar:

```powershell
$env:SPRING_PROFILES_ACTIVE="postgres"
.\mvnw.cmd spring-boot:run
```

O perfil PostgreSQL aceita `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD`, ou os grupos `DB_HOST`/`DB_PORT`/`DB_NAME`/`DB_USER`/`DB_PASSWORD` e `POSTGRES_HOST`/`POSTGRES_PORT`/`POSTGRES_DB`/`POSTGRES_USER`/`POSTGRES_PASSWORD`.

## 👥 Equipe de Desenvolvimento

Projeto acadêmico desenvolvido para promover transparência e facilitar o acompanhamento de obras públicas no Recife.

## 📄 Licença

Projeto desenvolvido para fins acadêmicos.

## API de IA

O backend oferece um assistente que responde perguntas sobre as obras cadastradas, usando a API Gemini.

Para habilitar respostas, copie `.env.example` para `.env` na raiz do repositório e preencha `GEMINI_API_KEY` com uma chave válida do Google AI Studio. O Spring carrega essa configuração no backend; a chave nunca é enviada ao navegador. O modelo padrão é `gemini-3.5-flash-lite` e pode ser alterado em `GEMINI_MODEL`.

Configure a chave no ambiente antes de iniciar o Spring Boot (PowerShell):

```powershell
$env:SPRING_DATASOURCE_PASSWORD="senha-do-postgres"
$env:GEMINI_API_KEY="sua-chave"
$env:GEMINI_MODEL="gemini-3.5-flash-lite" # opcional
$env:SPRING_PROFILES_ACTIVE="postgres"
mvn spring-boot:run
```

Envie uma pergunta para `POST /api/ia/perguntar`:

```json
{
  "pergunta": "Quais obras estão em andamento no bairro de Boa Viagem?"
}
```

Resposta:

```json
{
  "resposta": "..."
}
```

Sem `GEMINI_API_KEY`, o endpoint retorna HTTP 503. Perguntas vazias ou com mais de 2000 caracteres retornam HTTP 400. Crie sua chave no Google AI Studio e mantenha-a no ambiente do servidor; não a envie pelo frontend.
