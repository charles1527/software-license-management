# Software License Management API

API REST desenvolvida em Java com Spring Boot para o gerenciamento de licenças de softwares, permitindo controle de vencimentos, status, unidades e cursos responsáveis.

## Tecnologias e Ferramentas
* **Java** & **Spring Boot**
* **Spring Data JPA** & **MySQL**
* **Bean Validation** (Validação de dados de entrada)
* **Swagger / OpenAPI** (Documentação interativa)
* **JUnit 5** & **Mockito** (Testes unitários)
* **Lombok** & **Maven**

## Arquitetura e Boas Práticas Aplicadas
* **Arquitetura em Camadas:** Separação clara entre `Controller`, `Service` e `Repository`.
* **Padrão DTO com Java Records:** Isolamento da entidade do banco de dados (`SoftwareRequestDTO` e `SoftwareResponseDTO`).
* **Tratamento Global de Exceções:** Interceptação de erros de validação com `@RestControllerAdvice` retornando mensagens amigáveis (HTTP 400).
* **Paginação e Ordenação:** Listagens otimizadas com `Pageable` e `@PageableDefault`.
* **Consultas Customizadas:** Filtro por status utilizando *Derived Queries* (`findByStatusIgnoreCase`).
* **Testes Unitários:** Cobertura das regras de negócio no `SoftwareService` com isolamento da camada de banco via Mockito.

## Endpoints Principais
| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/softwares` | Cadastra uma nova licença de software |
| `GET` | `/api/softwares` | Lista licenças com paginação e ordenação |
| `GET` | `/api/softwares/{id}` | Busca uma licença específica por ID |
| `GET` | `/api/softwares/status/{status}` | Filtra licenças por status (ex: Ativo, Expirado) |
| `PUT` | `/api/softwares/{id}` | Atualiza os dados de uma licença existente |
| `DELETE` | `/api/softwares/{id}` | Remove uma licença pelo ID |

## Como executar localmente
1. Clone o repositório:
   ```bash
   git clone [https://github.com/SEU-USUARIO/software-license-management.git](https://github.com/SEU-USUARIO/software-license-management.git)