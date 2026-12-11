# Exercici `wait`

## 1. Per què s'atura l'execució al cap d'un temps?

Els assistents poden quedar esperant quan ja no queden places. Si tots queden dins de `wait()`, cap no pot cancel·lar una reserva i el programa sembla aturat.

## 2. Què passaria amb altres probabilitats?

Hi haurà més reserves i les places s'ompliran més sovint.
Hi haurà més intents de cancel·lació i normalment quedaran més places lliures.

## 3. Per què cal la llista?

Amb un enter només sabem quantes places queden. La llista serveix per saber qui ha reservat i comprovar que només cancel·li qui té una reserva.
