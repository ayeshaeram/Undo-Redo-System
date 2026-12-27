Undo-Redo System
A smart text editing experience powered by Java and Stack data structures

💡 About the Project
The Undo-Redo System is a Java-based text editor that demonstrates a practical application of the Stack data structure. Users can insert, delete and replace text, undo unwanted changes and redo them when needed, all through a simple menu driven console interface.

✨ Key Features
Insert Text: Add new content to the document.
Delete Text: Remove unwanted content.
Replace Text: Modify existing text.
Undo: Return to the previous document state.
Redo: Restore an undone change.
View Document: Display the current text at any time.

🧠 How It Works
The project is based on the Stack principle of LIFO (Last In, First Out) and uses two stacks to manage document history.
Undo Stack: Stores previous document states.
Redo Stack: Stores states that can be restored after an undo.
Workflow: User Action → Save Previous State → Update Document → Undo / Redo → Display Result

🛠️ Technology Stack
Java: Implements the text editor and its operations.
Stack: Stores document history for undo and redo.
VS Code: Used to write, run and debug the code.
DSA: Applies the LIFO principle to editing history.

📂 Project Structure
EditorApp.java: Displays the menu and handles user input.
EditorAction.java: Handles editing actions.
TextDocument.java: Stores and manages the text content.
UndoRedoManager.java: Manages the undo and redo stacks.

▶️ Getting Started
Requirements: Java JDK, Visual Studio Code and Java Extension Pack.
First, download or clone this repository and open the project folder in VS Code. Next, open a terminal in the folder containing the Java files. Compile the code with the command javac *.java and run it with the command java EditorApp. Then choose operations from the console menu.

🎯 What Makes This Project Interesting?
It turns a basic data structures concept into a practical application, showing how stacks can manage editing history in a text editor.

🚀 Future Enhancements
Graphical User Interface (GUI)
Saving and loading text files
Keyboard shortcuts for undo and redo
Advanced document editing options

📚 Learning Outcomes
Practical implementation of Stack data structures
Understanding LIFO operations
Managing document history
Applying Java and DSA concepts to application development

Built with Java | Powered by Stack | Designed for Smarter Editing
