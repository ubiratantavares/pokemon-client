# ⚡ PokeCache API

Uma API REST desenvolvida com Spring Boot 3 e Java 21+ que segue a arquitetura em camadas (Clean/Hexagonal Inspired), 
Programação Orientada a Objetos (POO) e princípios SOLID. O objetivo principal é atuar como um cliente robusto e 
cacheador para a PokeAPI v2, persistindo dados essenciais no banco de dados em memória H2.

O projeto utiliza Spring Data JPA para persistência, WebClient para integração externa reativa e Spring Cache para 
robustez e desempenho, focando na separação clara de responsabilidades.

## ⚙️ Tecnologias Principais

| Categoria           | Tecnologia                                      |
|----------------------|------------------------------------------------|
| **Linguagem**        | Java 21+                                       |
| **Framework**        | Spring Boot 3.x                                |
| **Arquitetura**      | Arquitetura em Camadas, POO, SOLID             |
| **Persistência**     | Spring Data JPA                                |
| **Banco de Dados**   | H2 Database (em memória)                       |
| **Integração Externa** | WebClient (PokeAPI v2)                       |
| **Caching**          | Spring Cache (@Cacheable, @CacheEvict)         |
| **Segurança**        | Spring Security (HTTP Basic e preparo para OAuth2/JWT) |
| **Build Tool**       | Gradle                                         |

## 📦 Estrutura Modular do Projeto

O projeto é organizado em pacotes que refletem a separação de responsabilidades:

| Pacote        | Conteúdo             | Responsabilidade                                                                 |
|----------------|----------------------|----------------------------------------------------------------------------------|
| **controller** | PokemonController    | Interface REST. Recebe requisições HTTP e delega ao Service.                    |
| **service**    | PokemonService       | Lógica de Negócio. Orquestra o cache, busca externa e regras de atualização.    |
| **repository** | PokemonRepository    | Acesso a Dados. Interface JPA para comunicação com o H2.                        |
| **client**     | PokeApiClient        | Cliente Externo. Faz chamadas HTTP à PokeAPI usando WebClient.                  |
| **model**      | Pokemon              | Entidade JPA. Representa o dado cacheado no banco de dados local.               |
| **dto**        | *DTO e *Response     | Transferência de Dados. Estruturas para entrada e saída da API.                 |
| **mapper**     | PokemonMapper        | Mapeamento. Conversão entre DTOs da API externa e Entidades locais.             |

## 🚀 Como Rodar o Projeto

1. Pré-requisitos: Java 21 e Gradle (o wrapper ./gradlew está incluído).

2. Clone o repositório e navegue até a pasta raiz.

3. Execute a aplicação usando o Spring Boot/Gradle Wrapper:

```Shell
./gradlew bootRun
```

A aplicação estará acessível em http://localhost:8080

### Acessos Importantes

| Recurso         | URL                              | Credenciais                      |
|------------------|----------------------------------|-----------------------------------|
| **API Base**     | [http://localhost:8080/api/pokemon](http://localhost:8080/api/pokemon) | —                                 |
| **H2 Console**   | [http://localhost:8080/h2-console](http://localhost:8080/h2-console)   | Usuário: `sa` / Senha: `password` |

🔑 Endpoints da API

Os endpoints para listagem e detalhe são públicos. Os endpoints de cache/importação e atualização (PATCH) são 
protegidos e requerem autenticação (usuário: user, senha: password para autenticação HTTP Basic, ou um token JWT/OAuth2).

| Método | Endpoint | Descrição | Status |
|---------|-----------|-----------|---------|
| **POST** | `/api/pokemon/cache/{nameOrID}` | Consulta a PokeAPI e persiste/atualiza os dados no H2 (Cache). Aciona `@CacheEvict`. | Protegido |
| **GET** | `/api/pokemon?page=0&size=10` | Lista paginada dos Pokémon no cache local. Cacheado com `@Cacheable`. | Público |
| **GET** | `/api/pokemon/{idLocal}` | Retorna o registro completo pelo ID local do H2. | Público |
| **GET** | `/api/pokemon/search?type={typeName}` | Filtra Pokémon cujo tipo contenha `{typeName}` (case-insensitive). | Público |
| **PATCH** | `/api/pokemon/{idLocal}/favorite` | Atualiza os campos `favorite` e `note`. Aciona `@CacheEvict`. | Protegido |

