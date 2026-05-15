package kr.or.kapanet.service;

import kr.or.kapanet.dao.BoardDao;
import kr.or.kapanet.dto.BoardDto;
import kr.or.kapanet.util.DbUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * 게시판 서비스 레이어
 * 트랜잭션 관리와 비즈니스 로직을 담당합니다.
 *
 * =====================================================
 * [교육 포인트 - 불편한 점]
 * =====================================================
 * 1. 트랜잭션 관리(commit/rollback)를 직접 해야 한다.
 *    → 모든 메서드에 try-catch-finally 패턴이 반복된다.
 * 2. BoardDao 를 직접 new 로 생성한다.
 *    → 테스트 시 Mock 으로 교체 불가능
 *    → DAO 구현이 바뀌면 Service 도 수정해야 함
 *
 * Spring Boot 에서는?
 *   @Transactional 어노테이션 하나로 트랜잭션이 자동 처리됩니다.
 *   @Service + @Autowired 로 의존성이 자동 주입됩니다.
 * =====================================================
 */
public class BoardService {

    // new 로 직접 생성 → 강한 결합(강한 의존성)
    // Spring 에서는 @Autowired 로 자동 주입
    private final BoardDao boardDao = new BoardDao();

    // -----------------------------------------------
    // 목록 조회
    // -----------------------------------------------
    public List<BoardDto> getList() throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            return boardDao.findAll(conn);
        } finally {
            // Connection 반납을 finally 에서 직접 처리해야 한다
            // 빠뜨리면 커넥션 누수 발생!
            DbUtil.close(conn);
        }
    }

    // -----------------------------------------------
    // 단건 조회
    // -----------------------------------------------
    public BoardDto getDetail(Long id) throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            return boardDao.findById(conn, id);
        } finally {
            DbUtil.close(conn);
        }
    }

    // -----------------------------------------------
    // 등록 (쓰기 트랜잭션)
    // -----------------------------------------------
    public void save(BoardDto dto) throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            boardDao.insert(conn, dto);
            // commit 을 직접 호출해야 한다
            // Spring @Transactional 은 메서드 종료 시 자동 commit
            DbUtil.commit(conn);
        } catch (SQLException e) {
            // 예외 발생 시 rollback 을 직접 호출해야 한다
            DbUtil.rollback(conn);
            throw e;
        } finally {
            DbUtil.close(conn);
        }
    }

    // -----------------------------------------------
    // 수정 (쓰기 트랜잭션)
    // -----------------------------------------------
    public void update(BoardDto dto) throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            boardDao.update(conn, dto);
            DbUtil.commit(conn);
        } catch (SQLException e) {
            DbUtil.rollback(conn);
            throw e;
        } finally {
            DbUtil.close(conn);
        }
    }

    // -----------------------------------------------
    // 삭제 (쓰기 트랜잭션)
    // -----------------------------------------------
    public void delete(Long id) throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            boardDao.delete(conn, id);
            DbUtil.commit(conn);
        } catch (SQLException e) {
            DbUtil.rollback(conn);
            throw e;
        } finally {
            DbUtil.close(conn);
        }
    }
}
