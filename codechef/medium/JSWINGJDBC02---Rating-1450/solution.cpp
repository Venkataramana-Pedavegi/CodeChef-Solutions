            ps.executeUpdate();
        }
    }

    public int count() throws SQLException {

        String sql =
                "SELECT COUNT(*) FROM books";

        try (
                Connection con =
                        DriverManager.getConnection(url);

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            rs.next();
            return rs.getInt(1);
        }
    }
}