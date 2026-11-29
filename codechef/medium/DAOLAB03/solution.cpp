The Connection, PreparedStatement, and ResultSet are not closed, which can cause resource leaks.

They should be placed inside a try-with-resources block so that JDBC resources are automatically closed after execution.

The DAO may also catch SQLException and translate it into a persistence-specific exception instead of exposing JDBC exceptions directly to upper layers.