<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Kết quả tìm kiếm đầy đủ</title>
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

<h2>Kết Quả Tìm Kiếm Tốt Nghiệp & Việc Làm</h2>

<c:if test="${empty ds}">
    <p>Không có dữ liệu phù hợp.</p>
</c:if>

<c:if test="${not empty ds}">
<table>
    <tr>
        <th>CMND</th>
        <th>Họ tên</th>
        <th>Ngành TN</th>
        <th>Trường TN</th>
        <th>Ngành Công ty</th>
        <th>Tên Công ty</th>
        <th>Thời gian làm việc</th>
    </tr>

    <c:forEach items="${ds}" var="r">
        <tr>
            <td>${r.SoCMND}</td>
            <td>${r.HoTen}</td>
            <td>${r.MaNganhTN}</td>
            <td>${r.MaTruong}</td>
            <td>${r.MaNganhCT}</td>
            <td>${r.TenCongTy}</td>
            <td>${r.ThoiGianLamViec}</td>
        </tr>
    </c:forEach>
</table>
</c:if>

<p><a href="${pageContext.request.contextPath}/search-full">Quay lại tìm kiếm</a></p>
<p><a href="${pageContext.request.contextPath}/">Về trang chủ</a></p>

</body>
</html>
