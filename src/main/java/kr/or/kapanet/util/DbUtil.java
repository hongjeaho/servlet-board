package kr.or.kapanet.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

/**
 * HikariCP DataSource 유틸리티
 *
 * =====================================================
 * [교육 포인트 - 불편한 점]
 * =====================================================
 * 1. DataSource 초기화 코드를 개발자가 직접 작성해야 한다.
 * 2. properties 파일을 직접 읽어서 파싱해야 한다.
 * 3. 싱글톤 패턴을 직접 구현해야 한다.
 * 4. 오류 발생 시 static 블록 안이라 디버깅이 어렵다.
 *
 * Spring Boot 에서는?
 *   application.yml 에 spring.datasource.* 몇 줄만 적으면
 *   DataSource 빈이 자동으로 생성됩니다. (@AutoConfiguration)
 * =====================================================
 */
public class DbUtil {

    private static final HikariDataSource dataSource;

    static {
        // properties 파일을 직접 읽어서 설정해야 한다
        Properties props = new Properties();
        try (InputStream is = DbUtil.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (is == null) {
                throw new RuntimeException("db.properties 파일을 찾을 수 없습니다.");
            }
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("db.properties 로드 실패", e);
        }

        HikariConfig config = new HikariConfig();
        config.setPoolName(props.getProperty("db.poolName"));
        config.setDriverClassName(props.getProperty("db.driverClassName"));
        config.setJdbcUrl(props.getProperty("db.jdbcUrl"));
        config.setUsername(props.getProperty("db.username"));
        config.setPassword(props.getProperty("db.password"));
        config.setAutoCommit(Boolean.parseBoolean(props.getProperty("db.autoCommit")));
        config.setConnectionTimeout(Long.parseLong(props.getProperty("db.connectionTimeout")));
        config.setMaxLifetime(Long.parseLong(props.getProperty("db.maxLifetime")));
        config.setMaximumPoolSize(Integer.parseInt(props.getProperty("db.maximumPoolSize")));

        dataSource = new HikariDataSource(config);
    }

    /**
     * 커넥션 풀에서 Connection 획득
     */
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    /**
     * 트랜잭션 커밋
     * Spring @Transactional 없이 직접 관리해야 한다
     */
    public static void commit(Connection conn) {
        try {
            if (conn != null) conn.commit();
        } catch (SQLException e) {
            throw new RuntimeException("커밋 실패", e);
        }
    }

    /**
     * 트랜잭션 롤백
     */
    public static void rollback(Connection conn) {
        try {
            if (conn != null) conn.rollback();
        } catch (SQLException e) {
            throw new RuntimeException("롤백 실패", e);
        }
    }

    /**
     * Connection 반납 (풀로 반환)
     * finally 블록에서 반드시 close() 해야 한다. 안 하면 커넥션 누수!
     */
    public static void close(Connection conn) {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("Connection 반납 실패", e);
        }
    }
}
