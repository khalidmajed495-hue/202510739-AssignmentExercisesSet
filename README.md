# Assignment Exercises Set 2 – Java

This project contains answers to all 50 questions in the assignment.

## Project structure
- `Theory_Answers.md`: Questions 1–8 and 35–40.
- `Q09_...java` through `Q34_...java`: loop exercises.
- `Q41_...java` through `Q50_...java`: classes and objects exercises.

## Requirements
- Install a Java JDK (JDK 17 or newer is suitable).
- Use VS Code with the Java extensions, or another Java IDE.
- Each `.java` file contains one public class. The public class name matches the filename.

## Compile and run a program
Open a terminal in this folder. For example, to run Question 9:

```bash
javac Q09_Print1To10.java
java Q09_Print1To10
```

For another question, replace the filename and class name with the matching name.
For programs that ask for input, type the requested value and press Enter.

## Upload this project to GitHub

### 1. Create a GitHub repository
1. Sign in at https://github.com.
2. Click **New repository**.
3. Enter the repository name: `AssignmentExercisesSet2`.
4. Choose **Public** or **Private**, as your instructor requires.
5. Click **Create repository**. Do not add a README on GitHub because this folder already has one.

### 2. Upload using GitHub website (easiest)
1. Extract `AssignmentExercisesSet2.zip` on your computer.
2. Open your new GitHub repository.
3. Click **Add file** → **Upload files**.
4. Open the extracted `AssignmentExercisesSet2` folder and select all its contents (files and folders), then drag them into the upload area.
5. Wait for the upload to finish.
6. In **Commit changes**, write: `Add Assignment Exercises Set 2 solutions`.
7. Click **Commit changes**.

### 3. Or upload using Git in VS Code / Terminal
Open a terminal inside the extracted project folder and run:

```bash
git init
git add .
git commit -m "Add Assignment Exercises Set 2 solutions"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/AssignmentExercisesSet2.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username and use the repository URL shown by GitHub.
If Git says that `origin` already exists, use:
```bash
git remote set-url origin https://github.com/YOUR-USERNAME/AssignmentExercisesSet2.git
```

## Important
- Run and test the programs before submitting.
- Do not upload `.class` files; upload the `.java` source files and `README.md`.
- If your instructor requires screenshots or a specific repository visibility, follow those instructions.
