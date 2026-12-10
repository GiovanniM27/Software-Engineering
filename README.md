# Computation Description

The computation for this project will be **finding all positive factors of a given integer**.  
The system will take a single positive integer as input and determine every number that divides it evenly. 

For example, inputting the number "6" would result in the code outputting the numbers "1, 2, 3, 6", which are the factors of 6.

## System Architecture Diagram

![System Diagram](SystemDiagram.png)







Multithreading Design

The multithreaded NetworkAPI implementation uses a fixed thread pool
with a maximum of 4 worker threads.

A fixed-size pool was chosen to prevent unbounded thread creation and
to provide predictable resource usage. Four threads are sufficient to
demonstrate concurrency while avoiding unnecessary overhead for the
small computations performed by this application.