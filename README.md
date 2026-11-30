My Tasks - Android To-Do App
A clean, minimalist, and modern Android To-Do application built with Kotlin, Jetpack Compose / XML, MVVM Architecture, and Room Database. Designed with a sleek monochrome UI to help you manage your daily tasks effortlessly.
📱 Screenshots
<p align="center">
 <img width="1280" height="2856" alt="Screenshot_20261130_192354" src="https://github.com/user-attachments/assets/6ed5e299-dd77-435f-8e31-7d31da567a68" />
 <img width="1280" height="2856" alt="Screenshot_20261130_192402" src="https://github.com/user-attachments/assets/1a59a950-4280-4ccf-94a5-b97f03e6051c" />
 <img width="1280" height="2856" alt="Screenshot_20261130_192421" src="https://github.com/user-attachments/assets/d2cb4cd8-07fe-4982-a90b-fcf9b40f31ee" />
<img width="1280" height="2856" alt="Screenshot_20261130_192447" src="https://github.com/user-attachments/assets/6dd15d76-e4f7-43a6-a740-665db54dd8ae" />
<img width="1280" height="2856" alt="Screenshot_20261130_192504" src="https://github.com/user-attachments/assets/42484bfa-3cfc-48bd-85c3-da2f749aceea" />


✨ Features
Create Tasks: Quickly add new tasks using a sleek bottom sheet modal (`+ New Task`).
Read & Track Progress: View all tasks in a clean list with a dynamic counter showing how many tasks are remaining today (`X remaining today`).
Mark as Completed: Toggle task completion with a single tap, automatically applying a strikethrough effect and muted styling.
Update Tasks: Edit existing task titles seamlessly via the update bottom sheet.
Delete Tasks: Remove unwanted or completed tasks with a single click on the delete icon.
Offline Persistence: All tasks are stored locally on the device using Room Database, ensuring your data persists across app restarts.
🛠️ Tech Stack & Architecture
Language: Kotlin
UI Toolkit: Jetpack Compose & XML (Material Design 3 components, Bottom Sheets, Floating Action Buttons)
Architecture: MVVM (Model-View-ViewModel) for clean separation of concerns and lifecycle-aware UI state management.
Local Database: Room Persistence Library (SQLite abstraction)
Asynchronous Programming: Kotlin Coroutines & Flow / LiveData for reactive UI updates.
📂 Project Structure
```text
MyTasks-Todo-App/
├── screenshots/                    # App screenshots for README
│   ├── empty_state.png
│   ├── create_task.png
│   ├── task_list.png
│   └── update_task.png
└── app/src/main/java/com/example/mytasks/
    ├── data/
    │   ├── local/
    │   │   ├── TaskDao.kt          # Database access object (CRUD queries)
    │   │   └── TaskDatabase.kt     # Room database instance
    │   ├── model/
    │   │   └── Task.kt             # Data entity representing a To-Do item
    │   └── repository/
    │       └── TaskRepository.kt   # Single source of truth for data operations
    ├── ui/
    │   ├── components/             # Reusable UI elements (TaskCard, BottomSheets)
    │   ├── theme/                  # App colors, typography, and styling
    │   └── MainScreen.kt           # Main UI layout
    ├── viewmodel/
    │   └── TaskViewModel.kt        # Manages UI state and interacts with Repository
    └── MainActivity.kt             # Entry point of the application
```
🚀 Getting Started
Prerequisites
Android Studio (Hedgehog or newer recommended)
JDK 17 or higher
Android SDK API 24 (Android 7.0) or higher
Installation
Clone the repository:
```bash
   git clone https://github.com/yourusername/my-tasks-todo-app.git
   ```
Open in Android Studio:
Open Android Studio and select File > Open.
Navigate to the cloned directory and click OK.
Build and Run:
Wait for Gradle to sync all dependencies.
Connect an Android device or start an Emulator.
Click the Run button (`Shift + F10`).
🤝 Contributing
Contributions, issues, and feature requests are welcome! Feel free to check the issues page if you want to contribute.
Fork the Project
Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
Push to the Branch (`git push origin feature/AmazingFeature`)
Open a Pull Request
📄 License
Distributed under the MIT License. See `LICENSE` for more information.
