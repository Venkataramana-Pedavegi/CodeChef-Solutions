    }

    public int count()
            throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM employees";

        try (
                Connection connection =
                        DriverManager.getConnection(url);

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet result =
                        statement.executeQuery()
        ) {

            result.next();

            return result.getInt(1);
        }
    }
}