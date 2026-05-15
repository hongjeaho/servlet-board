<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>게시글 상세</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Malgun Gothic', sans-serif; background: #f8fafc; }
        .container { max-width: 700px; margin: 40px auto; padding: 0 20px; }
        h1 { font-size: 24px; color: #1e1b4b; margin-bottom: 24px; }
        .card { background: white; border-radius: 8px; padding: 28px;
                box-shadow: 0 1px 3px rgba(0,0,0,0.1); }
        .meta { display: flex; gap: 20px; color: #6b7280; font-size: 13px; margin-bottom: 20px;
                padding-bottom: 16px; border-bottom: 1px solid #e2e8f0; }
        .title { font-size: 20px; font-weight: 700; color: #1e293b; margin-bottom: 12px; }
        .content { font-size: 15px; line-height: 1.7; color: #374151; white-space: pre-wrap;
                   min-height: 150px; }
        .btn-group { display: flex; gap: 10px; justify-content: flex-end; margin-top: 28px; }
        .btn { padding: 9px 20px; border: none; border-radius: 6px;
               cursor: pointer; font-size: 14px; text-decoration: none; }
        .btn-primary { background: #4f46e5; color: white; }
        .btn-danger { background: #ef4444; color: white; }
        .btn-secondary { background: #e2e8f0; color: #374151; }
    </style>
</head>
<body>
<div class="container">
    <h1>📄 게시글 상세</h1>
    <div class="card">
        <div class="title">${board.title}</div>
        <div class="meta">
            <span>👤 ${board.author}</span>
            <span>🕐 ${board.createdAt}</span>
        </div>
        <div class="content">${board.content}</div>

        <div class="btn-group">
            <a href="${pageContext.request.contextPath}/board/list" class="btn btn-secondary">목록</a>
            <a href="${pageContext.request.contextPath}/board/edit?id=${board.id}" class="btn btn-primary">수정</a>

            <%-- DELETE 는 POST 로 처리 (HTML form 은 GET/POST 만 지원) --%>
            <%-- Spring REST API 라면 @DeleteMapping 으로 HTTP DELETE 를 사용할 수 있다 --%>
            <form action="${pageContext.request.contextPath}/board/delete"
                  method="post" style="display:inline;"
                  onsubmit="return confirm('정말 삭제하시겠습니까?')">
                <input type="hidden" name="id" value="${board.id}">
                <button type="submit" class="btn btn-danger">삭제</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>
