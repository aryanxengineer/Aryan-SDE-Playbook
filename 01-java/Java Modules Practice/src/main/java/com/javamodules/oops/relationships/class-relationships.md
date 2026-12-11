# Association, aggregation, composition

### Association
> Association represents a relationships where two classes are connected, but both objects can exist independently.

**For example**
- Doctor <-> Patient
- Customer <-> Store
- Player <-> Team

```java
class Teacher {
    String name;
}

class Student {
    String name;
}
```

### Aggregation
> Aggregation is a Has-A relatationship where child object can exist independently from the parent object.

**For example**
- Department <-> Professor
- Library <-> Books
- Teams <-> Players
- Company <-> Employees

```java
class Professor {

    String name;

    Professor(String name) {
        this.name = name;
    }
}

class Department {

    List<Professor> professors;

    Department(List<Professor> professors) {
        this.professors = professors;
    }
}
```

### Composition
> Composition is a strong Has-A relationship where the child object's lifecycle depends on the parent object.

**For example**
- House <-> Room
- Human <-> Heart
- Car <-> Engine

```java
class Room {

    String type;

    Room(String type) {
        this.type = type;
    }
}

class House {

    private Room room;

    House() {
        room = new Room("Bedroom");
    }
}
```

## Association vs Aggregation vs Composition

| Feature              | Association | Aggregation | Composition |
| -------------------- | ----------- | ---------- | ----------- |
| Relationship         | Uses-A      | Has-A      | Strong Has-A |
| Ownership            | No          | Weak       | Strong |
| Child Independent?   | Yes         | Yes        | No |
| Lifecycle Dependency | No          | No         | Yes |
| Strength             | Weak        | Medium     | Strong |
