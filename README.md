# 🎬 Cinema: Cadastro e Análise de Filmes

Sistema web desenvolvido com **Spring MVC** que permite cadastrar filmes e registrar análises com nota para cada um deles. Projeto criado como protótipo para a seção de avaliações de uma casa cultural com sala de cinema.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?logo=thymeleaf&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![Status](https://img.shields.io/badge/status-protótipo-blue)

---

## 📋 Sobre o projeto

A casa cultural quer um espaço onde o público possa **registrar os filmes assistidos** e **avaliá-los**. Para validar a ideia rapidamente com o cliente, esta versão usa **armazenamento em memória** (sem banco de dados): os dados ficam disponíveis enquanto a aplicação estiver rodando e são apagados quando ela é encerrada.

## ✨ Funcionalidades

- 🎞️ Cadastrar filmes (título, sinopse, gênero e ano de lançamento)
- 📃 Listar todos os filmes cadastrados
- 🔎 Ver a página de detalhes de cada filme
- ⭐ Adicionar análises com texto e nota (0 a 10)
- 💬 Visualizar todas as análises de um filme

## 🧱 Entidades

| Entidade | Atributos |
|----------|-----------|
| **Filme** | `id`, `titulo`, `sinopse`, `genero`, `anoLancamento` |
| **Análise** | `id`, `filme`, `analise`, `nota` |

Um filme pode ter várias análises.

## 🛠️ Tecnologias

- **Java 21**
- **Spring Boot** (Spring Web)
- **Thymeleaf** (páginas HTML dinâmicas)
- **Maven**
- **NetBeans** (IDE)

## 🗂️ Arquitetura (MVC)

```
src/main/java/com/senac/cinema
├── CinemaApplication.java     # Classe que inicia a aplicação
├── controller
│   └── FilmeController.java   # Recebe as requisições e escolhe a página
├── model
│   ├── Filme.java             # Entidade Filme
│   └── Analise.java           # Entidade Análise
└── service
    └── FilmeService.java      # Regras e armazenamento em memória

src/main/resources/templates
├── lista.html                 # Lista de filmes
├── cadastro.html              # Formulário de novo filme
└── detalhes.html              # Detalhes do filme + análises
```

## 🚀 Como executar

### Pré-requisitos

- [JDK 21](https://adoptium.net/) ou superior instalado
- (Opcional) NetBeans, IntelliJ ou outra IDE

### Pelo terminal

```bash
# 1. Clone o repositório
git clone https://github.com/EnzoDevJr-hub/cinema.git

# 2. Entre na pasta do projeto (onde está o pom.xml)
cd cinema/cinema

# 3. Execute
# Windows:
mvnw.cmd spring-boot:run
# Linux / macOS:
./mvnw spring-boot:run
```

### Pelo NetBeans

1. **File > Open Project** e selecione a pasta do projeto
2. Clique com o botão direito no projeto > **Run**

Depois, acesse no navegador:

👉 **http://localhost:8080**

## 🧪 Roteiro de testes

1. Abrir a página inicial e ver a lista vazia
2. Cadastrar um filme e conferir se ele aparece na lista
3. Abrir "Ver detalhes" e conferir as informações
4. Adicionar uma análise com nota e ver ela listada
5. Adicionar mais análises e conferir se todas aparecem

<!--
## 📸 Capturas de tela
Adicione aqui prints do sistema, por exemplo:
![Lista de filmes](docs/lista.png)
-->

## 🔮 Próximos passos

- [ ] Persistência em banco de dados
- [ ] Validação de campos no servidor
- [ ] Editar e excluir filmes e análises
- [ ] Média de notas por filme
- [ ] Integração com o site da casa cultural

## 👨‍💻 Autor

Feito por **Enzo** ([@EnzoDevJr-hub](https://github.com/EnzoDevJr-hub)) como atividade do curso no **Senac**.
