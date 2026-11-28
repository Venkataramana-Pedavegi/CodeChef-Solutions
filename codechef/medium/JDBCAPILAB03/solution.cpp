                    studentId + " | " + name + " | " + gradeLevel
                );

                totalStudents++;

                gradeCounts.put(
                    gradeLevel,
                    gradeCounts.getOrDefault(gradeLevel, 0) + 1
                );

            } while (rs.next());

            System.out.println("Total Students: " + totalStudents);

            for (Map.Entry<String, Integer> entry : gradeCounts.entrySet()) {
                System.out.println(
                    entry.getKey() + ": " + entry.getValue()
                );
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}