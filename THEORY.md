## Using super: Calling the base class constructor and methods

### 1. Using super to call base class methods

When you create a subclass, you sometimes need to access fields or methods of the base class, especially if you've overridden or shadowed them in the subclass. Java has a special keyword for this—super.

To put it another way, super is like asking "Mom, help!" when you want to explicitly access something defined in the parent class in a subclass.

Imagine you have an Animal class with an eat() method that simply prints "Animal eats." But in the Cat class, you want the cat to first do something special (like meow), and then still perform the standard "animal eats" function. This is where super.eat() comes in handy.

When you override a method in a subclass but still want to call the base class's implementation of that method within it, use **super**.**methodName()**.

#### Example: Extending Behavior

```java
class Animal {
    void eat() {
    System.out.println("Animal is eating");
    }
}

class Cat extends Animal {
    @Override
    void eat() {
    System.out.println("The cat is sniffing the food...");
    super.eat(); // call the eat() method from Animal
    System.out.println("The cat is purring contentedly");
    }
}
```

**How does it work?**

- When **eat()** is called on an object of type **Cat**, the code in **Cat.eat()**, i.e., the native method, is executed first. - Within this method, we explicitly call **super**.**eat()**, which is the implementation from the parent class **Animal**.
- This allows us to add additional behavior without forgetting the "parent" behavior.

#### Practice: Using in an Application

Let's say our sample application has a base class **Animal** and subclasses **Dog** and **Cat**. We want feeding an animal to perform both general actions (such as increasing satiety) and animal-specific actions.

```java
class Animal {
    int satiety = 0;

    void eat() {
    satiety += 10;
    System.out.println("Animal is eating. Satiety: " + satiety);
    }
}

class Dog extends Animal {
    @Override
    void eat() {
    System.out.println("The dog wags its tail before eating");
    super.eat();
    }
}
```

Now, if you call **dog.eat()**, you'll see both messages, and **satiety** will increase correctly.

### 2. Using super to access base class fields

If you declare a field with the same name in a subclass as in a parent class, it "shadows" the parent's field. Sometimes you need to access the original field from the base class—that's what **super**.**fieldName** is for.

#### Example: Field Shadowing

```java
class Animal {
    String name = "Animal";
}

class Cat extends Animal {
    String name = "Cat";

    void printNames() {
    System.out.println("Name from Cat: " + name);
    System.out.println("Name from Animal: " + super.name);
    }
}
```

Calling **new Cat().printNames();** will print:

```java
Name from Cat: Cat
Name from Animal: Animal
```

In real-world practice, shadowing fields is not recommended unless absolutely necessary, but it's worth knowing about.

### 3. Calling a base class constructor via super(...)

#### How are objects created in a hierarchy?

When you create a subclass object, the base class constructor is called first, and then the subclass constructor. This is necessary to ensure that all fields are initialized correctly, since the subclass "inherits" some of its state from the parent.

#### Explicitly Calling the Base Class Constructor

If the base class has a parameterless constructor, everything is simple: Java will call it automatically before executing the subclass constructor. But if the parent doesn't have a parameterless constructor, you must explicitly call the appropriate constructor using super(...).

Example:**

```java
class Animal {
    String name;

Animal(String name) {
    this.name = name;
    System.out.println("Animal created: " + name);
    }
}

class Cat extends Animal {
    Cat(String name) {
    super(name); // Required! No parameterless Animal() constructor
    System.out.println("Cat created: " + name);
    }
}
```

Calling **new Cat**(**"Murka"**) prints:

```java
Animal created: Murka
Cat created: Murka
```

**Important:** Calling the parent's constructor via **super**(...) must be the **first line** of the subclass constructor. If you try to write something before this call, the compiler will be unhappy and remind you.

**If not called explicitly?**

If the parent only has a parameterized constructor, and you don't call it explicitly via **super**(...), the compiler will return an error: **"constructor Animal in class Animal cannot be applied to given types"**.

### 4. Useful nuances

#### When to use **super**?

**To extend, not replace, behavior.**

Sometimes you don't want to completely replace a method's behavior, but just "extend" it. For example, adding something before or after the parent's logic. In such cases, use **super**.**methodname()** in the body of the overridden method.

**To initialize inherited fields.**

If the parent has fields that require initialization (for example, the animal's name), be sure to call the parent's constructor with the required parameters via **super**(...).

**To access hidden fields/methods.**

If for some reason you've "shadowed" a parent's field or method and still need to access it, use **super**.**fieldname** or **super**.**methodname()**.

#### Limitations and features of using super

- Calling a parent's constructor with **super**(...) **can only be done in the constructor** and only as the **first line**.
- You cannot call a parent's constructor outside a subclass's constructor.
- If you don't explicitly call **super**(...), Java will attempt to call the parent's parameterless constructor (if any).
- The **super** keyword cannot be used in static methods—only in non-static (instance) methods and constructors.
- If a parent's method or field is **private**, then **super** won't help: private members cannot be accessed.

### 5. Examples to reinforce this

#### Example 1. Extending a method using super

```java
class Animal {
    void makeSound() {
    System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
    super.makeSound(); // first, perform the standard action
    System.out.println("The dog barks: Woof-woof!");
    }
}
```

#### Example 2. Calling the base class constructor

```java
class Vehicle {
    String brand;
    
    Vehicle(String brand) {
    this.brand = brand;
    System.out.println("Vehicle: " + brand);
    }
}

class Car extends Vehicle {
    int year;
    
    Car(String brand, int year) {
    super(brand); // call the parent constructor
    this.year = year;
    System.out.println("Car " + brand + ", year: " + year);
    }
}
```

```java
Car car = new Car("Toyota", 2023);
// Output:
// Vehicle: Toyota
// Toyota car, year: 2023
```

#### Example 3. Classic mistake: forgot to call super(...)

```java
class Animal {
    String name;
    
    Animal(String name) {
    this.name = name;
    }
}

class Cat extends Animal {
    Cat() {
    // super(); // Error! There is no Animal() constructor without parameters
    // You must explicitly call super(name)
    super("Nameless cat");
    }
}
```

### 6. Common Errors When Working with Super

**Error #1: Calling super(...) not on the first line of a constructor.**

Java strictly requires that calling the parent's constructor via super(...) be the first line of a subclass's constructor. If you try to do anything before this call (for example, print a message), the compiler will generate an error.

**Error #2: No suitable constructor in the parent.**

If the base class doesn't have a parameterless constructor, and you haven't called another constructor via super(...), the compiler won't be able to generate a default call and will report an error.

**Error #3: Attempting to access private members of the parent via super.**

The super keyword doesn't magically grant access to the parent's private fields or methods. If something is declared as **private**, it remains inaccessible to the subclass.

**Error #4: Shadowing Fields and Methods Without Understanding**

If you declare a field or method in a subclass with the same name as the parent and forget about it, unexpected results may occur. Always remember that in this case, the parent member can only be accessed through **super**.

**Error #5: Using **super** in a Static Method**

You can't use **super** in static methods because they don't belong to a specific object.
