// (C) 2026 uchicom
package com.uchicom.sqlv.db;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Properties;
import org.junit.jupiter.api.Test;

class DatabaseConfigTest {
  private final Properties properties = new Properties();

  @Test
  void prefersAnExplicitConnectionName() {
    properties.setProperty("poolName", "  開発用  ");
    properties.setProperty("dataSource.databaseName", "inventory");
    properties.setProperty("catalog", "sales");
    properties.setProperty("jdbcUrl", "jdbc:h2:mem:other");
    assertEquals("開発用", label());
    properties.setProperty("poolName", " ");
    assertEquals("inventory", label());
    properties.remove("dataSource.databaseName");
    assertEquals("sales", label());
  }

  @Test
  void showsOnlyTheDatabaseNameForH2() {
    properties.setProperty("jdbcUrl", "jdbc:h2:./database/sqlv;CIPHER=AES");
    assertEquals("sqlv", label());
    properties.setProperty("jdbcUrl", "jdbc:h2:file:C:\\private\\売上;MODE=MySQL");
    assertEquals("売上", label());
    properties.setProperty("jdbcUrl", "jdbc:h2:mem:reports;DB_CLOSE_DELAY=-1");
    assertEquals("reports", label());
    properties.setProperty("jdbcUrl", "jdbc:h2:tcp://localhost:9092/~/sample");
    assertEquals("sample", label());
    properties.setProperty("jdbcUrl", "jdbc:h2:tcp://localhost/mem:orders;USER=a;PASSWORD=b");
    assertEquals("orders", label());
  }

  @Test
  void omitsTheServerAndOptionsForJtds() {
    properties.setProperty("jdbcUrl", "jdbc:jtds:sqlserver://host:1433/sales;user=a;password=x/y");
    assertEquals("sales", label());
    properties.setProperty("jdbcUrl", "jdbc:jtds:sybase://host/orders?user=a");
    assertEquals("orders", label());
  }

  @Test
  void usesTheSettingsFileNameWhenNoNameIsAvailable() {
    assertEquals("local.properties", label());
    for (String url :
        new String[] {
          "jdbc:h2:mem:", "jdbc:jtds:sqlserver://host", "jdbc:other://user:secret@host/db"
        }) {
      properties.setProperty("jdbcUrl", url);
      assertEquals("local.properties", label());
    }
  }

  private String label() {
    return DatabaseConfig.displayName(properties, "local.properties");
  }
}
