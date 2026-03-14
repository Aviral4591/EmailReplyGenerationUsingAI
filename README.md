# AI Email Reply Recommendation Extension

## Overview

AI Email Reply Recommendation Extension is a browser extension that automatically suggests intelligent replies to emails using **Google Gemini AI**.

The extension activates only on **mail.com** and analyzes the content of an email to generate **AI-powered reply suggestions**. It consists of a **React-based browser extension frontend** and a **Spring Boot backend service** that integrates with the **Gemini API**.

The goal of the project is to demonstrate **AI integration with real-world applications**, combining **browser extensions, frontend development, and backend services**.

---

## Key Features

- AI-generated email reply suggestions
- Works directly inside **mail.com**
- Browser extension built with **JavaScript and React**
- Backend service built with **Spring Boot**
- Integration with **Google Gemini AI API**
- Context-aware email response generation
- Simple and intuitive UI inside the email compose box

---

## Tech Stack

### Frontend (Browser Extension)

- JavaScript
- React
- Chrome Extension API
- Manifest V3

### Backend

- Java
- Spring Boot
- REST API
- WebClient / RestTemplate
- Gemini AI API

---

## System Architecture

```
Mail.com Email Page
        |
        v
Browser Extension (React + JS)
        |
        v
Spring Boot Backend API
        |
        v
Gemini AI API
        |
        v
Generated Reply Suggestion
```

---

## Project Structure

```
email-reply-ai-extension

backend/
 ├── controller
 ├── service
 ├── dto
 ├── config
 └── application.properties

extension/
 ├── manifest.json
 ├── content.js
 └── styles.css
```

---

## How It Works

1. User opens **mail.com**.
2. The extension detects the email compose box.
3. User clicks **Generate AI Reply**.
4. Email content is sent to the **Spring Boot backend**.
5. Backend calls **Gemini AI API**.
6. Gemini generates a response.
7. The reply is inserted into the compose box.

---

## Installation

### Clone Repository

```
git clone https://github.com/yourusername/email-reply-ai-extension.git
```

---

### Run Backend

Navigate to backend folder:

```
cd backend
```

Run the Spring Boot application:

```
mvn spring-boot:run
```

Backend will start at:

```
http://localhost:8080
```

---

### Setup Extension

1. Open Chrome.
2. Go to:

```
chrome://extensions
```

3. Enable **Developer Mode**.
4. Click **Load Unpacked**.
5. Select the **extension folder**.

---

## Extension Configuration

The extension activates only on **mail.com**.

```

---

## API Endpoint

### Generate AI Reply

**POST**

```
/api/email/generate
```

### Request

```json
{
  "emailContent": "Hi, can you send the latest report by tomorrow?"
}
```

### Response

```json
{
  "reply": "Hello, thank you for your message. I will send the latest report by tomorrow."
}
```

---

## Example Workflow

```
User opens mail.com
        |
Clicks "Generate AI Reply"
        |
Extension extracts email text
        |
Calls Spring Boot API
        |
Gemini generates reply
        |
Reply appears in compose box
```

---

## Future Improvements

- Gmail integration
- Multiple reply tone options
- AI reply customization
- Authentication & security
- Caching responses
- Extension UI improvements

---

## Learning Outcomes

This project demonstrates:

- Browser extension development
- React integration inside extensions
- AI API integration
- Spring Boot REST API development
- Full-stack architecture

## Author

Aviral Srivastava  
Backend Developer | Java | Spring Boot | AI Integration

