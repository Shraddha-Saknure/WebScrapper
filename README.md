# WebScrapper

A simple Spring Boot web scraper application that extracts images, links, and videos from a website URL.

## Features

- Enter any website URL in the app UI
- Scrape and display extracted images, links, and videos
- Clear scraped results with the new Clear button

## Technology Stack

- Java 24
- Spring Boot 4.0.6
- Thymeleaf templates
- JSoup for HTML parsing
- Bootstrap 5 for a responsive UI

## Run Locally

1. Make sure you have Java 24 installed.
2. From the project root, run:

```bash
./mvnw spring-boot:run
```

3. Open the app in your browser:

```text
http://localhost:8282
```

## Build

```bash
./mvnw clean package
```

## Project Structure

- `src/main/java` - main application and controllers
- `src/main/resources/templates` - Thymeleaf UI templates
- `src/main/resources/application.properties` - application configuration

## Notes

- The app uses the `/api/scrape` endpoint to fetch and render scraping results.
- The `Clear` button resets the input field and clears displayed images, links, and videos.
