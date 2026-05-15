<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>게시글 작성</title>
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
            box-shadow: 0 0 0 2px rgba(79, 70, 229, 0.2);
        }
        textarea { height: 200px; resize: vertical; }
        .btn-group { display: flex; gap: 10px; justify-content: flex-end; margin-top: 20px; }
        .btn { padding: 9px 20px; border: none; border-radius: 6px;
               cursor: pointer; font-size: 14px; text-decoration: none; }
        .btn-primary { background: #4f46e5; color: white; }
        .btn-secondary { background: #e2e8f0; color: #374151; }

        .review-box { background: #fef3c7; border: 1px solid #f59e0b; border-radius: 8px;
                      padding: 14px; margin-bottom: 20px; font-size: 13px; }
        .review-box strong { color: #92400e; }
        code { background: #f3f4f6; padding: 1px 5px; border-radius: 3px; font-size: 12px; }
    </style>
</head>
<body>
<div class="container">
    <h1>✏️ 게시글 작성</h1>

    <div class="review-box">
        <strong>🎓 코드 리뷰 포인트:</strong>
        폼 전송 시 <code>BoardController.handleSave()</code>에서
        <code>req.getParameter("title")</code>, <code>req.getParameter("content")</code>,
        <code>req.getParameter("author")</code>를 각각 꺼내야 합니다.
        Spring <code>@ModelAttribute</code>는 이 과정을 자동화합니다.
    </div>

    <div class="card">
        <%-- action 경로도 문자열로 직접 입력 --%>
        <form action="${pageContext.request.contextPath}/board/save" method="post">
            <div class="form-group">
                <label for="title">제목</label>
                <input type="text" id="title" name="title" placeholder="제목을 입력하세요" required>
            </div>
            <div class="form-group">
                <label for="author">작성자</label>
                <input type="text" id="author" name="author" placeholder="이름을 입력하세요" required>
            </div>
            <div class="form-group">
                <label for="content">내용</label>
                <textarea id="content" name="content" placeholder="내용을 입력하세요" required></textarea>
            </div>
            <div class="btn-group">
                <a href="${pageContext.request.contextPath}/board/list" class="btn btn-secondary">취소</a>
                <button type="submit" class="btn btn-primary">저장</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
