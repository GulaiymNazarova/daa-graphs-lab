# Number of Islands 
1) [Leetcode Task](https://leetcode.com/problems/number-of-islands/)
2) In this task we need to count every seperate ground in given grid.
Vertices are the chars in grid[m][n] and the edges are found by checking horizontal and vertical neighbors chars if there any '1' then there is edge
3) I have chose dfs because we need to count only one time when we found any ground and with dfs we can check neighbors without counting every ground 
4) ![tracing1.jpg](../photos/tracing1.jpg)
5) There is every possible income and apropriate outcome in code. As you asked I added test for empty grid or all water 
if (grid == null || grid.length == 0) return 0;
also counter counts only one time when it meets '1' other neighbors are checked and marked but not count, because it is counted as one whole ground.Also there is a test for keys when given indexes are in the edge of grid, so when testing, if neighbor's index is gonna be less than 0 or bigger than grid.length then code just returns.
6) Time: O(m·n) The double loop visits each cell once m·n
   Space: O(m·n) worst case (recursion stack) best case can be 1 
8) Code checks neighbors, if there '1' then it assumes that there is edge, and as it is works in dfs code goes deeper in every found edge.
   assume that there is 0 0 0 0
                        0 0 0 0
                        0 0 0 0  code is gonna check every index[i][j], there is no '1', so it will not count and return 0.
   assume that grid is empty
                       null then, if (grid == null || grid.length == 0) return 0;
9) ![leetcode1task.png](../photos/leetcode1task.png)

   [Video 1](https://drive.google.com/drive/folders/1cIUgijEG_OMer0lD94Oi-FaNvHHWeCjP?usp=sharing)
