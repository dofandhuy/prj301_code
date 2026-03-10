<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Sign Up</title>
  <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-50 text-gray-800 flex flex-col min-h-screen">

  <!-- Header -->
  <header class="flex items-center p-4 bg-white shadow">
    <a href="Signin.jsp" class="flex items-center text-gray-600 hover:text-blue-600">
      <span class="mr-2">&larr;</span> SIGN IN
    </a>
  </header>

  <!-- Main Content -->
  <main class="flex-1 flex justify-center items-center px-4 py-12">
    <div class="w-full max-w-5xl bg-white shadow-lg rounded-lg p-8">
      <h2 class="text-2xl font-bold text-center mb-6">CREATE A NEW ACCOUNT</h2>

      <!-- Hiển thị thông báo từ Servlet -->
      <c:if test="${not empty mess}">
        <div class="text-red-600 text-center mb-4 font-medium">${mess}</div>
      </c:if>

      <!-- Form đăng ký -->
      <form action="signup" method="post" class="grid grid-cols-1 md:grid-cols-2 gap-8">

        <!-- Cột trái: bắt buộc -->
        <div class="space-y-4">
          <div>
            <label class="block text-sm font-medium">User name *</label>
            <input type="text" name="username" placeholder="Enter your User name"
                   class="w-full border border-teal-400 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-teal-500" required/>
          </div>

          <div>
            <label class="block text-sm font-medium">Email Address *</label>
            <input type="email" name="email" placeholder="Enter your Email Address"
                   class="w-full border border-teal-400 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-teal-500" required/>
          </div>

          <div>
            <label class="block text-sm font-medium">Password *</label>
            <input type="password" name="password" placeholder="Enter your Password"
                   class="w-full border border-teal-400 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-teal-500" required/>
          </div>

          <div>
            <label class="block text-sm font-medium">Confirm password *</label>
            <input type="password" name="confirmPassword" placeholder="Confirm your Password"
                   class="w-full border border-teal-400 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-teal-500" required/>
          </div>

          <div>
            <span class="block text-sm font-medium">I am: *</span>
            <div class="flex space-x-4 mt-2">
              <label><input type="radio" name="role" value="Student" required> Student</label>
              <label><input type="radio" name="role" value="Parent"> Parent</label>
              <label><input type="radio" name="role" value="Teacher"> Teacher</label>
            </div>
          </div>
        </div>

        <!-- Cột phải: không bắt buộc -->
        <div class="space-y-4">
          <div>
            <label class="block text-sm font-medium">Phone number</label>
            <input type="text" name="phone" placeholder="Enter your Phone number"
                   class="w-full border border-teal-400 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-teal-500"/>
          </div>

          <div>
            <label class="block text-sm font-medium">Date of Birth</label>
            <input type="date" name="dob"
                   class="w-full border border-teal-400 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-teal-500"/>
          </div>

          <div>
            <label class="block text-sm font-medium">Sex</label>
            <div class="flex space-x-4 mt-2">
              <label><input type="radio" name="sex" value="Male"> Male</label>
              <label><input type="radio" name="sex" value="Female"> Female</label>
            </div>
          </div>

          <div>
            <label class="block text-sm font-medium">Address</label>
            <input type="text" name="address" placeholder="Enter your Address"
                   class="w-full border border-teal-400 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-teal-500"/>
          </div>
        </div>

        <!-- Button submit (chiếm cả 2 cột) -->
        <div class="md:col-span-2 mt-6 flex justify-center">
          <button type="submit"
                  class="px-8 py-3 bg-teal-500 text-white rounded-full hover:bg-teal-600">
            SIGN UP
          </button>
        </div>

      </form>
    </div>
  </main>

  <!-- Footer -->
  <footer>
    <jsp:include page="footer.jsp"/>
  </footer>

</body>
</html>
