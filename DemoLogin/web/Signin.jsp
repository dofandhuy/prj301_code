<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Login Page</title>
        <script src="https://cdn.tailwindcss.com"></script>
        <script>
            function validateForm() {
                let email = document.getElementById("email").value.trim();
                let password = document.getElementById("password").value.trim();

                if (email === "" || password === "") {
                    alert("Vui lòng nhập đầy đủ email và mật khẩu!");
                    return false;
                }

                // Regex email chuẩn
                let emailRegex = /^[\w._%+-]+@[\w.-]+\.[A-Za-z]{2,6}$/;
                if (!emailRegex.test(email)) {
                    alert("Email không hợp lệ!");
                    return false;
                }

                if (password.length < 6) {
                    alert("Mật khẩu phải có ít nhất 6 ký tự!");
                    return false;
                }
                return true;
            }
        </script>
    </head>
    <body class="bg-white text-gray-800 flex flex-col min-h-screen">

        <!-- Header -->
        <header class="flex justify-between items-center p-4">
            <a href="HomePage.jsp" class="flex items-center space-x-2 text-gray-700 hover:text-blue-600">
                <span>&larr;</span>
                <span>HOME</span>
            </a>
        </header>

        <!-- Nội dung chính -->
        <main class="flex flex-1 justify-center items-center">
            <div class="grid grid-cols-1 md:grid-cols-2 gap-8 p-6 w-full max-w-4xl">

                <!-- Form login -->
                <div class="flex flex-col justify-center">
                    <h2 class="text-2xl font-bold mb-2">SIGN IN</h2>
                    <p class="text-sm mb-4">Don't have an account? 
                        <a href="Signup.jsp" class="text-blue-600">Sign up</a>
                    </p>

                    <form action="signin" method="post" 
                          class="space-y-4"
                          onsubmit="return validateForm()">   <!-- check client-side -->

                        <div>
                            <label for="email" class="block text-sm font-medium">Email</label>
                            <input type="text" id="email" name="email"
                                   value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>"
                                   class="w-full px-3 py-2 rounded-md border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"/>
                        </div>

                        <div>
                            <label for="password" class="block text-sm font-medium">Password</label>
                            <input type="password" id="password" name="password"
                                   class="w-full px-3 py-2 rounded-md border border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"/>
                        </div>

                        <a href="forgotPassword.jsp" class="text-sm text-gray-500">Forgot Password?</a>

                        <button type="submit" 
                                class="w-full py-2 rounded-full bg-blue-600 text-white hover:bg-blue-700">
                            SIGN IN
                        </button>

                        <!-- hiển thị lỗi từ backend -->
                        <p class="text-red-500 text-sm">
                            ${mess}
                        </p>
                    </form>
                </div>

                <!-- Ảnh minh họa -->
                <div class="hidden md:flex justify-center items-center">
                    <img src="picture/classroom.png" alt="Classroom" class="rounded-lg shadow-lg">
                </div>
            </div>
        </main>

        <!-- Footer -->
        <footer>
            <jsp:include page="footer.jsp"/>
        </footer>

    </body>
</html>
