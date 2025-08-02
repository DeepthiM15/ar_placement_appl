AR Placement App (Android - Java)
📱 Overview
A minimal Android AR application built using ARCore in Java, with an Empty Views Activity structure. The app allows users to select a drill and place a virtual drill marker (represented by a 3D cube) on detected horizontal surfaces in the real world.

🚀 Features
Drill Selection UI

Dropdown list to select from 3 mock drills (Drill 1, Drill 2, Drill 3)

Each drill opens a details page with image, description, and tips

Button to launch the AR view

AR Scene

Horizontal plane detection using ARCore

Tap to place a single 3D object (colored cube) on the floor

Only one object allowed at a time

🛠 Tech Stack
Java (Android SDK)

ARCore

Android Studio (Empty Views Activity Template)

📦 How to Run
Clone or download the project.

Open it in Android Studio.

Build and run the app on an ARCore-supported Android device.

Grant necessary camera permissions.

Select a drill → Start AR Drill → Tap on ground to place drill marker.

📁 Files Included
Complete source code (Java)

APK file (if included)

Assets: Dummy drill data & images

🔗 Notes
Only mock data and basic shapes are used (no real 3D models).

Designed for demonstration or prototype purposes.
