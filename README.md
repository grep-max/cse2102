Maxwell Fetterman 
*all CSE 2102 Labs*
12/17/2026

NOTE: if you don't want zips, use:
```
git clone --filter=blob:none --sparse https://github.com/USER/REPO.git && cd REPO && git sparse-checkout set --no-cone '/*' '!/zips/'
```
They each have their own readme, simple website is la8, and all the zips are in zips/.

All of the CLAs etc. are listed in readme's , so basic commands:
```
cd lab#
cat README.md
[do whatever README says.]
```

	- Every Lab has commands for both running & testing.
	- Most labs have a REPORT.md that explain in plain language or show architecture. README is the source of truth for running/testing.
	- Make sure you're in the right dir, and that you run compile commands 1st.
	- Make sure that if you're on mac you manually specify a node if there is ever a port conflict (Not sure if these labs have that issue but its good to look out for. Everything that asks for a port has a CLA that is usually --port <open port #, i.e. 8088>)

Enjoy! These labs cover a diverse range of topics:
	
	lab1) 
		This project implements a simple hybrid vehicle model in Java using interfaces and a concrete `HybridVehicle` class. It demonstrates:
		
			- gasoline-only vehicle behavior
			- electric-only vehicle behavior
			- combined hybrid calculations
			- validation for invalid numeric inputs
	lab2)
		Pizza Factory

			A Java implementation of the Factory pattern: a `PizzaStore` owns a `PizzaFactory`, which builds Cheese, Greek, Pepperoni, and GlutenFree pizzas. Every pizza goes through `prepare()`, `bake()`, `cut()`, `box()`.
	lab3)
		lab2 with Maven (lab3/README for more details)
	lab4)
		Basic HTTP with Python Flask

		A Flask backend (built on the week05 `http` example) with a new endpoint that
		receives an integer `inINT` and returns its factors as a list.
	lab5)
		REST Publish-Subscribe System

		A Flask REST server (`publisher.py`) that stores subscribers and notifies them when the published subject changes. Notifications are print statements in the server terminal.
	lab6)
		Lab 6: REST endpoints (Spring Boot) <lab6/*.md> REPORT & README
	lab7)
		Thymeleaf Space Quiz (Spring Boot)
	lab8)
		lab8 is '2024_simple_quiz'. It's actually a platformer (it has about a million node.js dependencies lol)
		It's a REACT version of a quiz, but I made the twist that it's also a mini platformer. Falling counts as getting the answer wrong.
