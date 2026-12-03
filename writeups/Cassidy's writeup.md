What changed from the spec, and why?
- We added order cancelation because we needed a way to remove orders.
- Added a full window view so that we had more details in the render.

What does “separation of concerns” mean to you after this project?
- Separation of concerns now means having a structure plan for each member in order to allocate tasks efficiently.
- It allows multiple members of a group to work/ code together without interfering with each other, which allows for effective progress.

Where did keeping the model and view apart pay off?
- Allowed us to work on different parts of the project/ code at the same time without interfering. 
- Additionally, it helped us easily find any inconsistencies between the model and view. We were able to efficiently find if
  the model was correct and the error was in the model and vice versa.
  
What did adding your D4 feature reveal about your design — and what would you draw differently if you started over?
- By adding the createOrder method in the DriveThruSystem class, it revealed that our design lacked an effective way to iterate through the list. we would have implemented this part
  at the beginning if we were to start over.
- By adding the cancel method, it revealed that we had no other way of removing a car. Although it was not necessary to remove a car, we would still probably implement this at the beginning if we were to start over.

Where did MVC feel like overhead, and how did you handle it?
- The MVC felt like overhead when we had to implement the cancel method. Specifically, it required us to
  modify the DriveThruView, DriveThruQueue, DriveThruSystem, and all of their tests classes as well.
  
How did your approach to using GenAI shift across all three projects? (Draw on your GenAI notes from each deliverable.)
- Project 1 I only used GenAI to check if everything met exceeds.
- Project 2: I used it to generate thorough edge case tests, explain to me how to implement specific concepts that we wanted to implement to our project, and checked if everything met exceeds.
- Project 3: I used it for design inspiration, edge case tests, implementation of new concepts, and checking if everything met exceeds.
