<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!-- Bootstrap + Font Awesome -->
<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.5.2/dist/js/bootstrap.bundle.min.js"></script>

<style>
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

    /* Navbar */
    .navbar-custom {
        background: linear-gradient(135deg, #000428, #004e92);
        box-shadow: 0 2px 6px rgba(0,0,0,0.4);
    }
    .navbar-brand span {
        font-weight: bold;
        color: #FFD700;
    }
    .navbar-brand i{
        
    }

    .nav-link {
        color: #ffffff !important;
        font-weight: 500;
        transition: color 0.3s ease;
    }
    .nav-link:hover {
        color: #ffd166 !important;
    }

    /* Search Bar */
    .search-bar {
        width: 250px;
        border-radius: 20px;
    }

    /* Badge Giỏ hàng */
    .badge-cart {
        position: absolute;
        top: 0;
        right: 0;
        background: #00f2fe;
        color: #00264d;
        border-radius: 50%;
        font-size: 0.7rem;
        font-weight: bold;
        padding: 3px 7px;
        box-shadow: 0 0 10px rgba(0, 242, 254, 0.6);
    }
    .fas.fa-search {
        color: #4facfe; /* Màu xanh cyan nổi bật */
        
    }

    .fas.fa-search:hover {
        color: #ffb703; /* Đổi sang vàng khi hover */
    }

</style>


<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark navbar-custom">
    <div class="container">
        <a class="navbar-brand" href="home">
            <i class="fas fa-store"></i><span> MEJIN SHOP</span>
        </a>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#mainNavbar"
                aria-controls="mainNavbar" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mainNavbar">
            <ul class="navbar-nav mr-auto">
                <li class="nav-item">
                    <a class="nav-link" href="home"><i class="fas fa-home"></i> Home</a>
                </li>
                <c:if test="${sessionScope.acc != null && sessionScope.acc.isAdmin eq 'TRUE'}">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="adminDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                            <i class="fas fa-cogs"></i> Admin Panel
                        </a>
                        <div class="dropdown-menu" aria-labelledby="adminDropdown">
                            <a class="dropdown-item" href="manage"><i class="fas fa-box"></i> Manage Products</a>
                            <a class="dropdown-item" href="manageuser"><i class="fas fa-users-cog"></i> Manage Users</a>
                            <a class="dropdown-item" href="manageorder"><i class="fas fa-clipboard-list"></i> Manage Orders</a>
                        </div>
                    </li>
                </c:if>
            </ul>

            <!-- Search -->
            <form action="search" method="get" class="d-flex align-items-center mr-3">
                <input name="txt" value="${txtS}" type="text" class="form-control form-control-sm search-bar"
                       placeholder="Search products...">
                <button type="submit" class="btn btn-light btn-sm ml-2">
                    <i class="fas fa-search"></i>
                </button>
            </form>

            <!-- User + Cart -->
            <ul class="navbar-nav ml-auto">
                <c:if test="${sessionScope.acc != null}">
                    <li class="nav-item">
                        <a class="nav-link" href="myaccount.jsp">
                            <i class="fas fa-user"></i> Hello, <strong>${sessionScope.acc.user_name}</strong>
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
                    </li>
                </c:if>
                <c:if test="${sessionScope.acc == null}">
                    <li class="nav-item">
                        <a class="nav-link" href="Login.jsp"><i class="fas fa-sign-in-alt"></i> Login</a>
                    </li>
                </c:if>

                <!-- Cart -->
                <c:if test="${sessionScope.acc == null || sessionScope.acc.isAdmin ne 'TRUE'}">
                    <li class="nav-item position-relative ml-3">
                        <a class="nav-link" href="Cart.jsp">
                            <i class="fas fa-shopping-cart fa-lg"></i>
                            <span class="badge-cart"><c:out value="${fn:length(sessionScope.cart.items)}" /></span>
                        </a>
                    </li>
                </c:if>
            </ul>
        </div>
    </div>
</nav>


