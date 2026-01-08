# Designing-Custom-Random-PRNG-Algorithm-Using-Java-Custom PRNG Algorithm in Java

This project implements a custom pseudo-random number generator
without using java.util.Random.

Features:
- Custom seed-based PRNG
- Static methods only
- Method overloading
- Generates int, double, float, and mixed values
- Mathematical explanation included

Core Formula:
s(n+1) = (s(n) << 13) ^ s(n)
s(n+1) = (s(n+1) * 1103515245 + 12345) mod 2^31

Usage:
Call methods using:
CustomPRNG.randomInt()
CustomPRNG.randomDouble()
CustomPRNG.randomFloat()
CustomPRNG.randomMixed()
