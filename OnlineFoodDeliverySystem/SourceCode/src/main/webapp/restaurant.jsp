<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import = "java.util.List,com.model.Restaurant" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>FoodHub</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

html{
    scroll-behavior:smooth;
}

body{
    background:#f8fafc;
}

/* ================= NAVBAR ================= */

nav{
    position:fixed;
    top:0;
    width:100%;
    background:#ffffff;
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:18px 60px;
    box-shadow:0 2px 15px rgba(0,0,0,0.08);
    z-index:1000;
}

.logo{
    font-size:32px;
    font-weight:bold;
    color:#0f766e;
}

.nav-links a{
    text-decoration:none;
    margin-left:30px;
    color:#1e293b;
    font-weight:600;
    transition:.3s;
}

.nav-links a:hover{
    color:#0f766e;
}

/* ================= HERO SECTION ================= */

.hero{
    height:100vh;
    background:url('https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=1600')
    center/cover no-repeat;
    display:flex;
    justify-content:center;
    align-items:center;
    text-align:center;
    position:relative;
}

.hero::before{
    content:'';
    position:absolute;
    inset:0;
    background:rgba(0,0,0,0.55);
}

.hero-content{
    position:relative;
    z-index:2;
    color:white;
}

.hero-content h1{
    font-size:70px;
    margin-bottom:15px;
}

.hero-content p{
    font-size:24px;
    margin-bottom:30px;
}

.search-box{
    width:700px;
    max-width:90%;
    padding:18px 25px;
    border:none;
    border-radius:50px;
    outline:none;
    font-size:18px;
}

/* ================= RESTAURANTS ================= */

.restaurants{
    padding:80px 7%;
}

.restaurants h2{
    text-align:center;
    font-size:45px;
    color:#1e293b;
    margin-bottom:50px;
}

.restaurant-grid{
    display:grid;
    grid-template-columns:repeat(3,1fr);
    gap:35px;
}

.card{
    background:white;
    border-radius:22px;
    overflow:hidden;
    box-shadow:0 8px 25px rgba(0,0,0,0.08);
    transition:.3s;
}

.card:hover{
    transform:translateY(-10px);
    box-shadow:0 15px 30px rgba(0,0,0,0.15);
}

.card img{
    width:100%;
    height:250px;
    object-fit:cover;
}

.card-content{
    padding:25px;
}

.card h3{
    font-size:28px;
    color:#1e293b;
    margin-bottom:12px;
}

.rating{
    color:#16a34a;
    font-size:18px;
    font-weight:bold;
    margin-bottom:12px;
}

.description{
    color:#475569;
    font-size:15px;
    line-height:1.6;
    margin-bottom:15px;
}

.info{
    color:#334155;
    font-size:15px;
    margin-bottom:10px;
}

.status{
    color:#16a34a;
    font-size:16px;
    font-weight:bold;
    margin-top:10px;
}

.view-btn{
    width:100%;
    margin-top:18px;
    padding:14px;
    border:none;
    border-radius:12px;
    background:rgb(255, 0, 0);
    color:white;
    font-size:16px;
    font-weight:600;
    cursor:pointer;
    transition:.3s;
}

.view-btn:hover{
    background:rgb(128, 0, 0);
}

/* ================= FOOTER ================= */

footer{
    background:#1e293b;
    color:white;
    text-align:center;
    padding:25px;
    margin-top:50px;
}

/* ================= MOBILE ================= */

@media(max-width:1000px){

.restaurant-grid{
    grid-template-columns:repeat(2,1fr);
}

}

@media(max-width:700px){

.restaurant-grid{
    grid-template-columns:1fr;
}

.hero-content h1{
    font-size:40px;
}

nav{
    padding:15px 20px;
}

}

</style>
</head>

<body>

<nav>
    <div class="logo">🍔 FoodHub</div>

    <div class="nav-links">
        <a href="#">Home</a>
        <a href="register.html">Register</a>
        <a href="login.html">Login</a>
        <a href="viewCart">Cart</a>
    </div>
</nav>

<section class="hero">

    <div class="hero-content">

        <h1>Welcome to FoodHub</h1>

        <p>Discover Delicious Food From Your Favorite Restaurants</p>

        <input type="text"
               class="search-box"
               placeholder="🔍 Search Restaurants...">

    </div>

</section>

<section class="restaurants">

<h2>Restaurants</h2>

<div class="restaurant-grid">

<%
   List<Restaurant> allRestaurants= (List<Restaurant>)request.getAttribute("allRestaurants");
   
   for(Restaurant all:allRestaurants){
%>

<!-- Restaurant 1 -->
<div class="card">
<img src="<%= all.getImageURL() %>>">
<div class="card-content">
<h3><%= all.getRestaurant_name() %>></h3>
<p class="rating">⭐ <%=all.getRating() %>></p>
<p class="description"><%=all.getDescription()%></p>
<p class="info">🍽️ Cuisine : <%=all.getCuisine_type() %>></p>
<p class="info">🕒 Delivery : <%= all.getDelivery_time() %> mins</p>
<p class="info">💰 ₹<%= all.getPrice_for_two() %> for two</p>
<p class="info">📍 <%= all.getAddress() %>></p>
<p class="status">✅ <%= all.isIs_active()%></p>
<a href="callMenu?restaurantid=<%= all.getRestaurant_id()%>">
<button class="view-btn">View Details</button>
</a>
</div>
</div>
<%
   }
%>

</div>

</section>

<footer>
    © 2026 FoodHub | Fresh Food Delivered Fast
</footer>

</body>
</html>