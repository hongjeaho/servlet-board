package kr.or.kapanet.dao;

import kr.or.kapanet.dto.BoardDto;
import kr.or.kapanet.util.DbUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 게시판 DAO (Data Access Object)
 * 순수 JDBC 방식으로 SQL을 직접 실행합니다.
 *
 * =====================================================
 * [불편한 점]
 * =====================================================
 * 1. 모든 메서드에서 Connection, PreparedStatement, ResultSet
 *    을 직접 선언하고 close() 해야 한다.
 * 2. ResultSet → 객체 변환 코드가 매 메서드마다 중복된다.
 * 3. 컬럼명 오타는 런타임에서만 발견된다.
 * 4. SQL이 자바 코드 안에 문자열로 섞여 있어 관리가 어렵다.
 *
 * MyBatis 에서는?
 *   SQL을 XML 또는 어노테이션으로 분리하고,
 *   ResultSet → 객체 변환을 자동으로 처리합니다.
 * =====================================================
 */
public class BoardDao {

    // -----------------------------------------------
    // 목록 조회
    // -----------------------------------------------
    public List<BoardDto> findAll(Connection conn) throws SQLException {
        List<BoardDto> list = new ArrayList<>();
        String sql = "SELECT id, title, author, created_at FROM board ORDER BY id DESC";

        // try-with-resources 로 자동 close 처리
        // Connection 은 외부에서 전달받아 트랜잭션을 공유한다
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                // ResultSet → 객체 수동 변환 (MyBatis 는 자동)
                BoardDto dto = new BoardDto();
                dto.setId(rs.getLong("id"));
                dto.setTitle(rs.getString("title"));
                dto.setAuthor(rs.getString("author"));
                dto.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                list.add(dto);
            }
        }
        return list;
    }

    // -----------------------------------------------
    // 단건 조회
    // -----------------------------------------------
    public BoardDto findById(Connection conn, Long id) throws SQLException {
        String sql = "SELECT id, title, content, author, created_at, updated_at " +
                     "FROM board WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // 똑같은 매핑 코드가 findAll 에도 있고 여기도 있다 (중복!)
                    BoardDto dto = new BoardDto();
                    dto.setId(rs.getLong("id"));
                    dto.setTitle(rs.getString("title"));
                    dto.setContent(rs.getString("content"));
                    dto.setAuthor(rs.getString("author"));
                    dto.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    dto.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
                    return dto;
                }
            }
        }
        return null;
    }

    // -----------------------------------------------
    // 등록
    // -----------------------------------------------
    public int insert(Connection conn, BoardDto dto) throws SQLException {
        String sql = "INSERT INTO board (title, content, author) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // 파라미터 순서를 직접 맞춰야 한다. 순서 틀리면 런타임 오류!
            pstmt.setString(1, dto.getTitle());
            pstmt.setString(2, dto.getContent());
            pstmt.setString(3, dto.getAuthor());
            return pstmt.executeUpdate();
        }
    }

    // -----------------------------------------------
    // 수정
    // -----------------------------------------------
    public int update(Connection conn, BoardDto dto) throws SQLException {
        String sql = "UPDATE board SET title = ?, content = ? WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dto.getTitle());
            pstmt.setString(2, dto.getContent());
            pstmt.setLong(3, dto.getId());
            return pstmt.executeUpdate();
        }
    }

    // -----------------------------------------------
    // 삭제
    // -----------------------------------------------
    public int delete(Connection conn, Long id) throws SQLException {
        String sql = "DELETE FROM board WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            return pstmt.executeUpdate();
        }
    }
}
