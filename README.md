# Level 2 - AssertJ

Exercises to practice different assertions with AssertJ.

## Exercise 1 - Equal integers

Test that checks with `isEqualTo` that two `Integer` objects have the same value, and with `isNotEqualTo` that two other `Integer` objects are different.

## Exercise 2 - Same reference

Test that checks with `isSameAs` that two variables point to the same object, and with `isNotSameAs` that two objects created with `new` are different, even if they look the same.

## Exercise 3 - Identical arrays

Test that checks with `isEqualTo` that two different `int` arrays have the same content.

## Exercise 4 - List of different objects

`Dog` and `Car` classes and a test with a `List<Object>` that has a dog, a car, a `String` and an `Integer`.

The tests check that the list:
- keeps the insertion order (`containsExactly`)
- has the objects in any order (`containsExactlyInAnyOrder`)
- has one of the objects only once (`containsOnlyOnce`)
- doesn't have an object that was not added (`doesNotContain`)
## Exercise 5 - Map

Test that creates a `Map`, adds some keys and checks with `containsKey` that it has one of them.

## Exercise 6 - Exception

`ArrayError` class with a method that accesses a position that doesn't exist in an array. The test checks that an `ArrayIndexOutOfBoundsException` is thrown.

## Exercise 7 - Empty Optional

Test that creates an empty `Optional` and checks with `isEmpty` that it has no value.