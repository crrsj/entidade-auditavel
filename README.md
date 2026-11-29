# 🛡️ Entidade Auditável — Spring Data JPA Auditing

API REST desenvolvida com Spring Boot demonstrando a implementação de **auditoria automática de datas** (`dataCriacao` e `atualizadoEm`) nas entidades utilizando **Spring Data JPA Auditing**.

---

## 📋 Sobre o Projeto

O foco principal desta aplicação é rastrear automaticamente o ciclo de vida dos registros persistidos no banco de dados, eliminando a necessidade de preencher datas manualmente na camada de serviço ou utilizar callbacks repetitivos (`@PrePersist` e `@PreUpdate`) em cada entidade.

### Como a auditoria funciona na prática
* **Criação (`POST`):** Ao salvar um novo registro pela primeira vez, os campos `dataCriacao` e `atualizadoEm` são preenchidos automaticamente com a data e hora exatas da operação.
* **Atualização (`PUT` / `PATCH`):** Ao modificar um registro existente, apenas o campo `atualizadoEm` é renovado. O campo `dataCriacao` permanece intacto (`updatable = false`).

---

## 🛠️ Tecnologias Utilizadas

* **Java 21+**
* **Spring Boot 3**
* **Spring Data JPA** (Auditing)
* **Banco de Dados H2** (em memória)
* **Jackson** (formatação de datas para JSON)
* **SpringDoc OpenAPI / Swagger UI** (documentação interativa da API)

---

## ⚙️ Estrutura da Auditoria

### 1. Habilitando a Auditoria na Aplicação
A auditoria é ativada globalmente na classe principal através da anotação `@EnableJpaAuditing`:

```java
@SpringBootApplication
@EnableJpaAuditing
public class AppGamesApplication {
    public static void main(String[] args) {
        SpringApplication.run(AppGamesApplication.class, args);
    }
}
```
<img width="1920" height="1080" alt="ent" src="https://github.com/user-attachments/assets/1b35158f-033f-4825-8dc2-15bb0c79efbb" />

