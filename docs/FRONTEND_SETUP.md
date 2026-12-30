# Imfundo Frontend Setup

## 1. Frontend Technology

Imfundo uses Angular and TypeScript for its frontend application.

Development environment:

- Node.js: 26.13.1
- npm: 11.20.0
- Angular CLI: 22.3.2
- Styling: CSS
- Application architecture: Standalone components
- Routing: Enabled

## 2. Prerequisites

Install the following tools:

- Node.js
- npm
- Angular CLI

Verify the installations using:

```powershell
node --version
npm.cmd --version
ng.cmd version
```

## 3. Angular CLI Installation

Install Angular CLI globally:

```powershell
npm.cmd install -g @angular/cli
```

## 4. Workspace Creation

The Angular workspace was created inside the existing `frontend` directory using:

```powershell
ng.cmd new imfundo-frontend --directory frontend --routing --style css --standalone --skip-git --ssr=false
```

Configuration:

- Project name: imfundo-frontend
- Directory: frontend
- Routing: Enabled
- Styling: CSS
- Standalone components: Enabled
- Git initialisation: Skipped to preserve the existing repository
- Server-side rendering: Disabled

## 5. Installing Dependencies

Angular automatically installed the required project packages during workspace creation.

To install dependencies again when setting up the project on another computer:

```powershell
Set-Location .\frontend
npm.cmd install
```

## 6. Building the Application

From the Angular workspace directory:

```powershell
Set-Location .\frontend
ng.cmd build
```

The first production build completed successfully on 30 December 2026.

Build output:

`frontend/dist/imfundo-frontend`

## 7. Development Server

To start the Angular development server:

```powershell
Set-Location .\frontend
ng.cmd serve
```

The application can normally be accessed at:

`http://localhost:4200`

Press `Ctrl + C` to stop the development server.

## 8. Current Status

| Component | Status |
|---|---|
| Node.js | Installed |
| npm | Installed |
| Angular CLI | Installed |
| Angular workspace | Created |
| TypeScript configuration | Created |
| Routing | Enabled |
| CSS styling | Configured |
| Angular production build | Successful |

## 9. Notes

PowerShell execution policy restrictions may prevent the use of npm PowerShell scripts.

Use `npm.cmd` and `ng.cmd` in PowerShell when necessary.

No database credentials or application secrets should be stored in frontend source files.

## 10. Development Server Verification

The Angular development server was successfully tested.

Command:

```powershell
Set-Location .\frontend
ng.cmd serve
```

Verification results:

- Application compiled successfully.
- Development server started successfully.
- Local URL: `http://localhost:4200/`
- Default Angular starter page loaded successfully in the browser.
- Watch mode enabled.
- Development server stopped successfully using `Ctrl + C`.

Result: PASS