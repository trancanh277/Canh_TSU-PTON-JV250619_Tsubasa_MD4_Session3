<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>home</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f4f4f4;
        }
        h1 {
            text-align: center;
            color: #333;
        }
        .exam-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: space-between;
        }
        .exam-card {
            background-color: #fff;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            margin: 10px;
            padding: 15px;
            width: calc(25% - 20px); /* 4 bài thi mỗi hàng */
            box-sizing: border-box;
        }
        .exam-title {
            color: #007BFF;
        }
        .pagination {
            display: flex;
            justify-content: center;
            margin-top: 20px;
        }
        .pagination a {
            margin: 0 5px;
            padding: 8px 12px;
            border: 1px solid #007BFF;
            border-radius: 5px;
            text-decoration: none;
            color: #007BFF;
        }
        .pagination a:hover {
            background-color: #007BFF;
            color: white;
        }
    </style>
</head>
<body>
<c:if test="${not empty message}">
    <script>alert("${message}");</script>
</c:if>
<h1>List Exam</h1>
<form action="/home" method="get">
    <input type="text" name="search" placeholder="Search by title" value="${search}">
    <button type="submit">Search</button>
</form>
<div class="exam-container">
    <c:forEach var="exam" items="${exams}">
        <div class="exam-card">
            <h3 class="exam-title">${exam.title}</h3>
            <p>${exam.description}</p>
            <button><a href="/home/play/${exam.id}">play</a></button>
        </div>
    </c:forEach>
</div>
<div class="pagination">
    <c:if test="${currentPage > 0}">
    <a href="?page=${page.number - 1}&size=${page.size}&search=${param.search}">Previous</a>
    </c:if>
    <c:forEach var="i" items="${totalPage}">
    <a href="?page=${i-1}&size=${page.size}&search=${param.search}">${i}</a>
    </c:forEach>
    <c:if test="${page.number < totalPage.size()}">
    <a href="?page=${page.number + 1}&size=${page.size}&search=${param.search}">Next</a>
    </c:if>
        </div>
</body>
</html>