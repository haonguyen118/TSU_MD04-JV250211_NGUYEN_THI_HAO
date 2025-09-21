<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 2025/09/09
  Time: 21:29
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update Task</title>
    <style>
        form{
            width: 400px;
            height: auto;
            box-shadow: rgba(0, 0, 0, 0.16) 0px 1px 4px, rgb(51, 51, 51) 0px 0px 0px 3px;
        }
        button{
            background-color: blue;
            color: white;
        }
    </style>
</head>
<body>
<c:if test="${not empty message}">
    <script>
        alert("${message}")
    </script>
</c:if>
<form:form modelAttribute="task" action="/tasks/edit/${task.task_id}" enctype="multipart/form-data">
    <h2>Cập nhật công việc</h2>

    <form:label path="task_id">Mã công việc</form:label>
    <form:input path="task_id" readonly="true"/><br>

    <form:label path="task_name">Tên công việc</form:label>
    <form:input path="task_name" required="true"/><br>
    <form:errors path="task_name" cssClass="error"/><br>

    <form:label path="assignee_name">Tên người thực hiện</form:label>
    <form:input path="assignee_name" required="true"/><br>
    <form:errors path="assignee_name" cssClass="error"/><br>

    <form:label path="due_date">Ngày hết hạn</form:label>
    <form:input path="due_date" placeholder="yyyy-MM-dd" required="true"/><br>
    <form:errors path="due_date" cssClass="error"/><br>

    <form:label path="priority">Mức độ ưu tiên</form:label><br>
    <form:radiobutton path="priority" value="high" /> Cao
    <form:radiobutton path="priority" value="medium" /> Trung bình
    <form:radiobutton path="priority" value="low" /> Thấp<br>

    <form:label path="attachment_url">Hình ảnh</form:label>
    <input type="file" name="attachment_url"/><br>
    <input type="hidden" name="oldTaskUrl" value="${oldTaskUrl}">
    <img height="50" width="50" src="${oldTaskUrl}" alt="Hình ảnh cũ"/>

    <form:label path="description">Mô tả công việc</form:label>
    <form:input path="description" required="true"/><br>
    <form:errors path="description" cssClass="error"/><br>

    <form:label path="status">Trạng thái</form:label>
    <form:select path="status">
        <form:option value="0">Hoàn thành</form:option>
        <form:option value="1">Chưa hoàn thành</form:option>
        <form:option value="2">Đã hủy</form:option>
    </form:select><br>

    <form:button type="submit">Cập nhật</form:button>
</form:form>

</body>
</html>
