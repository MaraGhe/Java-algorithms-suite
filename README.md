# Java algorithms suite

Author: Gheorghe Mara, Politehnica University of Bucharest

This project implements various algorithms, using Greedy, Divide and Conquer, and Dynamic Programming strategies, as well as graph traversal.

## Source Files

The implementation can be found in the `src/` directory:
*   `Badgpt.java`
*   `Nostory.java`
*   `Regele.java`
*   `Walsh.java`
*   `P1.java`
*   `P2.java`

---

## 1. Nostory - Greedy Technique

### Problem Description
Calculate a maximum score based on two lists of $N$ distinct numbers, $A$ and $B$. The score is the sum of the maximums of each pair $(A_i, B_i)$. You may swap elements between lists or within the same list to maximize this sum.
*   **Subtask 1**: Unlimited number of moves allowed.
*   **Subtask 2**: At most $K$ moves allowed.

### Implementation Details
In this problem, it is not necessary to actually perform the moves; we can just assume the best possible move was made—a large number was moved in place of a small number. A vector is used that combines the numbers from A and B in descending order.

*   **For an unlimited number of moves**, the result is simply the sum of the largest $n$ numbers from both sequences.
*   **For a limited number of moves**, the positions in sequence A or B are also stored for each number in the vector. Visited positions are marked in a "visited" vector. A move occurs when two large numbers are one under the other, only if there are moves available. Otherwise, that number is skipped.

**Complexity:**
*   **Time Complexity:**
    *   Vector sorting complexity = $O(n \log n)$
    *   For loop complexity = $O(n)$
    *   **Total Complexity = $O(n \log n)$**
*   **Space Complexity = $O(n)$**

**Date de intrare (nostory.in)**:
First line: $T$ (the subtask being solved). Second line: $N$ (for subtask 1) or $N$ and $K$ (for subtask 2). Lines 3 and 4: The two lists $A$ and $B$.

**Date de iesire (nostory.out)**:
The maximum score that can be obtained.

---

## 2. Walsh - Divide et Impera Technique

### Problem Description
Walsh tables are $N \times N$ square matrices where $N$ is a power of 2. They are generated recursively: $W_1 = [0]$ and $W_{2n}$ is composed of $W_n$ in the upper-left, upper-right, and lower-left quadrants, while the lower-right quadrant contains the negated elements of $W_n$. The goal is to find the value at a specific row $x$ and column $y$ for $K$ given pairs.

### Implementation Details
At each recursive step, the Walsh matrix is divided into four quadrants. Se determina cadranul in care se regasesc coordonatele (x, y) si se aplica functia pe acel cadran. The recursion stops when the matrix size is 2. A variable with the value $1$ or $-1$ is also transmitted, which stores whether the current quadrant represents a matrix that was inverted ($-1$) or not ($1$).

**Complexity:**
*   At each step, $n$ is divided by 2 => **Time Complexity = $O(\log n)$**
*   The matrix is not actually created => **Space Complexity = $O(1)$**

**Date de intrare (walsh.in)**:
First line: Dimension $N$. Second line: Number of pairs $K$. Following $K$ lines: Pairs $(x, y)$.

**Date de iesire (walsh.out)**:
$K$ lines, each containing the value at the requested coordinates.

---

## 3. Badgpt - Dynamic Programming Technique

### Problem Description
An original string containing 'm' and 'w' is converted to an image where 'm' appears as 'nn' and 'w' as 'uu'. Given a compressed string representation (e.g., `l1n1l2n2...` where letter $l_i$ appears $n_i$ times), find the number of distinct original strings that could have produced this output, modulo $10^9 + 7$.

### Implementation Details
In the `dp[]` vector, the total number of possibilities for the first $i$ compressed groups of 'n' or 'u' is stored. Thus, $dp[i] = dp[i-1] \times pos$, where $pos$ = the number of possible combinations for the compressed group at step $i$.
**Time and Space Complexity = $O(n)$**, where $n$ is the number of compressed groups of 'u/n' in the file.

