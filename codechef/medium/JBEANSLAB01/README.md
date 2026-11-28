# JBEANSLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Persist and Inspect a JavaBean - Lab

A student-management application uses a JavaBean named `StudentBean` to store student information.

Complete the provided project so that a `StudentBean` object can be:

- Created and initialized.
- Saved to a file using Java serialization.
- Restored from the serialized file.
- Inspected at runtime using JavaBean introspection.
- Displayed by dynamically discovering its properties and values.

The bean stores `id`,`name`, and `course`

 **What You Have to Do** 

 **1. `StudentBean.java`** 

Complete the JavaBean implementation.

You must:

- Initialize id, name, and course in the parameterized constructor.
- Complete the getter and setter methods for all three properties.

The class must continue to provide a no-argument constructor so that it follows JavaBean conventions.

 **2. `BeanPersistence.java`** 

Complete the persistence logic.

Implement:

```
saveBean(StudentBean student, String fileName)

```

This method must serialize the supplied `StudentBean` object to the specified file using `ObjectOutputStream`.

Implement:

```
loadBean(String fileName)

```

This method must restore the serialized object using `ObjectInputStream` and return the restored `StudentBean`.

 **3. `BeanInspector.java`** 

Complete the JavaBean introspection logic.

Inside:

```
displayProperties(StudentBean student)

```

you must:

- Obtain BeanInfo
- Retrieve the available PropertyDescriptor objects.
- Ignore the inherited class property.
- Obtain each property's getter method dynamically.
- Invoke the getter using reflection.
- Print the property name and its value.

Do not directly call:

```
student.getId()
student.getName()
student.getCourse()

```

inside the introspection logic.

Do not hardcode:

```
id
name
course

```

while displaying the discovered properties.

## Expected Output

```
Restored Student:
101 Emma Computer Science

Bean Properties:
course = Computer Science
id = 101
name = Emma

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T15:32:40.878Z  

```cpp

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JBEANSLAB01)