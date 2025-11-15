<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Trang chủ</title>
    <style>
        body {
            font-family: Arial;
            margin: 30px;
        }
        h2 {
            margin-bottom: 20px;
        }
        ul {
            list-style-type: none;
            padding: 0;
        }
        li {
            margin: 10px 0;
        }
        a {
            text-decoration: none;
            font-size: 18px;
        }
    </style>
</head>
<body>

<h2>Hệ thống quản lý sinh viên sau tốt nghiệp</h2>

<ul>
    <li><a href="${pageContext.request.contextPath}/sinhvien/new"> Nhập thông tin sinh viên</a></li>
    <li><a href="${pageContext.request.contextPath}/search-basic"> Tìm kiếm thông tin cơ bản</a></li>
    <li><a href="${pageContext.request.contextPath}/search-full"> Tìm kiếm tốt nghiệp & việc làm</a></li>
</ul>

</body>
</html>
