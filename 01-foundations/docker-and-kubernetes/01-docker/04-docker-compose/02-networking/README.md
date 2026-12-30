# Docker Compose Networking

| # | Exercise | Concepts |
|---|---|---|
| 01 | Default network | Automatic project network |
| 02 | Custom network | Explicit bridge network |
| 03 | Service discovery | DNS resolution by service name |
| 04 | Network aliases | Additional network-scoped DNS names |
| 05 | Multiple networks | One service attached to multiple networks |
| 06 | Internal network | Externally isolated network |
| 07 | Network isolation | Communication limited by network membership |

## Typical workflow

Run from an exercise directory:

```bash
docker compose config
docker compose up -d
docker compose ps
```

Clean up with `docker compose down`.

## Verification examples

Service discovery:
```bash
docker compose exec client curl http://nginx
```

Aliases:
```bash
docker compose exec client curl http://web-alias
docker compose exec client curl http://website
```

Inspect networks:
```bash
docker network ls
docker network inspect <network-name>
```

Important notes:
- Compose creates a default project network if services do not specify networks.
- Services on a shared network can normally resolve each other by service name.
- Aliases are scoped to the network.
- A service attached to multiple networks can communicate across those network boundaries.
- `internal: true` restricts external connectivity; exact host behaviour can vary in Docker Desktop/WSL2.
