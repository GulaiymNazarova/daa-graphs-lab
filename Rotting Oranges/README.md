# Rotting Oranges 
1) [Link Leetcode Task](https://leetcode.com/problems/rotting-oranges/)
2) Every cell in grid is a vertex. and edges are existing between cells where value is 2 or 1(not 0), edges are only horizontal and vertical. thats why diogonals not count.
3) Multi-source BFS. the task asks gor layer-counting, not every cell-counting. also i guess we might have more than one rotten orange in the beginning so with this way we can count minutes correctly.
4) ![tracing2_1.jpg](../photos/tracing2_1.jpg)
   ![tracing2_2.jpg](../photos/tracing2_2.jpg)
5) algorithm returns the minimum minutes until all reachable fresh oranges are rotten and -1 if any fresh orange is unreachable
   First we create Queue for rotten oranges then loop in loop to check every cell if it is 2 then add it ti q if 1 count in fresh, then after loop we check if there is no fresh to rotten we return 0. Initialize minutes(layers) and create array so it will be convienient to check neighbors in the future kinda frame that we will use later. loop that brakes when we ran out of fresh ones. inside initialize size as q's. loop with size of rotten oranges , inside array for current checking cells which gets and deletes from q , r is first element of current wonking on cells array, c first element . then again for with : exact place where we use frame with array dir we virk exac 4 times for all neighbors inside initialize new intigers where we add r index + dirs indexes, then check moment for cells with not all neighbors with continue also for case when its not equal to 1. change cell value to 2 then decrease fresh one each time for one and most important add new cell to rotten array q so later in next layer we will work with that cell. AFTER 2 loops add +1 minute each time. and last most important if freshs remains then unreachable and return -1
6) Time O(n*m) there is 2 loops inside another but still n*m  bc 2 loops are independent from each other so they are count as 2 loop * loop it still be n*m
 Space for worst case n*m
7) Code is written for most cases like when not reachable cells
   0 2 1 0 1
   1 2 0 0 1
   1 1 1 0 1
   0 1 0 1 1      here some neighbor of 1 in right sides are not only 0 but still unreachable     *-1* return fresh == 0 ? minutes : -1;

   2 0            here nothing to infect so ends in minute 0                                      *0* if (fresh == 0) return 0;

   1 1 1
   0 1 0
   1 0 0          here is no 2 so unreachable                                                      *-1*

8) ![leetcode2task.png](../photos/leetcode2task.png)

9)  [Video 2](https://drive.google.com/drive/folders/1-C5Ex6vBLr8cqEpiWSrsz_m-rn66sw_O?usp=sharing)  
