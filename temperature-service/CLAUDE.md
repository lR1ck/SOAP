# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Spring Boot 3.5.7 web service project built with Java 17 and Maven. The project is configured to provide both REST and SOAP web services for temperature-related operations.

**Group ID:** `com.soap.temperatura`
**Artifact ID:** `temperature-service`
**Base Package:** `com.soap.temperatura.temperature`

## Build and Development Commands

### Build and Package
```bash
./mvnw clean package
```

### Run the Application
```bash
./mvnw spring-boot:run
```

### Run Tests
```bash
./mvnw test
```

### Run a Single Test
```bash
./mvnw test -Dtest=TemperatureServiceApplicationTests
```

### Clean Build Artifacts
```bash
./mvnw clean
```

## Architecture

### Technology Stack
- **Spring Boot 3.5.7** with Java 17
- **spring-boot-starter-web** - REST API support
- **spring-boot-starter-web-services** - SOAP web services support
- **Maven** - Build tool (Maven wrapper included)

### Project Structure
The project follows standard Spring Boot and Maven conventions:
- Main application class: `TemperatureServiceApplication.java`
- Configuration: `src/main/resources/application.properties`
- Application name is configured as `temperature-service`

### Current State
This is a fresh Spring Boot starter project. The SOAP web service implementation has not yet been added. When implementing SOAP services, you will need to:
- Define XSD schemas for temperature data
- Configure WSDL endpoint mappings
- Implement service endpoints and data contracts
