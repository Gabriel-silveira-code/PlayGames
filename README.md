# Playgames

Projeto Integrador — Linguagem de Programação I
IFSul · Técnico Integrado em Informática

**Integrantes:** Gabriel Rosa e Jhonatan Agostinho

## Tema

Sistema de controle para uma loja de manutenção e limpeza de controles e consoles: cadastra os clientes(donos dos aparelhos), os aparelhos de cada cliente e consultas

## Como rodar

1. O link do site estará no GitHub.

## Configuração da conexão com o banco de dados

Para conectar o projeto ao banco de dados MySQL, configure o arquivo application.properties, localizado em:

src/main/resources/application.properties

Adicione as seguintes configurações:

spring.datasource.url=jdbc:mysql://localhost:3306/PlayGames
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080

Dados da conexão

Banco de dados: PlayGames

Servidor: localhost

Porta do MySQL: 3306

Usuário: informar o usuário configurado no MySQL.

Senha: informar a senha correspondente ao usuário.

## Tabelas com CRUD

O projeto possui as seguintes entidades relacionadas ao banco de dados:

Tabela      |Descrição
usuarios    |Armazena os dados de acesso e identificação dos usuários
clientes    |Armazena os dados dos clientes
funcionarios|Armazena os dados dos funcionários
aparelhos   |Armazena os aparelhos cadastrados
atendimentos|Registra os atendimentos realizados

A implementação das operações de cadastrar, listar, buscar, alterar e excluir deve ser descrita conforme os CRUDs efetivamente disponíveis no sistema.

## Mudanças no banco

Nenhuma em alteração ao modelo entregue em Banco de Dados.

## Camadas

src/main/java/br/com/integrador/playgames/
├── Model/          Entidades que representam as tabelas do banco
├── Repository/     Comunicação com o banco de dados usando JPA
├── dto/            Objetos de transferência de dados
├── controller/     Recebe e controla as requisições HTTP
├── service/        Regras de negócio da aplicação
└── config/         Configurações da aplicação e segurança

src/main/resources/
├── templates/      Páginas HTML processadas pelo Thymeleaf
├── static/
│   ├── css/        Arquivos de estilização
│   └── js/         Scripts JavaScript
└── application.propertie

## Tratamento de erros

O sistema utiliza validações e tratamento de exceções para evitar inconsistências nos cadastros.

E-mail já cadastrado: impede o registro de outro usuário com o mesmo e-mail.

CPF já cadastrado: impede duplicidade no cadastro de clientes.

RG já cadastrado: impede duplicidade no cadastro de clientes.

Campos obrigatórios: são validados durante o cadastro.

Senha: exige no mínimo 8 caracteres e é armazenada utilizando criptografia de hash com BCrypt.

