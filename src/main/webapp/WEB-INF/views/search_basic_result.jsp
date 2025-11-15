<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Kết quả tìm kiếm cơ bản</title>
    <style>
        body { 
            font-family: sans-serif; 
            margin: 20px; 
        }
        table { 
            border-collapse: collapse; 
            width: 100%;
            margin-top: 15px;
        }
        th, td { 
            border: 1px solid #ccc; 
            padding: 8px;
            text-align: left;
        }
    </style>
</head>
<body>

<h2>Kết Quả Tìm Kiếm Cơ Bản</h2>

<c:if test="${empty ds}">
    <p>Không tìm thấy sinh viên nào.</p>
</c:if>

<c:if test="${not empty ds}">
<table>
    <tr>
        <th>CMND</th>
        <th>Họ tên</th>
        <th>Email</th>
        <th>Số điện thoại</th>
        <th>Địa chỉ</th>
    </tr>

    <c:forEach items="${ds}" var="sv">
        <tr>
            <td>${sv.soCMND}</td>
            <td>${sv.hoTen}</td>
            <td>${sv.email}</td>
            <td>${sv.soDT}</td>
            <td>${sv.diaChi}</td>
        </tr>
    </c:forEach>
</table>
</c:if>

<p><a href="${pageContext.request.contextPath}/search-basic">Quay lại tìm kiếm</a></p>
<p><a href="${pageContext.request.contextPath}/">Về trang chủ</a></p>

</body>
</html>
