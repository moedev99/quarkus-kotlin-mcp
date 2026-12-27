# MCP Room Booking Server

> **This project is purely for trying things out.** It is a learning experiment with the Model Context Protocol (MCP), Quarkus and Kotlin. It is not meant for production use.

A small MCP server that finds available meeting rooms. The data is in memory and the "booking API" is simulated, so nothing is actually booked or saved.

## Tech stack

- Kotlin 2.4.20
- Quarkus 4.0.2.1
- Quarkus MCP Server (HTTP transport)
- Java 25
- Maven

## What it offers

| Type | Name | Description |
|---|---|---|
| Tool | `findAvailableRooms` | Finds free rooms for a date, hour and number of people |
| Resource | `agenda://spring-workshop` | Sample workshop agenda |
| Prompt | `find_team_room` | Asks the model to find a room for a team meeting |

The booking rules are only given to the model as context. The tool does not enforce them.

## Run it

```bash
mvn quarkus:dev
```

The server listens at `http://localhost:8080/mcp`.

## Try it with the MCP Inspector

Requires Node.js.

```bash
npx @modelcontextprotocol/inspector
```

Add a server with the transport **Streamable HTTP** and the URL `http://localhost:8080/mcp`, then connect.

## Use it with Claude Code

```bash
claude mcp add --transport http rooms http://localhost:8080/mcp
```

Then try:

- Ask: `Find a room for 6 people tomorrow at 2pm`
- Attach the rules: `@rooms:rooms://policy`
- Run the prompt: `/mcp__rooms__find_team_room <YYYY-MM-DD> 14 6`

## Note

If your IDE shows `Unresolved reference 'listOf'` while Maven builds fine, check that your IDE is recent enough for your Kotlin version.
 