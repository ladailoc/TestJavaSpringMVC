<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Nhập thông tin sinh viên</title>
    <style>
        body { 
            font-family: Arial; 
            margin: 20px;
        }
        .form-group { 
            margin: 10px 0; 
        }
        label { 
            display: inline-block; 
            width: 150px; 
        }
        input, select { 
            padding: 6px; 
            width: 300px; 
        }
        .error { 
            color: red; 
            margin-bottom: 15px; 
        }
        button { 
            padding: 8px 20px; 
            margin-top: 10px; 
        }
    </style>
</head>

<body>

<h2>Nhập thông tin sinh viên tốt nghiệp</h2>

<c:if test="${not empty err}">
    <p class="error">${err}</p>
</c:if>

<form action="${pageContext.request.contextPath}/sinhvien/save" method="post">

    <h3>Thông tin sinh viên</h3>

    <div class="form-group">
        <label>Số CMND *:</label>
        <input type="text" name="soCMND" required />
    </div>

    <div class="form-group">
        <label>Họ tên:</label>
        <input type="text" name="hoTen" />
    </div>

    <div class="form-group">
        <label>Email:</label>
        <input type="email" name="email" />
    </div>

    <div class="form-group">
        <label>Số điện thoại:</label>
        <input type="text" name="soDT" />
    </div>

    <div class="form-group">
        <label>Địa chỉ:</label>
        <input type="text" name="diaChi" />
    </div>

    <h3>Thông tin tốt nghiệp</h3>

    <div class="form-group">
        <label>Trường tốt nghiệp *:</label>
        <select name="maTruong" required>
            <option value="">-- Chọn trường --</option>
            <c:forEach var="t" items="${dsTruong}">
                <option value="${t.maTruong}">${t.tenTruong}</option>
            </c:forEach>
        </select>
    </div>

    <div class="form-group">
        <label>Ngành tốt nghiệp *:</label>
        <select name="maNganh" required>
            <option value="">-- Chọn ngành --</option>
            <c:forEach var="n" items="${dsNganh}">
                <option value="${n.maNganh}">${n.tenNganh}</option>
            </c:forEach>
        </select>
    </div>

    <div class="form-group">
        <label>Hệ tốt nghiệp:</label>
        <input type="text" name="heTN" placeholder="Đại học / Cao đẳng / Liên thông" />
    </div>

    <div class="form-group">
        <label>Ngày tốt nghiệp *:</label>
        <input type="date" name="ngayTN" required />
    </div>

    <div class="form-group">
        <label>Loại tốt nghiệp:</label>
        <input type="text" name="loaiTN" placeholder="Giỏi / Khá / Trung bình" />
    </div>

    <button type="submit">Lưu</button>
    <button type="reset">Reset</button>
</form>

<p><a href="${pageContext.request.contextPath}/">Về trang chủ</a></p>

</body>
</html>
