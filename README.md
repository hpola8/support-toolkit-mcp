# Support Toolkit MCP Server

A Java / Spring Boot **MCP (Model Context Protocol)** server exposing a small,
invented customer-support domain as tools an AI agent - Claude Desktop, Claude
Code, or any other MCP client - can call directly.

This is a personal portfolio project. It uses entirely synthetic seed data and
an invented domain; it has no relationship to any employer's product, data,
or business logic.

## Why this project, and not just a chatbot

A basic "chat with an LLM" demo proves you can call an API. An MCP **server**
proves something closer to real engineering: that you can take your own
backend logic and expose it, safely and predictably, as tools an AI agent can
call. That's the pattern companies are actually adopting internally right now
to connect AI to real systems.

## Architecture

```
                     MCP Client (Claude Desktop / Claude Code)
                                    |
                         Streamable HTTP transport
                                    |
                     Spring AI MCP Server (this project)
                                    |
                      CustomerSupportTools (@Tool methods)
                                    |
              ------------------------------------------------
              |                    |                          |
       OrderService       KnowledgeBaseService         EscalationService
              |                    |                          |
         Seed data            Seed data              In-memory (thread-safe)
```

- **Tool layer** (`CustomerSupportTools`) - thin adapters exposed to the AI
  agent via Spring AI's `@Tool` annotation. Validates input and always
  returns a structured, typed result - never a raw string or a thrown
  exception the agent has to parse.
- **Service layer** -the actual business logic, cleanly separated from the
  AI-facing layer so it could be swapped for a real database without
  touching the tool contracts.
- **Seed data** - static, invented in-memory data. No external DB required
  to run the demo.

## Tools exposed

| Tool | Description |
|------|-------------|
| `lookupOrderStatus(orderId)` | Returns status/details for a given order, or a structured "not found" / "invalid format" result. |
| `searchKnowledgeBase(query)` | Keyword search across a small FAQ dataset. Returns a match count alongside results, so an agent can decide whether to escalate. |
| `escalateToHuman(ticketId, reason)` | Creates an escalation record for a human agent to follow up on. |

**The interesting pattern:** `searchKnowledgeBase` returning zero matches is
meant to be followed by `escalateToHuman` in the same agent conversation —
this mirrors a retry/fallback pattern rather than a single-shot tool call.

## Prerequisites

- JDK 21+
- Maven 3.9+
- (Optional, to actually connect an agent) Claude Desktop or Claude Code

## Running it

```bash
mvn clean install
mvn spring-boot:run
```

The server starts on `http://localhost:8080` using the Streamable HTTP MCP
transport.

## Running the tests

```bash
mvn test
```

Covers the service layer (order lookup, KB search, thread-safe escalation
creation under concurrent calls) and the tool layer (input validation, the
search-then-escalate flow).

## Connecting an MCP client

Example Claude Desktop config entry (`claude_desktop_config.json`):

```json
{
  "mcpServers": {
    "support-toolkit": {
      "url": "http://localhost:8080"
    }
  }
}
```

Once connected, try prompts like:

- "Look up the status of order ORD-1003."
- "What's the return policy?"
- "A customer asks about international shipping delays for a rare edge
  case — search the knowledge base, and if there's no good answer,
  escalate it."

That last prompt is the one that exercises the multi-step tool-call pattern.
