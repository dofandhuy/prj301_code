<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Mejin Shop | Trang chủ</title>
        <meta name="viewport" content="width=device-width, initial-scale=1">

        <!-- Bootstrap & Font -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
        <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;600&display=swap" rel="stylesheet">

        <!-- Custom CSS -->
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
            }
            /* Hero Banner */
            .hero-banner {
                background: linear-gradient(135deg, #000428, #004e92);
                color: #fff;
                padding: 60px 20px;
                text-align: center;
                border-radius: 12px;
                margin-bottom: 30px;
                box-shadow: 0 4px 12px rgba(0,0,0,0.4);
            }
            .hero-banner h1 {
                font-size: 2.4rem;
                font-weight: 700;
            }
            .hero-banner p {
                font-size: 1.1rem;
                margin-bottom: 15px;
            }
            .btn-cta {
                background: #00f2fe;
                color: #00264d;
                font-weight: bold;
                padding: 12px 30px;
                border-radius: 30px;
                transition: all 0.3s ease;
            }
            .btn-cta:hover {
                background: #4facfe;
                color: #fff;
            }

            /* Nút Lọc trong Bộ lọc sản phẩm */
            .btn-primary {
                background: linear-gradient(135deg, #004e92, #0077b6) !important;
                color: #fff !important;
                border-radius: 30px !important;
                padding: 7px 0px !important;
                border: none;
                transition: all 0.3s ease;
            }

            .btn-primary:hover {
                background: linear-gradient(135deg, #000428, #004e92) !important;
                color: #fff !important;
            }


            /* Category Header */
            .category-title {
                font-size: 1.1rem;
                font-weight: 600;
                padding: 12px 16px;
                background: linear-gradient(135deg, #000428, #004e92);
                color: #fff;
                border-top-left-radius: 5px;
                border-top-right-radius: 5px;



            }
            .category-link {
                text-decoration: none;
                color: #333;
                display: block;
                padding: 10px 16px;
                transition: background 0.3s;
            }
            .category-link:hover {
                background-color: #e9ecef;
                color: #004e92;
            }

            .category-link.active {
                background: linear-gradient(135deg, rgba(0, 4, 40, 0.9), rgba(0, 78, 146, 0.85), rgba(127, 90, 240, 0.8)) !important; /* Màu gradient hoặc màu shop */
                color: #fff !important;
                font-weight: bold;
                border-radius: 5px;
                overflow: hidden;
            }

            /* Card sản phẩm */
            .product-card {
                background: #fff;
                border-radius: 16px;
                overflow: hidden;
                box-shadow: 0 4px 12px rgba(0,0,0,0.1);
                transition: transform 0.3s ease;
                text-align: center;
                display: flex;
                flex-direction: column;
                justify-content: space-between;
                min-height: 360px; /* Đảm bảo khung đồng đều */
                padding: 16px;
            }

            .product-card:hover {
                transform: translateY(-4px);
            }

            .product-header {
                background: linear-gradient(135deg, #000428, #004e92);
                height: 8px; /* Chỉ là thanh màu */
                width: 100%;
            }

            /* Ảnh sản phẩm */
            .product-img {
                width: 100%;
                height: 200px; /* Chiều cao cố định */
                object-fit: contain; /* Đảm bảo ảnh không bị cắt */
                margin-bottom: 12px;
                border-radius: 12px;
            }

            /* Tên sản phẩm */
            .product-name {
                font-size: 1rem;
                font-weight: 600;
                color: #222;
                text-decoration: none;
                display: block;
                margin-bottom: 6px;
                white-space: nowrap;
                overflow: hidden;
                text-overflow: ellipsis;
            }

            /* Mô tả */
            .product-desc {
                font-size: 0.9rem;
                color: #777;
                margin-bottom: 10px;
                height: auto;
                overflow: hidden;
            }

            /* Giá + Nút Buy */
            .product-bottom {
                margin-top: auto;
                display: flex;
                justify-content: space-between;
                align-items: center;
                gap: 8px;
            }

            .product-price {
                font-size: 1.2rem;
                font-weight: bold;
                color: #ffb703;
            }

            /* Nút Buy nổi bật */
            .btn-buy {
                background: linear-gradient(135deg, #000428, #004e92);
                color: #fff;
                font-weight: bold;
                padding: 5px 18px;
                border-radius: 30px;
                font-size: 0.9rem;
                transition: all 0.3s ease;
                text-decoration: none;
                display: inline-flex;
                align-items: center;
                gap: 6px;
                white-space: nowrap;
            }

            .btn-buy i {
                font-size: 1rem;
            }

            .btn-buy:hover {
                background: linear-gradient(135deg, #004e92, #0077b6);
            }




            /* Newest Product Box */
            .card.shadow-sm.mt-4 {
                border-radius: 16px;
                overflow: hidden;
            }
            .card.shadow-sm.mt-4 img {
                border-radius: 12px;
                margin-top: 10px;
            }
            .card.shadow-sm.mt-4 .btn {
                background: #004e92;
                border-radius: 30px;
                padding: 8px 18px;
                color: #fff;
            }
            .card.shadow-sm.mt-4 .btn:hover {
                background: #002f6c;
            }
            .breadcrumb {
                background: linear-gradient(135deg, #001f3f, #007991);
                color: #fff !important;
                font-weight: 500;
                border-radius: 50px !important; /* Tăng độ bo tròn */
                box-shadow: 0 4px 12px rgba(0, 0, 0, 0.3);
                padding: 12px 20px !important; /* Tăng khoảng cách cho đẹp hơn */
            }

            .breadcrumb-item a {
                color: white !important; /* Màu vàng nổi bật cho link */
                text-decoration: none;
                font-weight: 600;
            }

            .breadcrumb-item.active {
                color: #fff !important;
            }

            .breadcrumb-item + .breadcrumb-item::before {
                color: #ffd166; /* Màu ngăn cách */
            }
            nav[aria-label="breadcrumb"] {
                background: linear-gradient(135deg, #001f3f, #007991);
                color: #fff !important;
                font-weight: 400;
                border-radius: 10px !important; /* Tăng độ bo tròn */
                box-shadow: 0 4px 12px rgba(0, 0, 0, 0.3);
                padding: 0px 10px !important; /* Tăng khoảng cách cho đẹp hơn */
            }
            /*            .category-title {
                            font-size: 1.2rem;
                            font-weight: 600;
                            padding: 12px 16px;
                            background: linear-gradient(135deg, #000428, #004e92);  Galaxy Gradient 
                            color: #fff;
                            border-top-left-radius: 1rem;
                            border-top-right-radius: 1rem;
                        }
                        .card {
                            background: none;  Loại bỏ nền trắng 
                            border: none;  Xóa viền 
                            border-radius: 1rem;  Bo tròn đồng đều 
                            overflow: hidden;  Gắn header liền body 
                            box-shadow: 0 4px 16px rgba(0,0,0,0.15);
                        }
            
            
                        .product-card {
                            background: #fff;  Nền chính cho sản phẩm 
                            border-radius: 1.2rem;
                            overflow: hidden;
                            box-shadow: 0 4px 16px rgba(0,0,0,0.12);
                        }*/


        </style>
    </head>
    <body>

        <!-- Navigation -->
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
        <!-- Breadcrumb -->
        <div class="container mt-4">
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb bg-white p-2 rounded shadow-sm">
                    <li class="breadcrumb-item"><a href="home">Trang chủ</a></li>
                    <li class="breadcrumb-item active" aria-current="page">${selectedCategoryName}</li>
                </ol>
            </nav>
        </div>

        <!-- Main Content -->
        <div class="container mb-5">
            <div class="row g-4">

                <!-- Sidebar - Categories -->
                <div class="col-lg-3" style="color: #fff">
                    <!-- Danh mục -->
                    <div class="card shadow-sm mb-4" style="color: #fff">
                        <div class="category-title"><i class="fa fa-list"></i> Danh mục</div>
                        <a href="category" class="category-link">ALL PRODUCTS</a>
                        <c:forEach items="${listCC}" var="o">
                            <a href="category?cid=${o.cid}" class="category-link action <c:if test='${tag eq o.cid}'>active bg-primary text-white</c:if>'">${o.cname}</a>
                        </c:forEach>

                    </div>

                    <!-- Bộ lọc sản phẩm -->
                    <div class="card shadow-sm mb-4">
                        <!-- Header Tag -->
                        <div class="category-title"><i class="fa fa-filter"></i> Bộ lọc sản phẩm</div>
                        <!-- Nội dung lọc -->
                        <div class="card-body">
                            <form action="filterPrice" method="get">
                                <!-- Lọc khoảng giá -->
                                <div class="mb-3">
                                    <label class="form-label">Khoảng giá</label>
                                    <div class="d-flex">
                                        <input type="number" name="minPrice" class="form-control me-2" placeholder="Từ" value="${param.minPrice}">
                                        <input type="number" name="maxPrice" class="form-control" placeholder="Đến" value="${param.maxPrice}">
                                    </div>
                                </div>

                                <!-- Lọc màu sắc -->
                                <div class="mb-3">
                                    <label class="form-label">Màu sắc</label>
                                    <select name="color" class="form-select">
                                        <option value="">Tất cả</option>
                                        <option value="White" ${param.color == 'White' ? 'selected' : ''}>White</option>
                                        <option value="Red" ${param.color == 'Red' ? 'selected' : ''}>Red</option>
                                        <option value="Blue" ${param.color == 'Blue' ? 'selected' : ''}>Blue</option>
                                        <option value="Black" ${param.color == 'Black' ? 'selected' : ''}>Black</option>
                                        <option value="Green" ${param.color == 'Green' ? 'selected' : ''}>Green</option>
                                        <option value="Green" ${param.color == 'Yellow' ? 'selected' : ''}>Yellow</option>
                                        <option value="Green" ${param.color == 'Purple' ? 'selected' : ''}>Purple</option>
                                    </select>
                                </div>

                                <!-- Lọc size -->
                                <div class="mb-3">
                                    <label class="form-label">Kích thước</label>
                                    <select name="size" class="form-select">
                                        <option value="">Tất cả</option>
                                        <option value="S" ${param.size == 'S' ? 'selected' : ''}>S</option>
                                        <option value="M" ${param.size == 'M' ? 'selected' : ''}>M</option>
                                        <option value="L" ${param.size == 'L' ? 'selected' : ''}>L</option>
                                        <option value="XL" ${param.size == 'XL' ? 'selected' : ''}>XL</option>
                                        <option value="XL" ${param.size == 'XXL' ? 'selected' : ''}>XXL</option>
                                    </select>
                                </div>

                                <button type="submit" class="btn btn-primary w-100">Lọc</button>
                            </form>
                        </div>
                    </div>


                    <!-- Sản phẩm mới nhất -->
                    <c:if test="${not empty p}">
                        <div class="card shadow-sm mt-4" style="color: #fff">
                            <div class="category-title bg-success"><i class="fa fa-star"></i> Newest Product</div>
                            <div class="card-body text-center">
                                <img src="${p.image}" class="img-fluid rounded mb-2" alt="${p.name}" style="max-width: 120px;">
                                <h6>${p.name}</h6>
                                <p class="text-muted small">${p.description}</p>
                                <p class="product-price text-danger fw-bold">${p.price} đ</p>
                                <a href="detail?product_id=${p.id}" class="btn btn-sm btn-outline-primary">Xem chi tiết</a>
                            </div>
                        </div>
                    </c:if>

                </div>


                <!-- Product List -->
                <div class="col-lg-9" id="products">

                    <div class="row g-4">
                        <c:if test="${empty listP}">
                            <div class="col-12 text-center mt-4">
                                <div class="alert alert-warning" role="alert">
                                    Không có sản phẩm nào để hiển thị!
                                </div>
                            </div>
                        </c:if>
                        <div class="row g-4">
                            <c:forEach items="${listP}" var="o">
                                <div class="col-md-4 col-sm-6">
                                    <div class="product-card">
                                        <img src="${o.image}" alt="${o.name}" class="product-img">
                                        <a href="detail?product_id=${o.id}" class="product-name">${o.name}</a>
                                        <p class="product-desc">${o.description}</p>
                                        <div class="product-bottom">
                                            <span class="product-price">${o.price} đ</span>
                                            <a href="buynow?id=${o.id}&name=${o.name}&price=${o.price}&image=${o.image}&quantity=1&size=Default&color=Default" 
                                               class="btn-buy">
                                                <i class="fas fa-cart-plus"></i> Buy
                                            </a>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </div>
                </div>

            </div>
        </div>

        <!-- Footer -->
        <jsp:include page="Footer.jsp" />

        <!-- Scripts -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>

