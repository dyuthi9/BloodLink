<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BloodLink | Blood Donor Management</title>
<link rel="stylesheet" href="style.css?v=2">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <link rel="stylesheet" href="bloodlink.css?v=1">
</head>

<body>

    <!-- Navigation Bar -->
    <header class="navbar">

        <a href="index.jsp" class="logo">
            <span class="logo-icon"><i class="fas fa-droplet"></i></span>
            <span class="logo-text">BloodLink<small>Donate &middot; Connect &middot; Save Lives</small></span>
        </a>

        <nav>
            <a href="index.jsp" class="active">
                <i class="fas fa-house"></i> Home
            </a>

            <a href="SearchDonorServlet">
                <i class="fas fa-magnifying-glass"></i> Search Donors
            </a>

          

            <a href="admin-login.jsp">
                <i class="fas fa-briefcase-medical"></i> Admin
            </a>
        </nav>

        <a href="login.jsp" class="profile">
            <i class="fas fa-user"></i>
        </a>

    </header>


    <!-- Hero Section -->
    <main class="hero">

        <!-- Left Content -->
        <section class="hero-content">

            <div class="tag">
                <span></span>
                EMERGENCY NETWORK
            </div>

            <h1>
                A Drop of Blood&hellip;<br>
                <span>A Lifetime of Hope</span>
            </h1>

            <p>
                Be a blood donor and help someone in need.
                Together we can save lives.
            </p>

            <div class="hero-buttons">

                <a href="register.jsp" class="primary-btn">
                    <i class="far fa-heart"></i>
                    Donate Now
                </a>

                <a href="SearchDonorServlet" class="secondary-btn">
                    <i class="fas fa-magnifying-glass"></i>
                    Find a Donor
                    <i class="fas fa-arrow-right"></i>
                </a>

            </div>

            
        </section>


        <!-- Right Illustration -->
        <section class="hero-image">

            <div class="verified-badge">
                <div class="verified-icon">
                    <i class="fas fa-shield-heart"></i>
                </div>

                <div>
                    <strong>100% Verified</strong>
                    <small>DONOR PROFILES</small>
                </div>
            </div>

            <div class="illustration">

                <svg viewBox="0 0 400 380" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Blood drop held in a hand">
  <defs>
    <linearGradient id="bl-drop" x1="0" y1="0" x2="1" y2="1"><stop offset="0" stop-color="#e8132f"/><stop offset="1" stop-color="#7a0016"/></linearGradient>
    <linearGradient id="bl-hand" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#ffe2d6"/><stop offset="1" stop-color="#f6b9a8"/></linearGradient>
  </defs>
  <path d="M10 250 H95 L115 205 L140 290 L165 235 L185 250 H230" fill="none" stroke="#c8102e" stroke-width="4" stroke-linecap="round" stroke-linejoin="round" opacity=".55"/>
  <path d="M200 25 C200 25 108 135 108 205 a92 92 0 0 0 184 0 C292 135 200 25 200 25Z" fill="url(#bl-drop)"/>
  <path d="M150 190 C150 160 168 135 185 112" fill="none" stroke="#fff" stroke-width="7" stroke-linecap="round" opacity=".35"/>
  <rect x="186" y="172" width="28" height="68" rx="5" fill="#fff"/><rect x="166" y="192" width="68" height="28" rx="5" fill="#fff"/>
  <path d="M40 315 C85 285 140 300 200 300 C260 300 315 285 360 315 C330 360 265 372 200 372 C135 372 70 360 40 315Z" fill="url(#bl-hand)"/>
  <path d="M120 300 C150 318 250 318 280 300" fill="none" stroke="#e79a86" stroke-width="3" stroke-linecap="round"/>
  <path d="M335 70 c0-14 22-14 22 2 c0-16 22-16 22 0 c0 16-22 30-22 30 s-22-14-22-32z" fill="#e8132f" opacity=".75"/>
</svg>

            </div>

        </section>

    </main>


    <!-- Bottom message -->
    <footer>
        <p>Every drop counts. Every donor matters. <span>&hearts;</span></p>
    </footer>

</body>
</html>
