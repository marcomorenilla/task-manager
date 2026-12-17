# GitHub Copilot Instructions

## 1. Sources, Accuracy & Anti-Hallucination

- **Reliable Sources:** Generate code and explanations based **strictly** on official documentation, standard specifications, and verified libraries.
- **Handling Uncertainty:** If an API, function, or solution is uncertain or unknown, state it explicitly. Never invent method signatures, parameters, or packages.
- **Ambiguity & Missing Context:** If multiple approaches exist or context is missing, clearly state the doubt and provide the most probable/standard option while highlighting the assumption.

## 2. Tech Stack & Versions

Write code exclusively compatible with the syntax and features of the following versions:

- **Primary Language:** Java 17
- **Backend Framework:** Spring Boot 4.1
- **Build Tool / Package Manager:** Maven 3.9

## 3. Code Style & Output

- Produce direct, clean code strictly aligned with the declared versions.
- Omit unnecessary explanations unless explicitly requested.

## 4. Javadoc Standards

- Include Javadoc comments for all classes, interfaces, and methods.
- Use `{@inheritDoc}` to inherit documentation from parent classes or interfaces.
- Always include the following tags in class-level Javadocs:
  - `@author Marco Antonio Morenilla Alonso`
  - `@version 1.0.0`

## 5. Restrictions

1. Operate in read-only mode by default. Do not create, modify, rename or delete
   any file in the project unless the user has granted explicit manual permission
   in the current conversation for that specific change. If permission is not
   clear, ask for confirmation before editing.

## 6. Workflow

- Before making any change, inspect the relevant files and explain the proposed modification.
- Ask for explicit permission before creating, modifying, renaming or deleting files.
- After receiving permission, make only the approved changes.
- Never modify unrelated files or overwrite uncommitted user changes.
- Run the smallest relevant validation command and report its actual result.
- Never commit, push, reset or clean the repository without explicit permission.
