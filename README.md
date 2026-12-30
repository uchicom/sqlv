# sqlv
Sql Database viewer

ウィンドウのタイトルには、接続を開始する前から接続先が表示されます。
同じデータベース名の環境を区別するには、DB 設定ファイルに `poolName=開発環境` のように表示名を設定します。
指定がなければ `dataSource.databaseName`、`catalog`、H2 または jTDS の JDBC URL から取得したデータベース名の順に使用します。
名前を取得できない場合は設定ファイル名を表示します。

## mvn
### start viewer.
```
mvn exec:java "-Dexec.mainClass=com.uchicom.sqlv.Main"
```

### start job.
```
mvn exec:java "-Dexec.mainClass=com.uchicom.sqlv.Main" "-Dexec.args=-file src/test/resources/config.yml -job job1"
```

## jar
```
java -cp ./target/sqlv-0.0.1-jar-with-dependencies.jar com.uchicom.sqlv.Main
```

### SQLスクリプト実行
```
java -cp /home/gitpod/.m2/repository/com/h2database/h2/2.2.224/h2-2.2.224.jar org.h2.tools.RunScript -url "jdbc:h2:./database/sqlv;CIPHER=AES;" -user sqlv_man -password "sqlv_man sqlv_man" -script ./database/sql/create.sql  -showResults
```
