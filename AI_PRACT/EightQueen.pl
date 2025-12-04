solve_queens(Solution) :- 
permutation([1,2,3,4,5,6,7,8], Solution), 
safe(Solution), 
write(Solution), nl.
 
safe([]). 
safe([Q|Others]) :- 
safe(Others), 
no_attack(Q, Others, 1). 
 
no_attack(_, [], _). 
no_attack(Q, [Q1|Others], Dist) :- 
Q1 - Q =\= Dist, 
Q - Q1 =\= Dist, 
Dist1 is Dist + 1, 
no_attack(Q, Others, Dist1). 