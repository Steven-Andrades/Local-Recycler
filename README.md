# Local Recyclers
This is a contact manager application for your local recyclers and search through the list of recycling contacts. It provides
a GUI interface to store, retreive, sort, search and filter through local recycling services.

![Main Window](screenshots/main-window.png)

## Features
- **CRUD Operation**: Create, Read, Update, Delete recycling contact details.
- **Navigation Controls**: First, Previous, Next, and Last buttons for browsing through contact details.
- **Find Fuction**: Find contacts by their name. 
- **Binary Search**: Lookup of sorted contact details and display index number.
- **Sort Function**: Sort contacts by alphabetically by name.
- **Filter Function**: Filter contact details by material type.
- **Data Persistence**: Loads data on startup and Saves data as a CSV file (Max 100 contacts).

## How to use
1. Launch the application through your IDE.
2. Click "New" to clear the form.
3. Fill in the details in the form and click "Save" to add a new entry.
4. Use the Navigation buttons to cycle through each contact details.
5. Click "Delete" to remove contact details you are currently on.
6. Enter a business name in the find field in the top right, then click "Find" to load their details.
7. Click "Sort by Busn Name" to list all contact details in alphabetical order in the Recylers List.
8. Enter a business name in the filter field under "Exit", then click "Binary Search by Busn Name" to display
   the contact detail index position.
9. Enter the material type (e.g computers, plastic) in the filter field under "Exit", then click "Filter by" to display
   all businesses that recycle that mertial.
10. Click "Exit" to close the application.

## Technologies / Tools
- **Language**: Java Standard Edition.
- **GUI Framework**: Java Swing, Spring Layout.
- **Data Management**: CSV file format for data persistence.

## Prerequisites
- IntelliJ IDEA (or any suitable IDE).
- Java Development Kit 8 (JDK) or higher.
- Java Runtime Environment (JRE) 8 or higher.
