# University App (Gautam Buddha University)

Role-Based Access Control (RBAC) implementation for an Android app using **Java + MVVM + Firebase**.

## Implemented Roles
- Admin
- Faculty
- Student

## Navigation Flow
`LoginActivity -> RoleCheckActivity -> role dashboard`

- admin -> `AdminDashboardActivity`
- faculty -> `FacultyDashboardActivity`
- student -> `StudentDashboardActivity`

## Core Packages
- `model/`: User, Announcement, Notification, Subject models
- `repository/`: Firebase data access layer
- `viewmodel/`: AdminViewModel, FacultyViewModel, StudentViewModel
- `ui/`: Login, RoleCheck, dashboards, adapters
- `utils/`: `RoleManager` for central role constants + redirection

## Firebase Collections
```text
users/{userId}
  name, email, role, department

announcements/{announcementId}
  title, message, createdBy, createdAt

notifications/{notificationId}
  message, targetRole, senderId, createdAt

subjects/{subjectId}
  code, title, facultyId
```

## Optional Firestore Security Rules (starter)
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    function isSignedIn() {
      return request.auth != null;
    }

    function userRole() {
      return get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role;
    }

    match /users/{userId} {
      allow read: if isSignedIn();
      allow write: if isSignedIn() && userRole() == 'admin';
    }

    match /announcements/{id} {
      allow read: if isSignedIn();
      allow write: if isSignedIn() && (userRole() in ['admin', 'faculty']);
    }

    match /notifications/{id} {
      allow read: if isSignedIn();
      allow write: if isSignedIn() && (userRole() in ['admin', 'faculty']);
    }
  }
}
```
