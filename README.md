# 📹 Video Session Manager

## 🧠 Overview
Video Session Manager is a Spring Boot-based web application that allows users to create, store, and manage video session details.  
Instead of handling real-time video streaming, this system manages sessions by storing external video links (such as Google Meet or Zoom links).

---

## 🚀 Features
- Create video sessions with:
  - Session Name
  - Session URL (external video link)
  - Description
- Automatically assigns:
  - Start Time
  - Status (ACTIVE)
  - Participant Count (initially 0)
- View and manage all sessions
- Search sessions by:
  - Name
  - Time range
- RESTful APIs for session management
- Simple frontend for interaction

---

## 🏗️ Tech Stack
- Backend: Spring Boot (Java)
- Database: H2 (In-memory)
- ORM: Spring Data JPA
- Frontend: HTML, CSS, JavaScript

---

## 🔄 How It Works
1. User enters session details in the UI
2. Frontend sends request to backend API
3. Backend:
   - Creates a session object
   - Sets default values (status, time, participants)
4. Session is stored in the database
5. Users can retrieve and use the stored session link to join meetings

---

## ⚠️ Important Note
This project does NOT implement real-time video streaming.  
It only manages and organizes video session data using external links.

---

## 🔮 Future Improvements
- Add authentication (JWT-based login system)
- Real-time participant tracking
- Notifications and reminders
- Integration with WebRTC for live video streaming

---

## 👨‍💻 Author
Sachin Kumar
