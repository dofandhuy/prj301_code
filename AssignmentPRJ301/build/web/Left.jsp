<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>

<style>
    /* Sidebar Card */
    .sidebar-card {
        border: none;
        border-radius: 12px;
        overflow: hidden;
        box-shadow: 0 4px 12px rgba(0,0,0,0.2);
        margin-bottom: 20px;
    }
    .sidebar-card .card-header {
        background: linear-gradient(135deg, #000428, #004e92);
        color: #fff;
        font-weight: bold;
        font-size: 1rem;
    }
    /* Category Links */
    .list-group-item a {
        color: #333;
        font-weight: 500;
        transition: color 0.3s, background 0.3s;
    }
    .list-group-item a:hover {
        color: #ffd166;
        background: rgba(0, 78, 146, 0.1);
    }
    /* Newest Product */
    .newest-img {
        border-radius: 8px;
        margin-bottom: 10px;
    }
    .price-tag {
        color: #ffd166;
        font-weight: bold;
        font-size: 1.1rem;
    }
    .btn-custom {
        background: #004e92;
        color: #fff;
        border-radius: 20px;
        padding: 5px 15px;
        font-size: 0.9rem;
        transition: all 0.3s;
    }
    .btn-custom:hover {
        background: #ffd166;
        color: #000;
    }
</style>

<!-- Sidebar Column -->
<div class="col-lg-3 col-md-4 mb-4">

    <!-- Categories Card -->
    <div class="card sidebar-card">
        <div class="card-header">
            <i class="fas fa-th-list"></i> Categories
        </div>
        <ul class="list-group list-group-flush">
            <c:forEach items="${listCC}" var="o">
                <li class="list-group-item">
                    <a href="category?cid=${o.cid}" class="text-decoration-none">
                        ${o.cname}
                    </a>
                </li>
            </c:forEach>
        </ul>
    </div>

    <!-- Newest Product Card -->
    <div class="card sidebar-card">
        <div class="card-header">
            <i class="fas fa-star"></i> Newest Product
        </div>
        <div class="card-body">
            <img src="${p.image}" class="img-fluid newest-img" alt="Product Image">
            <h5 class="card-title mb-1">${p.name}</h5>
            <p class="card-text small text-muted">${p.description}</p>
            <p class="price-tag">${p.price} $</p>
            <a href="detail?product_id=${p.id}" class="btn btn-custom">Xem chi tiết</a>
        </div>
    </div>

</div>
