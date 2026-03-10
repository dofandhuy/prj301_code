<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<style>
    footer {
        background: linear-gradient(135deg, #000428, #004e92);
        color: #fff;
    }
    footer h5, footer h6 {
        color: #ffd166; /* Màu nhấn */
        font-weight: bold;
    }
    footer a {
        color: #bbb;
        transition: color 0.3s;
    }
    footer a:hover {
        color: #ffd166; /* Hover nổi bật */
    }
    footer .social-icons a {
        font-size: 1.3rem;
        margin-right: 15px;
        color: #fff;
        transition: transform 0.3s, color 0.3s;
    }
    footer .social-icons a:hover {
        transform: scale(1.2);
        color: #00d1b2;
    }
    footer hr {
        border-color: rgba(255, 255, 255, 0.2);
    }
</style>

<footer class="bg-dark text-light pt-5 pb-4 mt-5">
    <div class="container">
        <div class="row gy-4">

            <!-- About -->
            <div class="col-md-4">
                <h5 class="text-uppercase mb-3">Về Mejin Shop</h5>
                <p class="text-muted small">
                    Chúng tôi cung cấp các sản phẩm chất lượng cao với giá cả hợp lý. Hãy trải nghiệm mua sắm tuyệt vời cùng Mejin!
                </p>
            </div>

            <!-- Quick Links -->
            <div class="col-md-2">
                <h6 class="text-uppercase mb-3">Thông tin</h6>
                <ul class="list-unstyled">
                    <li><a href="#" class="text-muted text-decoration-none">Giới thiệu</a></li>
                    <li><a href="#" class="text-muted text-decoration-none">Hướng dẫn mua hàng</a></li>
                    <li><a href="#" class="text-muted text-decoration-none">Chính sách đổi trả</a></li>
                    <li><a href="#" class="text-muted text-decoration-none">Điều khoản</a></li>
                </ul>
            </div>

            <!-- Support Links -->
            <div class="col-md-2">
                <h6 class="text-uppercase mb-3">Hỗ trợ</h6>
                <ul class="list-unstyled">
                    <li><a href="#" class="text-muted text-decoration-none">FAQ</a></li>
                    <li><a href="#" class="text-muted text-decoration-none">Liên hệ</a></li>
                    <li><a href="#" class="text-muted text-decoration-none">Chăm sóc khách hàng</a></li>
                    <li><a href="#" class="text-muted text-decoration-none">Hướng dẫn thanh toán</a></li>
                </ul>
            </div>

            <!-- Contact -->
            <div class="col-md-4">
                <h6 class="text-uppercase mb-3">Liên hệ</h6>
                <ul class="list-unstyled text-muted small">
                    <li><i class="fas fa-map-marker-alt me-2"></i> FPT UNIVERSITY </li>
                    <li><i class="fas fa-envelope me-2"></i> support@mejinshop.vn</li>
                    <li><i class="fas fa-phone me-2"></i> 0909 999 999</li>
                    <li><i class="fas fa-clock me-2"></i> 08:00 - 20:00 (T2 - CN)</li>
                </ul>
                <!-- Social -->
                <div class="mt-3">
                    <a href="#" class="text-light me-3"><i class="fab fa-facebook fa-lg"></i></a>
                    <a href="#" class="text-light me-3"><i class="fab fa-instagram fa-lg"></i></a>
                    <a href="#" class="text-light me-3"><i class="fab fa-youtube fa-lg"></i></a>
                </div>
            </div>

        </div>

        <!-- Divider -->
        <hr class="border-light my-4">

        <!-- Bottom Copyright -->
        <div class="d-flex justify-content-between align-items-center flex-column flex-md-row text-muted small">
            <p class="mb-0">© 2025 Mejin Shop. All rights reserved.</p>
            <a href="#" class="text-muted">Quay lại đầu trang ↑</a>
        </div>
    </div>
</footer>
