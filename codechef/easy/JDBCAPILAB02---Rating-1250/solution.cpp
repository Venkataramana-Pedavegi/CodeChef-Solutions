
                totalCourses++;
                totalCredits += credits;

                if (credits > highestCredits) {
                    highestCredits = credits;
                    highestCreditCourse = courseName;
                }
            }

            if (totalCourses == 0) {
                System.out.println("No courses found");
            } else {
                System.out.println("Total Courses: " + totalCourses);
                System.out.println("Total Credits: " + totalCredits);
                System.out.println(
                    "Highest Credit Course: " + highestCreditCourse
                );
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}