Assume a group of $n$ 'u/n' letters produces $pos(n)$ possible combinations. For one more letter, there are 2 options:
*   The letter remains 'u/n', so $pos(n+1) = pos(n)$
*   The letter combines with an existing 'u/n' and forms 'w/m', so $pos(n+1) = pos(n-1)$

Therefore, $pos(n+1) = pos(n) + pos(n-1) =$ the $(n+1)$-th number in the Fibonacci sequence. To quickly calculate this number, matrix exponentiation is used.

**Complexity:**
*   **Space Complexity = $O(1)$**
*   `dpFiboMatrix` filling complexity = $O(\log x)$, where $x$ is the maximum power to which `baseMatrix` can be raised.
*   But `dpFiboMatrix` has a maximum of 65 matrices => **Time Complexity = $O(1)$**
*   **Total Space Complexity = $O(n)$**
*   **Total Time Complexity = $O(n)$**

**Date de intrare (badgpt.in)**:
A single line containing the compressed string.

**Date de iesire (badgpt.out)**:
The number of distinct possible original strings, modulo $10^9 + 7$.

---

## 4. Regele - Divide et Impera Technique

### Problem Description
In a kingdom with $N$ cities on a line, a city is commercially active if its two trading routes are active. A route between two cities is active if merchants equal to the distance between them are allocated. Given $M$ merchants, find the maximum $X$ such that any choice of $X$ cities can be made active.

### Implementation Details
We call the cost of a city the number of merchants needed to activate it. Two descending vectors are created with the costs of cities at odd and even positions, respectively. The ascending vector `costPerCities` stores the minimum number of merchants to activate any number of cities from 0 to $n/2 + 1$. Using binary search, the position of the largest cost smaller than the number of available merchants is found.

**Complexity:**
*   **Space Complexity = $O(n)$**
*   **Time Complexity:**
    *   Filling the `cities`, `distancesEven`, `distancesOdd` vectors -> $O(n)$
    *   Filling `fillCostsArray` -> $O(n^2)$
    *   Binary search in `findPositionDivEtImp` -> $O(\log n)$
    *   **Total Time Complexity = $O(n^2)$**

**Date de intrare (regele.in)**:
First line: Number of cities $N$. Second line: $N$ sorted coordinates. Third line: Number of questions $Q$. Following $Q$ lines: Number of merchants $M$.

**Date de iesire (regele.out)**:
$Q$ lines, each containing the maximum $X$ for that query.

---

## P1 - BFS Inversion

### Problem Description
Given a vector $v$ of $N$ integers representing distances, construct an undirected graph with $N$ nodes such that a Breadth-First Search (BFS) starting from node 1 results in the distance vector $v$.

### Implementation Details
For a graph to be valid, it must not have more than one root and distances must increase sequentially (if distance $X$ exists, $X-1$ must exist). The algorithm sorts node-distance associations and creates edges level by level. If distance gaps are found, it returns -1.

**Complexity ($n$ = number of elements):**
*   **Time Complexity = $O(n)$** 
*   **Space Complexity = $O(n)$**

**Date de intrare (p1.in)**:
First line: Integer $N$. Second line: $N$ integers representing the desired distances.

**Date de iesire (p1.out)**:
First line: Number of edges $M$, or -1 if no such graph exists. Following $M$ lines: Pairs of integers representing the edges.

---

## P2 - Matrix Area

### Problem Description
Given an $N \times M$ matrix of integers, find the area of the largest connected zone of cells where the difference between the maximum and minimum value in that zone is at most $K$.

### Implementation Details
The algorithm uses BFS to find optimal areas. BFS is applied starting from each cell to explore neighbors that maintain the value range condition $[min, max]$ where $max - min \le K$.

**Complexity:**
*   **Time Complexity = $O(N \times M^2)$**
*   **Space Complexity = $O(N \times M)$**

**Date de intrare (p2.in)**:
First line: $N, M, K$. Following $N$ lines: $M$ integers representing cell values.

**Date de iesire (p2.out)**:
The maximum area found.