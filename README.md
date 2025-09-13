# The Microservice Maze

## Theme
Spring Boot Microservices

## Description
This project demonstrates a common bug in microservice architectures: call loops between services resulting in 502 Bad Gateway errors. Two Spring Boot services (Service A and Service B) are set up to call each other in a loop.

## Structure
- `service-a/` - Service A source code
- `service-b/` - Service B source code

## How the Bug Occurs
- Service A exposes `/call-b` endpoint, which calls Service B's `/call-a` endpoint.
- Service B exposes `/call-a` endpoint, which calls Service A's `/call-b` endpoint.
- When either endpoint is called, the services enter a call loop, eventually causing a 502 Bad Gateway error due to stack overflow or gateway timeout.

## How to Run (if dependencies are added)
1. Add Maven/Gradle build files and required Spring Boot dependencies to each service.
2. Start Service A on port 8081 and Service B on port 8082.
3. Call `http://localhost:8081/call-b` or `http://localhost:8082/call-a` in your browser or via postman.
4. Observe the 502 error due to the call loop.

## How to Fix
- **Break the call loop:**
    - Add logic to prevent recursive calls (e.g., a request header or a circuit breaker).
    - Remove or refactor the endpoints so they do not call each other indefinitely.
- **Example Fix:**
    - Only allow one service to call the other, or add a termination condition.
    - Use Spring Cloud Circuit Breaker or add a custom check to stop recursion.

## Note
This code is intentionally buggy and not runnable as-is. It is for educational purposes to demonstrate the bug and how to fix it.