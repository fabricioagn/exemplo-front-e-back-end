Sistema Escolar – Spring Boot

Este projeto é um sistema simples para gerenciamento de alunos, classes e professores utilizando Java e Spring Boot.

Tecnologias

Java

Spring Boot

Spring Data JPA

Thymeleaf

Maven

Funcionalidades

Cadastro, edição e exclusão de alunos

Cadastro, edição e exclusão de classes

Cadastro, edição e exclusão de professores

Associação de alunos a classes

Associação de professor a classe

Estrutura

controller/ — controla as rotas

model/ — entidades do sistema

repository/ — acesso ao banco

templates/ — páginas HTML

static/ — arquivos CSS

Como Executar

Clonar o repositório

git clone https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git


Entrar no projeto

cd SEU-REPOSITORIO


Executar

mvn spring-boot:run

Acesso

Após iniciar o projeto:

http://localhost:8080/escola/index

Banco de Dados

Configurações em:

src/main/resources/application.properties
