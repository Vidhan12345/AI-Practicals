% ---------- FAMILY TREE KNOWLEDGE BASE ----------  
% Facts: gender  
male(john).            
male(jack).           
female(marry).         
female(jemmy). 

% Facts: marriage 
married(john, marry).  

% Facts: parent relationships  
parent(john, jack).  
parent(marry, jack).
parent(john, jemmy).  
parent(marry, jemmy).  

% ---------- RULES ----------  
father(X, Y) :- male(X), parent(X, Y).  
mother(X, Y) :- female(X), parent(X, Y).  
sibling(X, Y) :- parent(Z, X), parent(Z, Y), X \= Y.  
brother(X, Y) :- male(X), sibling(X, Y).  
sister(X, Y) :- female(X), sibling(X, Y).