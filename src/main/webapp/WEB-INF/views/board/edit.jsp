<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>게시글 수정</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Malgun Gothic', sans-serif; background: #f8fafc; }
        .container { max-width: 700px; margin: 40px auto; padding: 0 20px; }
        h1 { font-size: 24px; color: #1e1b4b; margin-bottom: 24px; }
        .card { background: white; border-radius: 8px; padding: 28px;
                box-shadow: 0 1px 3px rgba(0,0,0,0.1); }
        .form-group { margin-bottom: 18px; }
        label { display: block; font-size: 14px; font-weight: 600;
                color: #374151; margin-bottom: 6px; }
        input[type=text], textarea {
            width: 100%; padding: 10px 12px; border: 1px solid #d1d5db;
            border-radius: 6px; font-size: 14px; font-family: inherit;
        }
        input[type=text]:focus, textarea:focus {
            outline: none; border-color: #4f46e5;
        }
        textarea { height: 200px; resize: vertical; }
        .btn-group { display: flex; gap: 10px; justify-content: flex-end; margin-top: 20px; }
        .btn { padding: 9px 20px; border: none; border-radius: 6px;
               cursor: pointer; font-size: 14px; text-decoration: none; }
        .btn-primary { background: #4f46e5; color: white; }
        .btn-secondary { background: #e2e8f0; color: #374151; }
    </style>
</head>
<body>
<div class="container">
    <h1>📝 게시글 수정</h1>
    <div class="card">
        <form action="${pageContext.request.contextPath}/board/update" method="post">
            <%-- id 는 hidden 으로 전달 --%>
            <input type="hidden" name="id" value="${board.id}">

            <div class="form-group">
                <label for="title">제목</label>
                <input type="text" id="title" name="title" value="${board.title}" required>
            </div>
            <div class="form-group">
                <label for="content">내용</label>
                <textarea id="content" name="content" required>${board.content}</textarea>
            </div>
            <div class="btn-group">
                <a href="${pageContext.request.contextPath}/board/detail?id=${board.id}"
                   class="btn btn-secondary">취소</a>
                <button type="submit" class="btn btn-primary">수정 완료</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
