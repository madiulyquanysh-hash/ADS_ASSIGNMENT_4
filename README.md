# ASSIGNMENT 4

---

## *Task 1: Depth First Search (DFS) Trace*

####

Source Node: A
Adjacency Lists: A: C B D; B: A C E G; C: A B D; D: C A; E: G F B; F: G E; G: F B

* Visit A: Mark A as visited.   
* Visit C: First unvisited neighbor of A.   
* Visit D: First unvisited neighbor of C (A is visited, so move to D).   
* Backtrack from D: Neighbors of D (C, A) are already visited.   
* Backtrack to C: Next neighbor of C is B.
* Visit B: Mark B as visited.   
* Visit E: First unvisited neighbor of B (A and C are visited).   
* Visit G: First unvisited neighbor of E.   
* Visit F: First unvisited neighbor of G.   
* Termination: All nodes reachable from A are marked.

DFS Visit Order: A, C, D, B, E, G, F

###

---

## *Task 2: Breadth First Search (BFS)*

####

TraceSource Node: A   

* Step 1: Dequeue A. Enqueue neighbors of A: C, B, D. Mark them as visited.   
* Step 2: Dequeue C. Neighbors (A, B, D) are already visited or in queue.   
* Step 3: Dequeue B. Neighbors A and C are visited. Enqueue unvisited neighbors: E, G.   
* Step 4: Dequeue D. Neighbors (C, A) are visited.   
* Step 5: Dequeue E. Enqueue unvisited neighbor: F.   
* Step 6: Dequeue G. All neighbors (F, B) are already visited or in queue.   
* Step 7: Dequeue F. All neighbors visited.   

BFS Visit Order: A, C, B, D, E, G, F

###

---

## *Task 3: Implementation Comparison*

####

The Java implementation in GraphAlgorithms.java follows the adjacency lists provided.

* DFS output: Matches the manual trace (A, C, D, B, E, G, F).
* BFS output: Matches the manual trace (A, C, B, D, E, G, F).

###

---

####

## *Task 4: Shortest Path (Edinburgh to Dundee)*

Route Analysis using Dijkstra's Logic:  

* Edinburgh to Perth (Direct): Distance = 100   
* Edinburgh to Stirling: Distance = 50   
* Stirling to Perth: Distance = 40   
* Perth to Dundee: Distance = 60   

*Path Comparisons:*

* Path 1: Edinburgh -> Perth -> Dundee = 100 + 60 = 160   
* Path 2: Edinburgh -> Stirling -> Perth -> Dundee = 50 + 40 + 60 = 150   
* Path 3: Edinburgh -> Glasgow -> Stirling -> Perth -> Dundee = 70 + 50 + 40 + 60 = 220   

*Conclusion:*

The shortest path is Edinburgh -> Stirling -> Perth -> Dundee with a total distance of 150.   

###

---

## *Task 5: Dijkstra Implementation*

####

The implementation is provided in DijkstraTask.java using a Priority Queue to efficiently find the minimum distance at each step. The program output confirms the shortest distance of 150 to Dundee.
