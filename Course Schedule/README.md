# Course Schedule 
1)  [Leetcode Task](https://leetcode.com/problems/course-schedule/)
2) Every course from 0 to numCourses - 1 is a vertex and prerequisites are the edges. if we have [a,b] it means b must be taken before a so the edge goes from b to a
3) I chose dfs with 3 states because we need to find a cycle in directed graph. if there is a loop we can never finish those courses. state -1 is unvisited state 0 is visiting right now in stack and state 1 is done and safe. if we step on a 0 again it means we found a cycle

4) ![tracing3.jpg](../photos/tracing3.jpg)
5) first we make adjacency list so every course has its own list and adj.get(b).add(a) adds the edges. then we make state array and fill it with -1. we loop all courses and if state is -1 we start dfs. inside dfs we mark course as 0 meaning visiting then we check all its neighbors. if neighbor is 0 it is on our path so cycle return false. if neighbor is -1 we go deeper in dfs. if neighbor is 1 it is safe we just skip. after checking all we mark course as 1 and return true. in main if any dfs returns false we return false and if all pass we return true
6) Time O(n + p) where n is numCourses and p is prerequisites length we visit every vertex and edge one time
Space O(n + p) because we store adj list and state array and recursion stack can go up to n
7)Code handles cases
numCourses = 2 [ [1,0] ] chain 0 goes to 1 no cycle so we can finish true

numCourses = 2 [ [1,0], [0,1] ] 0 points to 1 and 1 points to 0 cycle so impossible false

numCourses = 3 [ [1,0], [2,1] ] simple chain no loop everything reachable true

numCourses = 3 [ [1,0], [2,1], [0,2] ] hidden cycle 0 to 1 to 2 back to 0 false

numCourses = 2 [ [0,0] ] course requires itself self loop cycle false

numCourses = 4 [] no prerequisites at all everything is safe true
8)  ![leetcode3task(2).png](../photos/leetcode3task(2).png)

   [Video 3](https://drive.google.com/drive/folders/13kaH4MbTqP-roR6-1oXtrd1ktaRowcE_?usp=sharing)
