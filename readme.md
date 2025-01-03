# 2.4 Career Connections: Designing a Dynamic Array for RoboX

## Overview
Imagine you're a developer at a cutting-edge robotics company called RoboX, where you’re working on the next generation 
of autonomous drones. These drones collect vast amounts of sensor data as they fly, from wind speed to GPS coordinates, 
and you need to store all this data in real-time. The problem? The standard libraries aren't optimized for the drone's 
limited onboard memory, and resizing operations are too slow, causing the drones to lag. Your mission is critical: you 
need to create a custom dynamic array from scratch that can efficiently handle the data streams without slowing down the
drone’s processing power. The success of the entire project, and the future of RoboX, hinges on your ability to design 
an array that’s fast, lightweight, and can grow on the fly—just like your drones.

## Your Task
You’ve been provided with this starter repository to begin your project. This repo includes an interface that outlines 
the essential features your dynamic array class must implement. Additionally, it contains test files that will help you 
verify the functionality and correctness of your code before it can be integrated into the drones' systems.

As you know, an array is a fundamental data structure with a fixed capacity once defined. In this assignment, your 
challenge is to build a "dynamic array" that can automatically resize itself as elements are added or removed. Although 
we’re creating our own dynamic structure, the underlying foundation of this dynamic array must be a simple array. **You 
are NOT allowed to use an ArrayList or any other data structure as the underlying storage.**

## Instructions

- accept the assignment through GitHub classroom
- take a look at the `DynamicArray` interface and read through the documentation
- this file is located at `src/main/java/edu/ensign/cs335/assignment4/dynarray/DynamicArray.java`
  - **note: do NOT change this class!**
- open `DynamicArrayImpl` and complete the code anywhere there is a `TODO` comment
  - this file is located at `src/main/java/edu/ensign/cs335/assignment4/dynarray/DynamicArrayImpl.java`
- check your work by running mvn test
- submit your finished work to GitHub