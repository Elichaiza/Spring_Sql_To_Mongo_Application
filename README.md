# SQL to MongoDB Migration

A Spring Boot service that copies records from a MySQL table to a MongoDB collection. You can run it as many times as you like: records that were already copied are updated, not duplicated.

**Built with:** Java 17 · Spring Boot · Spring Data JPA · MySQL · MongoDB · Docker Compose · GitHub Actions

**What it does**

- Starts a transfer through a REST endpoint and reports how many records were read, created and updated
- Works in batches, so the whole table is never loaded into memory
- Keeps the original id of each record, which makes repeated transfers safe
- Is tested against real MySQL and MongoDB servers on every pull request

*Built with Claude as a coding assistant.*

## Example

```
$ curl -X POST http://localhost:8080/transfers
{"read":2,"created":2,"updated":0}

$ curl -X POST http://localhost:8080/transfers
{"read":2,"created":0,"updated":2}
```

## How it works

```mermaid
flowchart LR
    A["POST /transfers"] --> B["TransferController"]
    B --> C["TransferService"]
    C -->|"read the next batch"| D[("MySQL")]
    C -->|"create or update the batch"| E[("MongoDB")]
```

The service reads the next 500 records after the last id it has seen, turns them into documents, and sends them to MongoDB in one request. It repeats this until no records are left.

## Run it

You need Java 17, Maven and Docker.

```sh
cp .env.example .env              # then choose a local password in .env
docker compose up -d --wait       # starts MySQL with two sample records, and MongoDB
export $(cat .env)
mvn spring-boot:run
```

Then start a transfer from another terminal:

```sh
curl -X POST http://localhost:8080/transfers
```

With the same databases running, `mvn verify` runs the tests. They use separate databases, so they do not touch your data.

## Technical details

| Part | Role |
|---|---|
| `TransferController` | The REST endpoint |
| `TransferService` | Reads and writes the batches, and counts the results |
| `SQLPersonRepository` | Reads from MySQL through Spring Data JPA |
| `MongoPersonWriter` | Writes a whole batch to MongoDB in one bulk request |
| `PersonSQL`, `PersonMongo` | A row in MySQL and its document in MongoDB |

**Main decisions**

| Decision | Why |
|---|---|
| The MySQL id is also the MongoDB id | A second transfer finds the same document and updates it |
| Continue from the last id, not from a page number | Stays fast on large tables, and does not skip rows if some are deleted during a transfer |
| `POST` and not `GET` | The request changes data |
| Passwords come from environment variables | No secrets in the code |

**Limits**

- It copies one table with a fixed structure.
- A record that is deleted from MySQL stays in MongoDB.
- The request waits until the transfer ends, so a very large table would need a background job.
- The endpoint has no authentication, so it should not be open to the internet.
