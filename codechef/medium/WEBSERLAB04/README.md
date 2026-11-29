# WEBSERLAB04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Student Result Web Service and Java Client

Create, publish, and consume a Java web service that provides student result information through HTTP endpoints.

Develop a  **Student Result Web Service**  that provides marks and pass/fail status for registered students.

The system contains the following student data:

Student ID	Marks
101	78
102	42
103	29

A student is considered:

```
PASS if marks >= 40
FAIL if marks < 40

```

 **What You Have to Do** 

Complete the following files.

 **`StudentResultService.java`** 

Implement:

```
int getMarks(int studentId)
String getStatus(int studentId)

```

Requirements:

- getMarks() must return the marks of the given student.
- getStatus() must return PASS or FAIL based on the student's marks.
- For an unknown student ID, both methods must throw IllegalArgumentException.

 **`ServicePublisher.java`** 

Publish the service and expose:

```
GET /marks?id=<studentId>
GET /status?id=<studentId>

```

The method:

```
publish(int port)

```

must start the service and return the running `HttpServer`.

For a valid student:

```
HTTP 200

```

The successful `/marks` response body must contain  **only the numeric marks**.

Example:

```
78

```

The successful `/status` response body must contain  **only** :

```
PASS

```

or:

```
FAIL

```

For an unknown student ID, return:

```
HTTP 404

```

 **`StudentResultClient.java`** 

Implement:

```
int getMarks(int studentId)
String getStatus(int studentId)

```

Requirements:

- getMarks() must call the /marks endpoint, read the response body, parse it as an integer, and return the marks.
- getStatus() must call the /status endpoint and return the PASS or FAIL response.
- If either endpoint returns an unsuccessful HTTP response, throw IOException.

 **Expected Output** 

For student ID `101`:

```
Marks: 78
Status: PASS

```

The lines above represent the client application's output.

The actual `/marks` HTTP response body should contain only:

```
78

```

and the `/status` HTTP response body should contain only:

```
PASS

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:24:33.972Z  

```cpp
            );
        }

        return result;
    }

    public String getStatus(int studentId) {
        return getMarks(studentId) >= 40
                ? "PASS"
                : "FAIL";
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/WEBSERLAB04)