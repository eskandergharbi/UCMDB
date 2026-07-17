package com.nettom.ace.ucmdb.dialect;

import java.sql.Connection;
import java.sql.SQLException;

import org.geolatte.geom.codec.db.oracle.ConnectionFinder;

/**
 * ConnectionFinder that unwraps pooled / proxied JDBC connections
 * (e.g. Hikari) to an OracleConnection.
 */
public class HikariUnwrappingConnectionFinder implements ConnectionFinder {

    private static final long serialVersionUID = 1L;

    @Override
    public Connection find(Connection conn) {
        if (conn == null) {
            throw new RuntimeException("Connection is null in HikariUnwrappingConnectionFinder");
        }

        try {
            // Try Oracle unwrapping *only if* the Oracle class is on the classpath
            try {
                Class<?> oracleConnClass = Class.forName("oracle.jdbc.OracleConnection");

                // If it's already an OracleConnection
                if (oracleConnClass.isInstance(conn)) {
                    return conn;
                }

                // If it's a wrapper for OracleConnection
                if (conn.isWrapperFor(oracleConnClass)) {
                    return (Connection) conn.unwrap(oracleConnClass);
                }

                // Not an Oracle connection -> just fall through and return original
            } catch (ClassNotFoundException e) {
                // Oracle driver not present -> just return original connection
                return conn;
            }

            // For non-Oracle drivers: just return the passed connection
            return conn;

        } catch (SQLException e) {
            throw new RuntimeException("Error unwrapping vendor connection in HikariUnwrappingConnectionFinder", e);
        }
    }
}