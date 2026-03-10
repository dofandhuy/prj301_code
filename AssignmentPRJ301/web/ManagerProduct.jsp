<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Quản lý sản phẩm</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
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
            img {
                max-width: 100px;
                height: auto;
            }
            .card-header {
                background-color: #0d6efd;
                color: white;
            }
            .modal-body input,
            .modal-body textarea,
            .modal-body select {
                margin-bottom: 1rem;
            }

            /* Bo tròn bảng và thêm shadow */
            .table {
                border-radius: 7px;
                overflow: hidden; /* Giữ bo tròn ở các góc */
                background: #fff; /* Nền trắng cho bảng */
                box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
            }

           
            /* Hàng của bảng */
            .table tbody tr:hover {
                background: rgba(0, 78, 146, 0.08); /* Hover nhẹ */
            }



        </style>
    </head>

    <body>
        <jsp:include page="Menu.jsp" />
        <div class="container mt-5">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h2 style="color: #fff; font-style: bold">Danh sách sản phẩm</h2>
                <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addProductModal">+ Thêm</button>
            </div>

            <div class="table-responsive">
                <table class="table table-hover align-middle">
                    <thead class="thead-dark">
                        <tr>
                            <th>ID</th>
                            <th>Tên sản phẩm</th>
                            <th>Màu sắc</th>
                            <th>Kích thước</th>
                            <th>Hình ảnh</th>
                            <th>Giá tiền</th>
                            <th>Thao tác</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listP}" var="o">
                            <tr>
                                <td>${o.id}</td>
                                <td>${o.name}</td>
                                <td>
                                    <c:forEach items="${o.color}" var="c" varStatus="status">
                                        <span>${c.color}<c:if test="${!status.last}">, </c:if></span>
                                    </c:forEach>

                                </td>
                                <td> 
                                    <c:forEach items="${o.size}" var="s" varStatus="status">
                                        <span>${s.size}<c:if test="${!status.last}">, </c:if></span>
                                    </c:forEach>
                                </td>
                                <td><img src="${o.image}" alt="product-img"></td>
                                <td>${o.price} $</td>
                                <td>
                                    <a href="edit?pid=${o.id}" class="btn btn-sm btn-warning">Sửa</a>
                                    <a href="delete?pid=${o.id}" class="btn btn-sm btn-danger">Xoá</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>

            <!-- Add Product Modal -->
            <div class="modal fade" id="addProductModal" tabindex="-1" aria-labelledby="addProductLabel" aria-hidden="true">
                <div class="modal-dialog modal-lg">
                    <div class="modal-content">
                        <form action="add" method="post" enctype="multipart/form-data">
                            <div class="modal-header">
                                <h5 class="modal-title" id="addProductLabel">Add New Product</h5>
                                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                            </div>
                            <div class="modal-body row">
                                <div class="col-md-6">
                                    <label>Product ID</label>
                                    <input type="text" name="product_id" class="form-control">

                                    <label>Category</label>
                                    <select name="category_id" class="form-select">
                                        <option value="0">-- Select Category --</option>
                                        <c:forEach items="${listCC}" var="cat">
                                            <option value="${cat.cid}">${cat.cname}</option>
                                        </c:forEach>
                                    </select>

                                    <label>Product Name</label>
                                    <input type="text" name="product_name" class="form-control">

                                    <label>Price</label>
                                    <input type="number" name="price" class="form-control">
                                </div>

                                <div class="col-md-6">
                                    <label>Size</label>
                                    <input type="text" name="size" class="form-control">

                                    <label>Color</label>
                                    <input type="text" name="color" class="form-control">

                                    <label>Quantity</label>
                                    <input type="number" name="quantity" class="form-control">

                                    <label>Product Image</label>
                                    <input type="file" name="product_img" class="form-control" accept="image/*">
                                </div>

                                <div class="col-12">
                                    <label>Description</label>
                                    <textarea name="describe" class="form-control"></textarea>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                <button type="submit" class="btn btn-primary">Add Product</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>

        </div>
        <jsp:include page="Footer.jsp" /> 
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>

</html>