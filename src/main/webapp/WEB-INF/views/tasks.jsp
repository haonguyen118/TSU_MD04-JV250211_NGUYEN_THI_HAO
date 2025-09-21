<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 2025/09/09
  Time: 21:10
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <style>
        table,thead,th,td{
            border: 1px solid black;
        }
        .active{

        }
    </style>
</head>
<body>
<c:if test="${not empty message}">
    <script>
        alert("${message}")
    </script>
</c:if>
<h1>Danh sách công việc</h1>
<form action="<%=request.getContextPath()%>/tasks" method="get">
    <input type="text" name="search" value="${search}" placeholder="Tìm kiếm...">
    <button type="submit">Tìm kiếm</button>
</form>
<a href="<%=request.getContextPath()%>/tasks/add">Thêm mới công việc</a>
<table>
    <thead>
    <tr>
        <th>STT</th>
        <th>TÊN CÔNG VIỆC</th>
        <th>TÊN NGƯỜI THỰC HIỆN</th>
        <th>NGÀY HẾT HẠN</th>
        <th>MỨC ĐỘ ƯU TIÊN</th>
        <th>HÌNH ẢNH MINH HỌA</th>
        <th>MÔ TẢ CÔNG VIỆC</th>
        <th>TRẠNG THÁI</th>
        <th>HOẠT ĐỘNG</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="t" items="${tasks}" varStatus="loop">
        <tr>
        <td>${(page-1)*size+loop.count}</td>
        <td>${t.task_name}</td>
        <td>${t.assignee_name}</td>
        <td>${t.due_date}</td>
        <td>${t.priority}</td>
        <td>
            <img height="100" width="100" src="${t.attachment_url}" alt="${t.task_name}">
        </td>
        <td>${t.description}</td>
        <td>${t.status == 0 ? "Đã hoàn thành":(t.status == 1? "Đang thực hiện":"Đã hủy")}</td>
        <td>
            <a href="<%=request.getContextPath()%>/tasks/edit/${t.task_id}">Sửa</a>
            <a href="<%=request.getContextPath()%>/tasks/delete/${t.task_id}" onclick="return confirm('Bạn có chắc chắn muốn xóa công việc này?')">Xóa</a>
        </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<div style="display: flex; justify-content: center; gap: 10px">
    <c:forEach var="p" items="${pageList}">
        <a  style="background-color: blue; color: white; width: 20px;" class="<c:if test="${page == p}">active</c:if> " href="/tasks?page =${p} & size = ${size} & search =${param.search}">${p}</a>
    </c:forEach>
</div>
</body>
</html>
