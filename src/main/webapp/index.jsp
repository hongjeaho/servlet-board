<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Servlet 게시판</title>
    <style>
        body { font-family: 'Malgun Gothic', sans-serif; text-align: center; margin-top: 100px; }
        a { display: inline-block; padding: 12px 30px; background: #4f46e5;
            color: white; text-decoration: none; border-radius: 6px; font-size: 16px; }
        a:hover { background: #4338ca; }
        h1 { color: #1e1b4b; margin-bottom: 10px; }
        p { color: #6b7280; margin-bottom: 30px; }
    </style>
</head>
<body>
    <h1>📋 순수 Servlet MVC 게시판</h1>
    <p>Spring Boot 이전 - 순수 Servlet/JSP/JDBC 구현 실습</p>
    <a href="${pageContext.request.contextPath}/board/list">게시판 바로가기</a>
</body>
</html>
