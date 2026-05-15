<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>게시판 목록</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Malgun Gothic', sans-serif; background: #f8fafc; color: #1e293b; }
        .container { max-width: 900px; margin: 40px auto; padding: 0 20px; }
        h1 { font-size: 24px; color: #1e1b4b; margin-bottom: 20px; }
        .toolbar { display: flex; justify-content: flex-end; margin-bottom: 16px; }
        .btn { padding: 8px 18px; border: none; border-radius: 6px; cursor: pointer;
               font-size: 14px; text-decoration: none; display: inline-block; }
        .btn-primary { background: #4f46e5; color: white; }
        .btn-primary:hover { background: #4338ca; }
        table { width: 100%; border-collapse: collapse; background: white;
                border-radius: 8px; overflow: hidden; box-shadow: 0 1px 3px rgba(0,0,0,0.1); }
        th { background: #4f46e5; color: white; padding: 12px 16px; text-align: left; font-size: 14px; }
        td { padding: 12px 16px; border-bottom: 1px solid #e2e8f0; font-size: 14px; }
        tr:last-child td { border-bottom: none; }
        tr:hover td { background: #f1f5f9; }
        td a { color: #4f46e5; text-decoration: none; }
        td a:hover { text-decoration: underline; }
        .empty { text-align: center; padding: 40px; color: #94a3b8; }

        /* 교육용 코드 리뷰 박스 */
        .review-box { background: #fef3c7; border: 1px solid #f59e0b; border-radius: 8px;
                      padding: 16px; margin-bottom: 20px; font-size: 13px; }
        .review-box strong { color: #92400e; }
    </style>
</head>
<body>
<div class="container">
    <h1>📋 게시판 목록</h1>

    <%-- 교육용 코드 리뷰 힌트 (실제 서비스에서는 제거) --%>
    <div class="review-box">
        <strong>🎓 코드 리뷰 포인트:</strong>
        이 페이지는 <code>BoardController</code>에서 <code>req.setAttribute("list", list)</code>로 전달된
        데이터를 JSTL <code>&lt;c:forEach&gt;</code>로 출력합니다.
        Spring Thymeleaf 에서는 <code>th:each</code>로 동일한 역할을 합니다.
    </div>

    <div class="toolbar">
        <a href="${pageContext.request.contextPath}/board/write" class="btn btn-primary">✏️ 글쓰기</a>
    </div>

    <table>
        <thead>
        <tr>
            <th style="width:60px">번호</th>
            <th>제목</th>
            <th style="width:100px">작성자</th>
            <th style="width:140px">작성일</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${empty list}">
                <tr><td colspan="4" class="empty">등록된 게시글이 없습니다.</td></tr>
            </c:when>
            <c:otherwise>
                <c:forEach var="board" items="${list}">
                    <tr>
                        <td>${board.id}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/board/detail?id=${board.id}">
                                ${board.title}
                            </a>
                        </td>
                        <td>${board.author}</td>
                        <td>${board.formattedCreatedAt}</td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
</div>
</body>
</html>
