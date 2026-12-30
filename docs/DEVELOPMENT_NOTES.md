
# Imfundo Development Notes

## Purpose

This document records development environment issues, their causes and resolutions during the development of Imfundo.

## 1. Maven Profile Argument Formatting

**Issue:** Maven did not recognise the Spring Boot profile argument and returned an unknown lifecycle phase error.

**Cause:** The Spring Boot profile argument was not passed in the correct format.

**Resolution:** Use the following command:

```powershell
.\backend\mvnw.cmd -f .\backend\pom.xml spring-boot:run "-Dspring-boot.run.profiles=local"
```

## 2. PostgreSQL Authentication Failure

**Issue:** Spring Boot could not authenticate with PostgreSQL.

**Cause:** The DB_PASSWORD environment variable did not contain the correct database password.

**Resolution:** Set the environment variable securely in the PowerShell session before starting the application.

Never store actual database passwords in this document or commit them to GitHub.

## 3. PowerShell Command Entry Errors

**Issue:** PowerShell returned syntax errors when explanatory text and Markdown formatting were entered as commands.

**Cause:** Instructions intended for documentation or explanation were pasted into the terminal.

**Resolution:** Enter PowerShell commands only in the terminal. Add Markdown content directly to documentation files using the VS Code editor.

## 4. Accidental Git File Creation

**Issue:** An unintended file was created in the project root during Git command entry.

**Cause:** Part of a Git command was accidentally entered as a separate command.

**Resolution:** Identify and remove the unintended file, then verify the repository using `git status`.

## 5. README Recovery

**Issue:** The original README content was replaced while adding backend setup instructions.

**Cause:** New documentation was pasted over the existing content rather than appended.

**Resolution:** Restore the original README using Git, then append the backend instructions at the end of the file.

## Development Practices Established

- Review Git changes before committing.
- Keep database credentials out of source control.
- Run automated tests after relevant changes.
- Preserve existing documentation when updating files.
- Verify repository status after commits and pushes.
