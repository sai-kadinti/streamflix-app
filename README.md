# StreamFlix — Java + Spring Boot + Maven

A Netflix-inspired learning project. It uses a Java REST backend and a static HTML/CSS/JS frontend served by Spring Boot. Trailer playback uses YouTube embeds; it does not host films.

## Requirements
- JDK 17 or newer
- Maven 3.6+
- Internet connection for Maven dependencies, Google Fonts, poster images and YouTube embeds

## Run locally
```bash
mvn clean package
java -jar target/app.jar
```
Open http://localhost:8080

For development without packaging:
```bash
mvn spring-boot:run
```

## API
- `GET /api/movies` — all titles
- `GET /api/movies?q=horizon` — search by title/description
- `GET /api/movies?category=Sci-Fi` — filter by category
- `GET /api/movies/1` — one title

## Project structure
```text
streamflix/
├── pom.xml
└── src/main/
    ├── java/com/example/streamflix/
    │   ├── StreamflixApplication.java
    │   ├── controller/MovieController.java
    │   └── model/Movie.java
    └── resources/static/
        ├── index.html
        ├── style.css
        └── app.js
```

## Notes
- The catalog is held in memory; restart restores the sample catalog.
- My List is stored in browser localStorage, not a user account/database.
- Posters are remote Unsplash images. YouTube may restrict embedding for some videos or regions; replace a `youtubeId` with a video whose owner permits embedding.
- This is a demo, not a production streaming service. Do not distribute copyrighted films or bypass platform restrictions.
