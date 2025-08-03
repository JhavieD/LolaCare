# 📱 Lola's Medication Reminder App

A simple, offline Android app designed specifically for elderly users to manage medication and blood sugar test reminders.

## 🎯 Target User

This app is designed for **Lola**, an elderly woman with medical conditions requiring regular medication and blood sugar testing. The interface is optimized for elderly users with:

- **Large buttons** and text for easy interaction
- **High contrast colors** for better visibility
- **Simple navigation** with minimal complexity
- **Offline functionality** - no internet required

## ✨ Features

### 🔔 Core Functionality
- **Daily Medication Reminders** (e.g., Metformin at 8 AM & 8 PM)
- **Blood Sugar Test Reminders** (e.g., 6:30 AM daily)
- **Local Notifications** that persist after device reboot
- **Task Completion Tracking** with "Done" button
- **Offline Operation** - all data stored locally

### 🎨 Elderly-Friendly Design
- **Large UI Elements** (72dp minimum button height)
- **High Contrast Colors** for better visibility
- **Simple Flow**: Home → Today's Tasks → Add New Task
- **Clear Visual Indicators** with icons for medication vs sugar tests
- **Large Text** (18sp minimum) throughout the app

### 📊 Data Management
- **Room Database** for local storage
- **Task History** tracking completion dates
- **Persistent Alarms** that survive device restarts
- **No Cloud Sync** - completely private and offline

## 🏗️ Technical Architecture

### 📱 Android Components
- **Kotlin** with modern Android development practices
- **Room Database** for local data persistence
- **ViewModel + LiveData** for UI state management
- **AlarmManager** for reliable notification scheduling
- **Material Design** components for consistent UI

### 🔧 Key Classes
- `MainActivity` - Home screen with today's tasks
- `AddTaskActivity` - Simple form for adding new reminders
- `TaskAdapter` - RecyclerView adapter for task display
- `MainViewModel` - Business logic and data operations
- `AlarmScheduler` - Manages notification timing
- `NotificationHelper` - Handles notification display

### 🗄️ Database Schema
```sql
-- Tasks table
CREATE TABLE tasks (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    time TEXT NOT NULL,  -- HH:mm format
    type TEXT NOT NULL,  -- MEDICATION or SUGAR_TEST
    isActive INTEGER DEFAULT 1,
    createdAt INTEGER
);

-- Task completions table
CREATE TABLE task_completions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    taskId INTEGER,
    completedAt INTEGER,
    date TEXT  -- YYYY-MM-DD format
);
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (Android 7.0)
- Kotlin 1.9.10+

### Installation
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle dependencies
4. Build and run on device/emulator

### First Time Setup
1. **Grant Notification Permissions** when prompted
2. **Add your first task** using the "Add New Task" button
3. **Set medication reminders** (e.g., "Metformin" at 8:00 AM)
4. **Set sugar test reminders** (e.g., "Morning Sugar Test" at 6:30 AM)
5. **Test notifications** by setting a reminder for 1-2 minutes from now

## 📋 Usage Guide

### Adding a New Reminder
1. Tap **"Add New Task"** on the home screen
2. Enter a **descriptive name** (e.g., "Metformin", "Sugar Test")
3. Select the **type** (Medication or Sugar Test)
4. Choose the **time** using the time picker
5. Tap **"Save"** to create the reminder

### Marking Tasks as Done
- When a notification appears, tap it to open the app
- Tap the **"Done"** button next to the completed task
- The button will change to **"Completed"** and become disabled

### Daily Routine
- Open the app to see **today's tasks**
- Complete tasks as they come due
- Check the **"View History"** button for recent activity

## 🔧 Development Phases

### ✅ Phase 1: Core Setup (Complete)
- [x] Android project initialization
- [x] Room database setup
- [x] Basic UI layouts

### ✅ Phase 2: Scheduling Core (Complete)
- [x] Task entry screen
- [x] Database operations
- [x] Alarm scheduling

### ✅ Phase 3: Notifications & Daily View (Complete)
- [x] Daily task list
- [x] Local notifications
- [x] Task completion tracking

### 🎨 Phase 4: UI Refinement (Complete)
- [x] Large text and buttons
- [x] High contrast design
- [x] Elderly-friendly interface

### 🔄 Phase 5: Final Touches (In Progress)
- [x] Boot completion handling
- [ ] History view implementation
- [ ] Final testing and polish

## 🛡️ Permissions

The app requires these permissions:
- `POST_NOTIFICATIONS` - For reminder notifications
- `RECEIVE_BOOT_COMPLETED` - To restore alarms after restart
- `SCHEDULE_EXACT_ALARM` - For precise timing
- `USE_EXACT_ALARM` - For reliable alarms

## 🤝 Contributing

This app is designed for a specific elderly user. If you want to adapt it for other users:

1. **Maintain the elderly-friendly design principles**
2. **Keep the offline functionality**
3. **Test on actual elderly users**
4. **Consider accessibility features**

## 📄 License

This project is created for educational and personal use. Feel free to adapt it for your own elderly family members.

---

**Built with ❤️ for Lola and all elderly users who need simple, reliable medication reminders.** 