# 💻 DevGuide — Boas Práticas, POO, MER e APIs

Aplicação Web Full Stack desenvolvida em **Java 17** com **Spring Boot**, **Thymeleaf** e **MySQL**, criada com o objetivo de explicar e demonstrar na prática os fundamentos essenciais do desenvolvimento de software moderno.

---

## 🎯 Sobre o Projeto

O sistema é dividido em **3 telas interativas** com navegação fluida, suporte a **Modo Escuro (redução de luz azul)** e persistência real em banco de dados relacional:

1. **Boas Práticas & POO:** Explica a importância do *Clean Code* (com gerador interativo de dicas) e apresenta os **4 Pilares da Programação Orientada a Objetos** (Abstração, Encapsulamento, Herança e Polimorfismo) em um carrossel dinâmico.
2. **MER & Pilares da API:** Aborda a estruturação de dados (Entidades, Atributos e Relacionamentos) e os princípios fundamentais de uma **API REST** (*Stateless*, Cliente-Servidor, Interface Uniforme e Segurança).
3. **Prática com MySQL & Homenagem:** Demonstra a integração real entre Backend e Banco de Dados (listando e cadastrando anotações diretamente no MySQL) e traz uma homenagem especial aos professores.

---

## 🛠️ Tecnologias Utilizadas

* **Backend:** Java 17, Spring Boot, Spring Web, Spring Data JPA
* **Frontend:** HTML5 Semântico (`header`, `nav`, `aside`, `section`, `article`, `footer`), CSS3 (Variáveis de Tema e Animações), JavaScript (ES6+)
* **Template Engine:** Thymeleaf
* **Banco de Dados:** MySQL/MariaDB (via XAMPP / phpMyAdmin)
* **Gerenciador de Dependências:** Gradle

---

## 🚀 Como Executar o Projeto Localmente

### Pré-requisitos
* Java JDK 17 (ou superior)
* XAMPP (com o módulo **MySQL** ativo)

### Passo a Passo
1. **Crie o banco de dados:**
   * Inicie o **MySQL/Apache** no painel do XAMPP.
   * Acesse o `phpMyAdmin` (`http://localhost/phpmyadmin`) e crie um banco vazio chamado:
     ```sql
     CREATE DATABASE boas_praticas;
     ```
     (ou deixar o Spring criar) com usuário root e senha 1234 na porta 3306 (ou alterar o application.properties conforme o ambiente local)
2. **Clone o repositório:**
   ```bash
   git clone https://github.com/cajouti/BoasPraticas.git
   ```
3. **Execute a aplicação:**
   * Abra o projeto no **IntelliJ IDEA** e execute a classe `BoasPraticasApplication.java` (ou rode no terminal do Intellij Idea `./gradlew bootRun`).
   * As tabelas e os registros iniciais serão criados automaticamente pelo Hibernate/JPA.
4. **Acesse no navegador:**
   ```text
   http://localhost:8080
   ```

---

## 🎓 Agradecimentos

Projeto dedicado aos **professores e mestres** que compartilham conhecimento e orientam cada passo da jornada na programação, dentro e fora da sala de aula.
