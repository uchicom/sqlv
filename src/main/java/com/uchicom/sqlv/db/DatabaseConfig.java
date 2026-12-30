// (C) 2026 uchicom
package com.uchicom.sqlv.db;

import com.uchicom.util.ResourceUtil;
import java.io.File;
import java.util.Properties;
import java.util.regex.Pattern;

/** 接続先の表示だけでは SSH やデータベースへの接続を開始しない。 */
public final class DatabaseConfig {
  private static final Pattern DATABASE =
      Pattern.compile(
          "jdbc:(?:h2:(?:file:)?(?:.*/)?(?:mem:)?|jtds:(?:sqlserver|sybase)://[^/]+/)"
              + "([\\p{L}\\p{N}_. -]+)",
          Pattern.CASE_INSENSITIVE);

  private DatabaseConfig() {}

  private static class Current {
    static final File FILE =
        new File(System.getProperty("com.uchicom.sqlv.db", "src/main/resources/db.properties"));
    static final Properties PROPERTIES = ResourceUtil.createProperties(FILE, "UTF-8");
  }

  static Properties properties() {
    return Current.PROPERTIES;
  }

  public static String displayName() {
    return displayName(properties(), Current.FILE.getName());
  }

  static String displayName(Properties properties, String fallback) {
    for (String key : new String[] {"poolName", "dataSource.databaseName", "catalog"}) {
      String value = properties.getProperty(key, "").strip();
      if (!value.isEmpty()) {
        return value;
      }
    }

    // 接続オプションにはユーザー名やパスワードが含まれる場合がある。
    String url = properties.getProperty("jdbcUrl", "").split("[;?]", 2)[0];
    var matcher = DATABASE.matcher(url.replace('\\', '/'));
    return matcher.matches() && !matcher.group(1).isBlank() ? matcher.group(1).strip() : fallback;
  }
}
