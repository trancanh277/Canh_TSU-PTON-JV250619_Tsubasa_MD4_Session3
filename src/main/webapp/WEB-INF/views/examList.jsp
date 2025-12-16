<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>examList</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 20px;
        }
        .button-container {
            text-align: center;
            margin-bottom: 20px;
        }
        button {
            background-color: #4CAF50;
            color: white;
            border: none;
            padding: 10px 20px;
            margin: 0 10px;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s;
        }
        button a {
            color: white;
            text-decoration: none;
        }
        button:hover {
            background-color: #45a049;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background-color: #fff;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        th, td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
        tr:hover {
            background-color: #f1f1f1;
        }
        img {
            border-radius: 4px;
            max-width: 50px;
            max-height: 50px;
        }
        .message {
            color: red;
            text-align: center;
            margin-bottom: 20px;
        }
        /* CSS cho form tìm kiếm */
        .search-container {
            text-align: center;
            margin: 20px 0;
        }
        .search-container input[type="text"] {
            padding: 10px;
            width: 300px;
            border: 1px solid #ccc;
            border-radius: 4px;
            transition: border-color 0.3s;
        }
        .search-container input[type="text"]:focus {
            border-color: #4CAF50;
            outline: none;
        }
        .search-container button {
            background-color: #4CAF50;
            color: white;
            border: none;
            padding: 10px 15px;
            border-radius: 4px;
            cursor: pointer;
            margin-left: 10px;
            transition: background-color 0.3s;
        }
        .search-container button:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
<c:if test = "${ not empty message}">
    <script>
        alert("${message}");
    </script>
</c:if>
<h2>Exam List</h2>

<form:form modelAttribute="exam" action="/exams/add" method="post">
    <form:label path="title">Tiêu đề</form:label>
    <form:input path="title" />
    <form:errors path="title" cssClass="error" />

    <form:label path="description">Mô tả</form:label>
    <form:input path="description" />
    <form:errors path="description" cssClass="error" />

    <button type="submit">Lưu</button>
</form:form>
<table>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Description</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="exam" items="${exams}">
        <tr>
            <td>${exam.id}</td>
            <td>${exam.title}</td>
            <td>${exam.description}</td>
            <td>
                <button><a href="/questions/exam/${exam.id}">Xem chi tiết</a></button>
            </td>
        </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:forEach var="p" items="${pages}">
        <button class="${p == currentPage ? 'active' : ''}">
            <a href="/exams?page=${p-1}" style="color: white; text-decoration: none;">${p}</a>
    </c:forEach>

</div>
</body>
</html>