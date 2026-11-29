
                transaction.commit();
            }

            // TODO completed: Verify that the Employee no longer exists.
            try (Session session =
                         factory.openSession()) {

                Employee found =
                        session.find(
                                Employee.class,
                                employee.getId()
                        );

                System.out.println(
                        "Exists after delete: " +
                        (found != null)
                );
            }

        } finally {
            HibernateUtil.shutdown();
        }
    }
}