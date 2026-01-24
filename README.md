# Java Swing ActionListener Implementation Patterns

This project demonstrates five different ways to handle button click events in Java Swing. Each folder contains an `AdditionSwing.java` file that implements a simple "Addition of Two Numbers" application, but with a different approach to the `ActionListener`.

## Folder Explanations

### 1. Annoymous Inner Class
**Concept:**  
This approach uses an **Anonymous Inner Class** to define the listener logic directly where it is registered.
- **How it works:** You create an instance of `ActionListener` on the fly without giving it a class name.
- **Pros:** Quick for short, one-time use logic.
- **Cons:** Can make the code inside `main` look cluttered if the logic is long.

### 2. Explicit class
**Concept:**  
This approach uses a separate, **Explicit Class** (`AdditionListener.java`) that implements `ActionListener`.
- **How it works:** The listener logic is completely separated into its own file. The main class passes the necessary components (text fields, labels) to this listener constructor.
- **Pros:** Keeps the codes clean and separates the UI layout from the logic (Good encapsulation).
- **Cons:** Requires more boilerplate code (constructors, passing variables).

### 3. Enclosing class
**Concept:**  
This approach uses a **Member Inner Class** named `AdditionHandler` defined inside the main `AdditionSwing` class.
- **How it works:** A named class is created inside the main class to implement `ActionListener`. `AdditionSwing` creates an instance of this inner class to handle the button click.
- **Pros:** The inner class can easily access private members of the outer class (like text fields) without passing them in the constructor.
- **Cons:** Still adds some verbosity compared to modern approaches.

### 4. Lambda
**Concept:**  
This approach uses a **Lambda Expression** (introduced in Java 8).
- **How it works:** Instead of writing a full class or method, you provide a compact block of code `e -> { ... }` that implementation the `actionPerformed` method.
- **Pros:** Extremely concise and readable. Removes boilerplate code.
- **Cons:** Only works for interfaces with a single abstract method (Functional Interfaces).

### 5. Method Handle
**Concept:**  
This approach uses a **Method Reference** (also known as Method Handle notation `::`).
- **How it works:** You define a separate static method `handleAddition(ActionEvent e)` and refer to it directly using `AdditionSwing::handleAddition`.
- **Pros:** Very clean. You can give your handler a descriptive name, making the code self-documenting.
- **Cons:** Requires the handler method to match the listener method signature exactly.

---
**Summary:**
- For modern Java, **Lambda** and **Method Reference** are preferred for their simplicity.
- **Anonymous Inner Class** is common in older code.
- **Explicit Class** is good for complex logic that needs to be reused or unit tested separately.
