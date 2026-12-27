UNDO / REDO TEXT EDITOR
=======================

PROJECT DESCRIPTION
This is a simple text editor developed using Java. It uses two stacks to
perform Undo and Redo operations.

REQUIREMENTS
1. Java JDK 17 or later.
2. Visual Studio Code (or another Java editor).
3. Java Extension Pack for VS Code (recommended).

PROJECT FILES
1. EditorApp.java       - Main program and menu.
2. TextDocument.java    - Stores and edits the document text.
3. EditorAction.java    - Stores details of each editing action.
4. UndoRedoManager.java - Controls the Undo and Redo stacks.
5. README.txt           - Project details and run instructions.

FEATURES
- Insert text.
- Delete the last character.
- Replace the complete text.
- Undo the most recent action.
- Redo an undone action.
- View the document and Undo/Redo availability.
- A new edit clears the Redo history.

HOW TO RUN
1. Open this project folder in VS Code.
2. Open Terminal > New Terminal.
3. Compile all Java files:
   javac *.java
4. Run the program:
   java EditorApp

DATA STRUCTURE
The project uses two stacks:
- Undo Stack stores actions that can be undone.
- Redo Stack stores actions that have been undone.

A stack follows LIFO (Last In, First Out). The push operation adds an
action, and the pop operation removes the most recent action.

SAMPLE TEST
1. Choose 1 and enter: Hello
2. Choose 1 and enter: World
3. Choose 6 to view the document.
4. Choose 4 to undo the last insertion.
5. Choose 5 to redo the insertion.
6. Choose 7 to exit.

TIME COMPLEXITY
Stack push/pop: O(1).
Text insertion/deletion/replacement: O(n) in the worst case because
characters may need to shift in the StringBuilder.
History display: O(k), where k is the number of stored actions.

CONCLUSION
This project demonstrates how the Stack data structure can be used to
implement Undo and Redo features in a text editor.