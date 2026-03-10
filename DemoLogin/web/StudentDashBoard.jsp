<%-- 
    Document   : StudentDashBoard
    Created on : Sep 26, 2025, 9:21:23 AM
    Author     : doanh
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="flex flex-col min-h-screen bg-white text-gray-800">

    <!-- Header -->
    <header class="flex justify-between items-center p-4 shadow">
        <h1 class="text-xl font-bold">Dashboard</h1>
        <div class="flex items-center gap-4">
            <button class="p-2 rounded-full hover:bg-gray-200">
                <span>🔔</span>
            </button>
            <button class="p-2 rounded-full hover:bg-gray-200">
                <span>👤</span>
            </button>
        </div>
    </header>

    <div class="flex flex-1">

        <!-- Sidebar -->
        <aside class="w-64 bg-gray-50 p-4 border-r">
            <nav class="space-y-2">
                <a href="#" class="block p-2 rounded hover:bg-gray-200">Dashboard</a>
                <a href="#" class="block p-2 rounded hover:bg-gray-200">Assignment</a>
                <a href="#" class="block p-2 rounded hover:bg-gray-200">Grade</a>
                <a href="#" class="block p-2 rounded hover:bg-red-200 text-red-600">Logout</a>
            </nav>
        </aside>

        <!-- Main Content -->
        <main class="flex-1 p-6">
            <!-- Search & Enroll -->
            <div class="flex justify-between items-center mb-4">
                <input type="text" placeholder="Search" class="border p-2 rounded w-1/3">
                <select class="border p-2 rounded">
                    <option>Sort Class</option>
                </select>
                <button class="bg-green-500 text-white px-4 py-2 rounded hover:bg-green-600">+ Enroll class</button>
            </div>

            <!-- Table -->
            <div class="overflow-x-auto">
                <table class="min-w-full border border-gray-200">
                    <thead class="bg-gray-100">
                        <tr>
                            <th class="border px-4 py-2 text-left">Class Name</th>
                            <th class="border px-4 py-2">Student</th>
                            <th class="border px-4 py-2">Lesson</th>
                            <th class="border px-4 py-2">Assignment</th>
                            <th class="border px-4 py-2">Document</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr class="hover:bg-gray-50">
                            <td class="border px-4 py-2">Teen 1</td>
                            <td class="border px-4 py-2 text-center">41</td>
                            <td class="border px-4 py-2 text-center">8</td>
                            <td class="border px-4 py-2 text-center">5</td>
                            <td class="border px-4 py-2 text-center">10</td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </main>
    </div>

    <!-- Footer -->
    <jsp:include page="footer.jsp" />

</body>
</html>

