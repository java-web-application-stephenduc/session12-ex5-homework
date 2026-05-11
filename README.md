# Med Manager (Session 12)

Simple Spring MVC + Thymeleaf app to manage doctors.

## Features
- List doctors in a table
- Add new doctor
- Update doctor by ID
- Search by phone
- Configurable port and context path via `application.properties`

## Project structure
- Java code: `src/main/java`
- Views + config: `src/main/resources`
- Doctor images: `src/main/resources/static/images`

## Run
```powershell
Push-Location "F:\CNTT\HKIII\IT210\Session (12)\ex"
.\gradlew bootRun
Pop-Location
```

Open:
- `http://localhost:8081/med-manager/`
- Doctor list: `http://localhost:8081/med-manager/doctors`

## Notes
- Put avatar images in `src/main/resources/static/images` (e.g., `doctor-1.jpg`).
- The demo uses in-memory data in `DoctorStore`.

