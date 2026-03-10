<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>${detail.name} | Mejin Shop</title>

        <!-- Bootstrap 5 & Font -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
        <style>


            body::before {
                content: "";
                position: fixed;
                top: 0;
                left: 0;
                width: 100%;
                height: 100%;
                background: linear-gradient(135deg, rgba(0, 4, 40, 0.9), rgba(0, 78, 146, 0.85), rgba(127, 90, 240, 0.8));
                z-index: -1;
                font-family: 'Segoe UI', sans-serif;
            }


            .product-image {
                border-radius: 10px;
                overflow: hidden;
                background: #fff;
                box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            }

            .product-image img {
                width: 100%;
                height: auto;
                object-fit: cover;
            }

            .product-details h3 {
                font-weight: 600;
                margin-bottom: 16px;

            }

            .product-price {
                font-size: 1.5rem;
                color: #dc3545;
                font-weight: bold;
            }

            .product-desc {
                font-size: 0.95rem;
                color: #444;
            }

            /* Nút Buy Now */
            .btn-buy {
                background: linear-gradient(135deg, rgba(0, 4, 40, 0.9), rgba(0, 78, 146, 0.85), rgba(127, 90, 240, 0.8));
                color: #fff !important;
                font-weight: bold;
                border-radius: 30px;
                padding: 10px 24px;
                font-size: 1rem;
                display: inline-flex;
                align-items: center;
                gap: 6px;
                border: none;
                transition: all 0.3s ease;
            }

            .btn-buy:hover {
                background: linear-gradient(135deg, #000428, #004e92);
            }

            /* Nút Add to Cart */
            .btn-add {
                background: linear-gradient(135deg, rgba(0, 4, 40, 0.9), rgba(0, 78, 146, 0.85), rgba(127, 90, 240, 0.8)); /* Thêm nền xanh luôn */
                color: #fff !important; /* Chữ trắng mặc định */
                font-weight: bold;
                border-radius: 30px;
                padding: 10px 24px;
                font-size: 1rem;
                display: inline-flex;
                align-items: center;
                gap: 6px;
                border: 2px solid #004e92;
                transition: all 0.3s ease;
            }

            .btn-add:hover {
                background: linear-gradient(135deg, #000428, #004e92) !important; /* Đậm hơn khi hover */
                color: #fff;
            }



            .product-detail-box {
                background: #fff;
                border-radius: 16px; /* Bo tròn */
                box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15); /* Đổ bóng nhẹ */
                margin-bottom: 20px;
            }

            .product-detail-box {
                background: #fff;
                border-radius: 16px;
                overflow: hidden; /* Để header bo tròn liền mạch */
                box-shadow: 0 4px 16px rgba(0,0,0,0.15);
                margin-bottom: 20px;
            }

            .detail-header {
                background: linear-gradient(135deg, #000428, #004e92);
                color: #fff;
                font-size: 1.2rem;
                font-weight: 600;
                padding: 12px 16px;
            }



            @media (max-width: 768px) {
                .product-image {
                    margin-bottom: 20px;
                }
            }
        </style>
    </head>
    <body>

        <!-- Menu -->
        <jsp:include page="Menu.jsp" />
        <!-- Hero Banner -->
        <section>
            <div class="container mt-4">
                <div class="hero-banner">
                    <h1>Chào mừng đến Mejin Shop</h1>
                    <p>Khám phá sản phẩm thời trang hot nhất hôm nay!</p>
                    <a href="#products" class="btn btn-cta">Mua ngay</a>
                </div>
            </div>
        </section>
        <!-- Main Content -->
        <div class="container my-5">
            <div class="row">
                <!-- Sidebar -->
                <jsp:include page="Left.jsp" />

                <!-- Product Detail -->
                <div class="col-lg-9">
                    <div class="product-detail-box">
                        <!-- Header Tag -->
                        <div class="detail-header">
                            <i class="fa fa-box"></i> Chi tiết sản phẩm
                        </div>

                        <div class="p-4">
                            <div class="row g-4">
                                <!-- Product Image -->
                                <div class="col-md-6">
                                    <div class="product-image">
                                        <img src="${detail.image}" alt="${detail.name}">
                                    </div>
                                </div>

                                <!-- Product Info -->
                                <div class="col-md-6">
                                    <div class="product-details">
                                        <h3>${detail.name}</h3>
                                        <p class="product-price">${detail.price} đ</p>
                                        <p class="product-desc">${detail.description}</p>
                                        <hr>

                                        <!-- Form -->
                                        <form action="buynow" method="post">
                                            <!-- Hidden inputs -->
                                            <input type="hidden" name="id" value="${detail.id}">
                                            <input type="hidden" name="name" value="${detail.name}">
                                            <input type="hidden" name="price" value="${detail.price}">
                                            <input type="hidden" name="image" value="${detail.image}">

                                            <!-- Options -->
                                            <div class="mb-3">
                                                <label class="fw-bold">Màu sắc:</label><br>
                                                <c:forEach items="${colors}" var="c">
                                                    <input type="radio" name="color" value="${c.color}" required> ${c.color}
                                                </c:forEach>
                                            </div>

                                            <div class="mb-3">
                                                <label class="fw-bold">Kích thước:</label><br>
                                                <c:forEach items="${sizes}" var="s">
                                                    <input type="radio" name="size" value="${s.size}" required> ${s.size}
                                                </c:forEach>
                                            </div>

                                            <!-- Quantity -->
                                            <label class="form-label fw-bold">Số lượng:</label>
                                            <input type="number" name="quantity" value="1" min="1" class="form-control mb-3" style="max-width:100px;">

                                            <!-- Buttons -->
                                            <div class="d-flex gap-2">
                                                <button type="submit" class="btn btn-buy btn-lg">
                                                    <i class="fas fa-bolt"></i> Buy Now
                                                </button>
                                                <button type="submit" class="btn btn-add btn-lg"><i class="fas fa-cart-plus"></i> Thêm vào giỏ</button>
                                            </div>
                                        </form>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

            </div>
        </div>

        <!-- Footer -->
        <jsp:include page="Footer.jsp" />

        <!-- Bootstrap Scripts -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
