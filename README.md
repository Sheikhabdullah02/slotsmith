# Slotsmith: a class booking system in Java

A Java booking system for a leisure centre, used from the terminal. Members book weekend classes, change or cancel them, and leave a rating after they attend.

![Booking a yoga class, then being refused the same class twice](booking.png)

## What it does

- Four places per class, and it refuses a fifth person or a double booking.
- Changing a class frees the old place and takes the new one.
- Members can only change their own bookings.
- Two monthly reports: attendance with ratings, and which exercise earned the most.

## Run it

You need Java 17 or newer and Maven.

```bash
mvn package
```

```bash
java -cp target/classes slotsmith.Main
```

Try member `M001`. The members and classes are sample data.

## Tests

`mvn test` runs seven tests of the booking rules. One covers a bug I fixed: typing `m001` instead of `M001` used to get past the double-booking check.

## Also here

[**Mixtapestry**](mixtapestry/): another Java app for the terminal, for building and reordering playlists.

## Limits

Bookings are kept in memory and disappear when you close it. There are no passwords, so anyone who knows a member number can use it.
