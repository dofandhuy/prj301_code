<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Lịch Sử Đơn Hàng | MyShop</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">

        <!-- Bootstrap 5 + FontAwesome -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

        <style>
            body {
                background-color: #f0f2f5;
                font-family: 'Segoe UI', sans-serif;
            }
            .order-wrapper {
                padding: 40px 0;
            }
            .order-card {
                background: #fff;
                border-radius: 10px;
                padding: 30px;
                box-shadow: 0 1px 10px rgba(0,0,0,0.08);
            }
            .order-header {
                display: flex;
                justify-content: space-between;
                align-items: center;
            }
            .order-header h4 {
                margin: 0;
                font-weight: 600;
            }
            .back-btn {
                text-decoration: none;
                color: #0d6efd;
                font-size: 15px;
            }
            .back-btn:hover {
                text-decoration: underline;
            }
            .table th, .table td {
                vertical-align: middle;
            }
        </style>
    </head>
    <body>

        <!-- Include Menu -->
        <jsp:include page="Menu.jsp"/>

        <!-- Main Content -->
        <div class="container order-wrapper">
            <div class="order-card">
                <div class="order-header mb-4">
                    <h4><i class="fas fa-box me-2 text-warning"></i> Lịch sử đơn hàng</h4>
                    <a href="javascript:history.back()" class="back-btn">
                        <i class="fas fa-arrow-left me-1"></i> Quay lại
                    </a>
                </div>

                <div class="table-responsive">
                    <table class="table table-bordered table-hover align-middle">
                        <thead class="table-light">
                            <tr>
                                <th>Mã đơn</th>
                                <th>Ngày đặt</th>
                                <th>Thanh toán</th>
                                <th>Địa chỉ</th>
                                <th>Tổng tiền</th>
                                <th>Chi tiết</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${bill}" var="b">
                                <tr>
                                    <td>#${b.bill_id}</td>
                                    <td>${b.date}</td>
                                    <td>${b.payment}</td>
                                    <td>${b.address}</td>
                                    <td>${b.total}₫</td>
                                    <td>
                                        <a href="User?action=showdetail&bill_id=${b.bill_id}" 
                                           class="btn btn-sm btn-outline-info">
                                            Xem
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty bill}">
                                <tr>
                                    <td colspan="6" class="text-center text-muted">Bạn chưa có đơn hàng nào.</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <!-- Include Footer -->
        <jsp:include page="Footer.jsp"/>

        <!-- Bootstrap JS -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>

