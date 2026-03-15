🍲 Project Delta: Rescue Anna (Food Donation App)
Rescue Anna is a community-driven Android application designed to bridge the gap between food surplus and food insecurity. Built with a modern architecture, the app allows users to seamlessly transition between being a Donor or a Receiver, ensuring that no meal goes to waste. 
🚀 Key Features
Dynamic Role Switching: A unique toggle system allowing a single user to switch between Donate Mode and Receive Mode. (Note: Users can only perform one role at a time to maintain process integrity).
Real-time Postings: View available food donations in your area instantly using Firebase Real-time/Firestore capabilities.
Intuitive UI: Built entirely with Jetpack Compose for a smooth, declarative, and modern user experience.
Secure Authentication: Firebase Auth integration for safe user onboarding and profile management.
Donor Dashboard: Easily list food items with descriptions, expiry times, and pickup locations.
Receiver View: Browse categorized listings and "claim" food before it expires. 
🛠 Tech Stack
Language: Kotlin - 100% Type-safe and expressive.
UI Framework: Jetpack Compose - Modern toolkit for native UI.
Architecture: MVVM (Model-View-ViewModel) - Ensuring clean separation of concerns and testability.
Database: Firebase Firestore - NoSQL cloud database for real-time data syncing.
Authentication: Firebase Auth.
Asynchronous Tasks: Kotlin Coroutines & Flow for reactive data streams. 
🏗 Architecture Overview
The app follows the Official Android Architecture Guidance:
UI Layer: Composable functions that observe StateFlow from ViewModels.
Domain Layer: ViewModels handling business logic and state production.
Data Layer: Repository pattern for abstracting Firebase data sources. 
