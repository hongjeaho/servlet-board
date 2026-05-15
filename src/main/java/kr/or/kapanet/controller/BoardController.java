package kr.or.kapanet.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import kr.or.kapanet.dto.BoardDto;
import kr.or.kapanet.service.BoardService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 게시판 FrontController Servlet
 * /board/* 경로의 모든 요청을 처리합니다.
 * <br>
 * =====================================================
 * [불편한 점] ★ 가장 중요 ★
 * =====================================================
 * 1. URL 라우팅을 if-else 로 직접 처리해야 한다.
 *    → URL 이 10개, 20개 늘어나면 if-else 블록이 폭발적으로 증가
 *    → 컴파일 타임에 URL 오류를 잡을 수 없다 (런타임에서만 발견)
 * <br>
 * 2. 파라미터를 req.getParameter() 로 일일이 꺼내야 한다.
 *    → String → Long 타입 변환도 직접 처리
 *    → 필드가 많으면 코드 양이 선형적으로 증가
 * <br>
 * 3. JSP forward 경로를 매번 문자열로 직접 입력해야 한다.
 *    → 오타 발생 시 런타임 404 에러
 * <br>
 * 4. 예외 처리를 각 메서드마다 반복해야 한다.
 * =====================================================
 */
@WebServlet("/board/*")
public class BoardController extends HttpServlet {

    // new 로 직접 생성 → 강한 결합
    private final BoardService boardService = new BoardService();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        //URL 에서 경로 정보를 직접 파싱해야 한다
        String pathInfo = req.getPathInfo(); // ex) /list, /write, /save ...
        String method   = req.getMethod();   // GET or POST

        try {
            // if-else 라우팅 블록 (URL 늘어날수록 계속 추가해야 함!)
            if ("/list".equals(pathInfo)) {
                handleList(req, resp);

            } else if ("/write".equals(pathInfo) && "GET".equals(method)) {
                handleWriteForm(req, resp);

            } else if ("/save".equals(pathInfo) && "POST".equals(method)) {
                handleSave(req, resp);

            } else if ("/detail".equals(pathInfo)) {
                handleDetail(req, resp);

            } else if ("/edit".equals(pathInfo) && "GET".equals(method)) {
                handleEditForm(req, resp);

            } else if ("/update".equals(pathInfo) && "POST".equals(method)) {
                handleUpdate(req, resp);

            } else if ("/delete".equals(pathInfo) && "POST".equals(method)) {
                handleDelete(req, resp);

            } else {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }

        } catch (SQLException e) {
            throw new ServletException("DB 오류 발생", e);
        }
    }

    // -----------------------------------------------
    // 목록 조회
    // -----------------------------------------------
    private void handleList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {

        List<BoardDto> list = boardService.getList();

        // setAttribute → JSP 에 데이터 전달
        req.setAttribute("list", list);

        // 뷰 경로를 문자열로 직접 지정. 오타 나면 런타임 404!
        forward(req, resp, "/WEB-INF/views/board/list.jsp");
    }

    // -----------------------------------------------
    // 작성 폼
    // -----------------------------------------------
    private void handleWriteForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        forward(req, resp, "/WEB-INF/views/board/write.jsp");
    }

    // -----------------------------------------------
    // 등록 처리 (POST)
    // -----------------------------------------------
    private void handleSave(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {

        // 파라미터를 하나씩 직접 꺼내야 한다
        // @ModelAttribute 가 있으면 자동으로 객체에 바인딩 됨
        BoardDto dto = new BoardDto();
        dto.setTitle(req.getParameter("title"));
        dto.setContent(req.getParameter("content"));
        dto.setAuthor(req.getParameter("author"));

        boardService.save(dto);

        // POST 후 redirect (PRG 패턴) 도 직접 처리
        resp.sendRedirect(req.getContextPath() + "/board/list");
    }

    // -----------------------------------------------
    // 상세 조회
    // -----------------------------------------------
    private void handleDetail(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {

        // String → Long 타입 변환도 직접 해야 한다
        Long id = Long.parseLong(req.getParameter("id"));
        BoardDto dto = boardService.getDetail(id);

        if (dto == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "게시글이 존재하지 않습니다.");
            return;
        }

        req.setAttribute("board", dto);
        forward(req, resp, "/WEB-INF/views/board/detail.jsp");
    }

    // -----------------------------------------------
    // 수정 폼
    // -----------------------------------------------
    private void handleEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {

        Long id = Long.parseLong(req.getParameter("id"));
        BoardDto dto = boardService.getDetail(id);

        req.setAttribute("board", dto);
        forward(req, resp, "/WEB-INF/views/board/edit.jsp");
    }

    // -----------------------------------------------
    // 수정 처리 (POST)
    // -----------------------------------------------
    private void handleUpdate(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {

        BoardDto dto = new BoardDto();
        dto.setId(Long.parseLong(req.getParameter("id")));
        dto.setTitle(req.getParameter("title"));
        dto.setContent(req.getParameter("content"));

        boardService.update(dto);
        resp.sendRedirect(req.getContextPath() + "/board/detail?id=" + dto.getId());
    }

    // -----------------------------------------------
    // 삭제 처리 (POST)
    // -----------------------------------------------
    private void handleDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {

        Long id = Long.parseLong(req.getParameter("id"));
        boardService.delete(id);
        resp.sendRedirect(req.getContextPath() + "/board/list");
    }

    // -----------------------------------------------
    // 뷰 forward 헬퍼
    // -----------------------------------------------
    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        req.getRequestDispatcher(path).forward(req, resp);
    }
}
