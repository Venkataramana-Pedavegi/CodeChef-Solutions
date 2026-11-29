            // using studentId.
            third =
                secondSession.get(
                    Student.class,
                    studentId
                );

            // Compare this object with the object
            // retrieved from the first Session.
            sameAcrossSessions =
                first != null &&
                third != null &&
                first == third;

        } finally {
            // Close the second Session.
            secondSession.close();
        }

        return new CacheResult(
            sameSessionInstance,
            sameAcrossSessions
        );
    }
}