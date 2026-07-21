# TSFY

TSFY é uma aplicação em Java desenvolvida para gerenciar músicas e playlists de forma simples, com foco em conceitos de orientação a objetos, camadas de controle, domínio e interface de usuário em console.

## Objetivo do projeto

O sistema permite que usuários realizem operações básicas de cadastro e autenticação, além de gerenciar um catálogo de músicas e playlists relacionadas a cada usuário.

## Funcionalidades

- Cadastro de usuários
- Login e autenticação simples
- Cadastro de músicas
- Edição de músicas
- Listagem do catálogo de músicas
- Busca de música por ID
- Remoção de músicas
- Criação e gerenciamento de playlists
- Controle de acesso para operações de playlist, permitindo que apenas o dono realize alterações

## Arquitetura

O projeto está organizado em camadas principais:

- domínio: classes como Usuario, Musica e Playlist
- controladores: regras de negócio e manipulação dos objetos
- UI: interação com o usuário via terminal
- fachada: camada de acesso para simplificar a comunicação entre a interface e os controladores

## Estrutura do projeto

```text
src/
└── main/
    └── java/
        └── br/
            └── edu/
                └── ifpar/
                    └── tsi3/
                        └── tsfy/
                            ├── controladores/
                            ├── dominio/
                            ├── main/
                            └── UI/
```

## Requisitos

- Java 18 ou superior
- Maven (opcional, para compilação e execução facilitadas)

## Como executar

### 1. Compilar o projeto

Se o Maven estiver instalado:

```bash
mvn compile
```

### 2. Executar a aplicação

```bash
java -cp target/classes br.edu.ifpar.tsi3.tsfy.main.Main
```

## Exemplo de uso

Ao iniciar o programa, o usuário poderá:

1. Criar um novo cadastro
2. Fazer login
3. Cadastrar músicas no catálogo
4. Visualizar, editar ou remover músicas
5. Gerenciar playlists associadas ao usuário

## Licença

Este projeto está sob a licença [LICENSE](LICENSE).
