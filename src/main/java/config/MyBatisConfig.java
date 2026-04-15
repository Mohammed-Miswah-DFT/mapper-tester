package config;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.InputStream;


//no changes needed on this file it's here to setup the session factory only
public class MyBatisConfig {

    public static SqlSessionFactory getSqlSessionFactory(String dbConfigFile) {
        try {
            InputStream inputStream = Resources.getResourceAsStream(dbConfigFile);
            return new SqlSessionFactoryBuilder().build(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load MyBatis configuration: " + dbConfigFile, e);
        }
    }
}
