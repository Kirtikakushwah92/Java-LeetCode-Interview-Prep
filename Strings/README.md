# Java String Problems

This folder contains LeetCode String
coding problems solved using Java.

## Problems

1. Reverse String
2. Valid Palindrome
3. Stone Removal Game - 3360
4. Valid Anagram - 242
5. Reverse Vowels of a String - 345
6. First Unique Character in a String - 387
7. Isomorphic Strings - 205
Approach:
Use two arrays of size 256 to store character mappings.
Initialize both arrays with -1 to indicate unmapped characters.
Traverse both strings using a loop.
Check mappings in both directions.
If any mapping conflicts, return false; otherwise, return true.