<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>E-LMS</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-white text-gray-800">

    <!-- Header -->
    <header class="flex justify-between items-center px-10 py-5 border-b">
        <h1 class="text-xl font-bold">E-LMS</h1>
        <nav class="hidden md:flex gap-6 text-sm">
            <a href="#" class="hover:text-blue-600">Trang chủ</a>
            <a href="#" class="hover:text-blue-600">Tính năng</a>
            <a href="#" class="hover:text-blue-600">Giá</a>
            <a href="#" class="hover:text-blue-600">Liên hệ</a>
        </nav>
        <div class="flex gap-3">
            <a href="Signin.jsp" class="px-4 py-2 border rounded-lg hover:bg-gray-100">Sign In</a>
            <a href="Signup.jsp" class="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700">Sign Up</a>
        </div>
    </header>

    <!-- Hero Section -->
    <section class="grid grid-cols-1 md:grid-cols-2 px-10 py-20 gap-10 items-center">
        <div>
            <h2 class="text-4xl font-bold leading-snug mb-6">
                Một cách hiệu quả để <br /> quản lý lớp học
            </h2>
            <div class="flex gap-4 mb-6">
                <a href="Signup.jsp" class="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700">Tham gia ngay</a>
            </div>
            <p class="text-sm text-gray-600">
                ✔ Hơn 10,000 lớp học đang sử dụng <br />
                ✔ Hỗ trợ đa nền tảng <br />
                ✔ Được tin tưởng bởi nhiều trường học
            </p>
        </div>
        <div>
            <img src="picture/bandovietnam.png" alt="Vietnam Map" class="w-full max-w-md mx-auto">
        </div>
    </section>

    <!-- Features Section -->
    <section class="px-10 py-16 text-center">
        <h3 class="text-2xl font-bold mb-10">Kho học liệu số khổng lồ</h3>
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            <div class="p-6 shadow-md rounded-lg">Quản lý lớp học dễ dàng</div>
            <div class="p-6 shadow-md rounded-lg">Theo dõi tiến độ học tập</div>
            <div class="p-6 shadow-md rounded-lg">Tích hợp nhiều công cụ</div>
            <div class="p-6 shadow-md rounded-lg">Bảo mật và an toàn dữ liệu</div>
            <div class="p-6 shadow-md rounded-lg">Truy cập mọi lúc mọi nơi</div>
            <div class="p-6 shadow-md rounded-lg">Thống kê chi tiết và trực quan</div>
            <div class="p-6 shadow-md rounded-lg">Quản lý học sinh và giáo viên</div>
            <div class="p-6 shadow-md rounded-lg">Tối ưu hóa trải nghiệm người dùng</div>
        </div>

        <!-- Pagination -->
        <div class="flex justify-center mt-8 gap-2">
            <div class="w-3 h-3 rounded-full bg-blue-600"></div>
            <div class="w-3 h-3 rounded-full bg-gray-300"></div>
            <div class="w-3 h-3 rounded-full bg-gray-300"></div>
            <div class="w-3 h-3 rounded-full bg-gray-300"></div>
            <div class="w-3 h-3 rounded-full bg-gray-300"></div>
        </div>
    </section>

    <!-- Trusted Section -->
    <section class="px-10 py-16 text-center">
        <h3 class="text-xl font-bold mb-6">Đồng hành và tin cậy</h3>
        <div class="flex justify-center gap-8 flex-wrap">
            <div class="w-24 h-12 bg-gray-100 rounded shadow-sm"></div>
            <div class="w-24 h-12 bg-gray-100 rounded shadow-sm"></div>
            <div class="w-24 h-12 bg-gray-100 rounded shadow-sm"></div>
            <div class="w-24 h-12 bg-gray-100 rounded shadow-sm"></div>
            <div class="w-24 h-12 bg-gray-100 rounded shadow-sm"></div>
        </div>
    </section>

    <%@ include file="footer.jsp" %>

</body>
</html>
