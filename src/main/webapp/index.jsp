<link rel="stylesheet" href="css/style.css">

<div class="login-container">

    <h1>Employee Management System</h1>
    <p class="subtitle">Welcome Back! Please login to continue.</p>

    <form action="home" method="post">

        <div class="form-group">
            <label for="username">Username</label>
            <input type="text"
                   id="username"
                   name="username"
                   placeholder="Enter your username"
                   required>
        </div>

        <div class="form-group">
            <label for="password">Password</label>
            <input type="password"
                   id="password"
                   name="password"
                   placeholder="Enter your password"
                   required>
        </div>

        <button type="submit" class="login-btn">
            Sign In
        </button>

    </form>

</div>