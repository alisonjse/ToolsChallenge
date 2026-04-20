# 🏦 API de Pagamentos

## 📖 Sobre o projeto
Este projeto é uma **API REST** desenvolvida em **Java com Spring Boot** para simular o processamento de pagamentos.  
O objetivo é permitir operações de **autorização**, **estorno**, **consulta** e **listagem** de transações financeiras.

---

## ⚙️ Tecnologias utilizadas
- **Java 21+**
- **Spring Boot** (framework principal)
- **Spring Web** (para criação dos endpoints REST)
- **Bean Validation (Jakarta Validation)** (para validação dos dados de entrada)
- **JUnit 5** (para testes unitários)
- **Maven** (para gerenciamento de dependências e build)

---

## 📋 Validações de Campos do Payload de Registro de Pagamento

Abaixo está uma tabela com os campos exigidos no **payload de criação de pagamento** (`POST /pagamentos`) e suas respectivas validações:

| Campo                | Tipo             | Obrigatório | Validações                                                   | Exemplo de valor                  |
|----------------------|------------------|-------------|--------------------------------------------------------------|-----------------------------------|
| **id**               | String           | ✅ Sim       | não pode estar em vazio                                      | `"100023568900001"`               |
| **cartao**           | String           | ✅ Sim       | não pode estar em vazio<br> – deve ter exatamente 16 dígitos | `"4444123412341234"`               |
| **descricao.valor**  | Number (Double)  | ✅ Sim       | Não pode ser nulo                                            | `500.50`                          |
| **descricao.dataHora** | String (Data/Hora)  | ✅ Sim       | Deve estar no formato `dd/MM/yyyy HH:mm:ss`                  | `"17/04/2026 15:55:00"`           |
| **descricao.estabelecimento** | String | ✅ Sim       | não pode estar em vazio                                      | `"PetShop Mundo cão"`             |
| **formaPagamento.tipo** | String        | ✅ Sim       | não pode estar em vazio                                      | `"AVISTA"`                        |
| **formaPagamento.parcelas** | Integer   | ✅ Sim       | Deve ser maior ou igual a 1                                  | `1`                               |

---

### ⚠️ Observações importantes
- O campo **cartao** será **mascarado automaticamente** na resposta, exibindo apenas os 4 primeiros e os 4 últimos dígitos (exemplo: `4444********1234`).


## 📌 Endpoints da API de Pagamentos

### 1. Criar pagamento
**POST** `/pagamentos`

#### Request Body
```json
{
  "id": "100023568900001",
  "cartao": "4444123412341234",
  "descricao": {
    "valor": 500.50,
    "dataHora": "17/04/2026 15:55:00",
    "estabelecimento": "PetShop Mundo cão"
  },
  "formaPagamento": {
    "tipo": "AVISTA",
    "parcelas": 1
  }
}
```

####  Response
```json
{
  "id": "100023568900001",
  "cartao": "4444********1234",
  "descricao": {
    "valor": 500.50,
    "dataHora": "17/04/2026 15:55:00",
    "estabelecimento": "PetShop Mundo cão",
    "nsu": "1234567890",
    "codigoAutorizacao": "987654321",
    "status": "AUTORIZADO"
  },
  "formaPagamento": {
    "tipo": "AVISTA",
    "parcelas": 1
  }
}
```

### 2. Estornar pagamento
**POST** `/pagamentos/estornos/{id}`

#### Response
```json
{
  "id": "100023568900001",
  "cartao": "4444********1234",
  "descricao": {
    "valor": 500.50,
    "dataHora": "17/04/2026 15:55:00",
    "estabelecimento": "PetShop Mundo cão",
    "nsu": "1234567890",
    "codigoAutorizacao": "987654321",
    "status": "CANCELADO"
  },
  "formaPagamento": {
    "tipo": "AVISTA",
    "parcelas": 1
  }
}

```

### 3. Consultar pagamento por ID
**GET** `/pagamentos/consultas/{id}`

#### Response
```json
{
  "id": "100023568900001",
  "cartao": "4444********1234",
  "descricao": {
    "valor": 500.50,
    "dataHora": "17/04/2026 15:55:00",
    "estabelecimento": "PetShop Mundo cão",
    "nsu": "1234567890",
    "codigoAutorizacao": "987654321",
    "status": "AUTORIZADO"
  },
  "formaPagamento": {
    "tipo": "AVISTA",
    "parcelas": 1
  }
}

```

### 4. Listar todos os pagamentos
**GET** `/pagamentos/consultas`

#### Response
```json
[
  {
    "id": "100023568900001",
    "cartao": "4444********1234",
    "descricao": {
      "valor": 500.50,
      "dataHora": "17/04/2026 15:55:00",
      "estabelecimento": "PetShop Mundo cão",
      "nsu": "1234567890",
      "codigoAutorizacao": "987654321",
      "status": "AUTORIZADO"
    },
    "formaPagamento": {
      "tipo": "AVISTA",
      "parcelas": 1
    }
  }
]

```

## 🏗️ Padrões de Projeto Utilizados

Este projeto aplica alguns **padrões de projeto** importantes para manter a organização e clareza do código:

### 1. Service Layer (Camada de Serviço)
- O `PagamentoService` centraliza toda a lógica de negócio relacionada a pagamentos.
- Esse padrão separa a **lógica de negócio** da **camada de controle** (Controllers), deixando o código mais limpo e fácil de manter.

---

### 2. Repository
- O `PagamentoRepository` encapsula o acesso aos dados, simulando um banco de dados em memória com `ConcurrentHashMap`.
- Esse padrão isola a **persistência** da lógica de negócio, permitindo que o `PagamentoService` apenas consuma métodos como `salvar`, `buscarPorId`, `listarTodos` e `atualizar`.

---

### 3. DTO (Data Transfer Object)
- Classes como `TransacaoRequest` e `TransacaoResponse` são **DTOs**.
- Elas servem para transportar dados entre camadas (entrada e saída da API), sem expor diretamente as entidades internas.

---

### 4. Factory Method
- O método `TransacaoResponse.from(Transacao transacao)` funciona como um **Factory Method**, pois encapsula a lógica de criação de um objeto `TransacaoResponse` a partir de uma `Transacao`.
- Isso evita duplicação de código e garante consistência na transformação de entidades em respostas.

---

### 5. Strategy (utilitário de máscara de cartão)
- O `CardUtils.maskCard` encapsula a regra de mascaramento do cartão.
- Esse utilitário segue o princípio do **Strategy**, permitindo que a lógica de mascaramento seja isolada e facilmente substituída ou evoluída sem impactar o restante do sistema.

