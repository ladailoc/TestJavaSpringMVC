<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Tìm kiếm tốt nghiệp + việc làm</title>
    <style>
        body { 
            font-family: sans-serif; 
            margin: 20px;
        }
        input { 
            padding: 4px; 
            width: 260px; 
            border: 1px solid #ccc; 
        }
        button { 
            padding: 6px 14px; 
            border: 1px solid #000; 
            background: #fff; 
            cursor: pointer; 
        }
    </style>
</head>
<body>

<h2>Tìm Kiếm Thông Tin Tốt Nghiệp & Việc Làm</h2>

<form action="${pageContext.request.contextPath}/search-full/result" method="get">
    <input type="text" name="keyword" placeholder="Nhập CMND hoặc tên..." required />
    <button type="submit">Tìm</button>
</form>

<p><a href="${pageContext.request.contextPath}/">Về trang chủ</a></p>

</body>
</html>
