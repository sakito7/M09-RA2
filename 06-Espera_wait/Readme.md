# 06 - Espera i `wait()` — Preguntes teòriques

## 1. Per què s'atura l'execució al cap d'un temps?

L'execució s'atura perquè es produeix una situació de **bloqueig total**:

- Quan l'esdeveniment s'omple (`placesDisponibles == 0`), qualsevol fil que cridi `ferReserva()` entra al bucle `while (placesDisponibles == 0)` i queda adormit amb `wait()`.
- Com que cada `Assistent` tria a l'atzar si reserva o cancel·la (fins i tot si ja té una reserva feta), arriba un punt en què **tots els 10 fils** inclosos els que tenen les 5 places ocupades, acaben cridant `ferReserva()` amb `placesDisponibles == 0`.
- En aquell moment, tots els fils estan bloquejats esperant un `notifyAll()`, però **no queda cap fil actiu** que pugui cridar `cancelaReserva()` per alliberar una plaça i despertar-los. Per això el programa queda parat indefinidament.

---

## 2. Probabilitats 70%-30% i 30%-70%

### Cas A: 70% `ferReserva` – 30% `cancelaReserva`

**Què passa:**  
Les 5 places s'omplen gairebé a l'instant i el bloqueig (*deadlock*) passa molt més ràpid que amb el 50%-50%. Com que la probabilitat de reservar és molt superior a la de cancel·lar, és molt fàcil que tots els 10 fils acabin al `wait()` en molt poques iteracions (en la prova, després de només 12 línies s'ha quedat completament aturat).

**Porció de codi modificada (`Assistent.java`):**
```java
if (numAleatori < 0.7) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

---

### Cas B: 30% `ferReserva` – 70% `cancelaReserva`

**Què passa:**  
El programa no s'atura tan fàcilment i continua executant-se de manera constant. La major part de les accions són intents de cancel·lar reserves que no existeixen i les places disponibles solen mantenir-se altes (entre 1 i 5). Encara que puntualment arribin a `0` places disponibles, la probabilitat elevada de cancel·lar fa que algun assistent amb reserva alliberi plaça i cridi `notifyAll()` de seguida.

**Porció de codi modificada (`Assistent.java`):**
```java
if (numAleatori < 0.3) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

---

## 3. Per què fa falta la llista i no valdria només amb una variable sencera de reserves?

Perquè una variable sencera només indica **quantes** places estan ocupades o lliures, però no **qui** les ha reservat:

- Sense `List<Assistent>`, a `cancelaReserva(Assistent)` no es podria comprovar si aquell assistent concret realment té una reserva (`assistents.contains(assistent)`).
- Qualsevol assistent que no hagués reservat podria cancel·lar la reserva d'un altre assistent (o fer augmentar `placesDisponibles` sense dret).
- La llista garanteix el control individual de cada assistent i permet validar que només pot cancel·lar qui consta dins de les reserves actives.
