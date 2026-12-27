⚡ Undo-Redo System

A Smart Text Editing Experience Powered by Java & Stack Data Structures

💡 About the Project

Ever made a change while editing and wished you could go back? That's exactly what our Undo-Redo System is designed to solve!

This project is a Java-based text editor that allows users to manage their text changes easily. It uses the power of two stacks to remember previous actions, undo unwanted changes, and redo them whenever needed.

The application provides a simple, interactive, menu-driven console interface for managing text operations.

✨ Key Features

- ✍️ Insert Text – Add new content to the document.
- 🗑️ Delete Text – Remove unwanted content.
- 🔄 Replace Text – Modify existing text.
- ↩️ Undo Action – Return to the previous document state.
- ↪️ Redo Action – Restore an undone change.
- 📄 View Document – Display the current text at any time.

🧠 The Logic Behind the System

The main concept of this project is Stack (LIFO – Last In, First Out).

We use two stacks to manage document history:

- Undo Stack: Keeps track of previous document states.
- Redo Stack: Stores states that can be restored after an Undo operation.

System Workflow

User Action → Save Previous State → Update Document → Undo / Redo → Display Result

🛠️ Technology Stack

Technology| Purpose
Java| Core programming language
Stack| Managing document history
VS Code| Development environment
DSA| Project logic and implementation

📂 Project Structure

- "EditorApp.java" – Main program and user interaction.
- "EditorAction.java" – Handles editing actions.
- "TextDocument.java" – Manages document content.
- "UndoRedoManager.java" – Controls Undo and Redo functionality.

▶️ Getting Started

Requirements:

- Java JDK
- Visual Studio Code
- Java Extension Pack

Run the Project:

1. Download or clone this repository.
2. Open the project folder in VS Code.
3. Compile the Java source files.
4. Run "EditorApp.java".
5. Choose operations from the console menu.

🎯 What Makes This Project Interesting?

This project turns a basic Data Structures concept into a practical application. Instead of using stacks only for theoretical operations, it demonstrates how stacks can manage editing history in a text editor.

🚀 Future Enhancements

- Graphical User Interface (GUI).
- Save and load text files.
- Keyboard shortcuts for Undo and Redo.
- Advanced document editing options.

📚 Learning Outcomes

- Practical implementation of Stack data structures.
- Understanding LIFO operations.
- Managing document history.
- Applying Java and DSA concepts to application development.

---

Built with Java | Powered by Stack | Designed for Smarter Editing
