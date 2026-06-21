<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import = "java.util.List,com.model.Menu" %>
    
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>FoodHub Menu</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{
    background:#f4f6f9;
}

/* ================= NAVBAR ================= */

nav{
    background:#1f2937;
    color:white;
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:20px 60px;
    position:sticky;
    top:0;
    z-index:1000;
}

.logo{
    font-size:34px;
    font-weight:bold;
    color:#f59e0b;
}

.nav-links a{
    color:white;
    text-decoration:none;
    margin-left:30px;
    font-weight:600;
    transition:0.3s;
}

.nav-links a:hover{
    color:#f59e0b;
}

/* ================= PAGE TITLE ================= */

.page-title{
    text-align:center;
    padding:40px 0;
}

.page-title h1{
    font-size:42px;
    color:#1f2937;
}

/* ================= MENU GRID ================= */

.menu-section{
    padding:20px 6% 60px;
}

.menu-grid{
    display:grid;
    grid-template-columns:repeat(3,1fr);
    gap:30px;
}

/* ================= CARD ================= */

.menu-card{
    background:white;
    border-radius:20px;
    overflow:hidden;
    box-shadow:0 8px 20px rgba(0,0,0,0.1);
    transition:0.3s;
}

.menu-card:hover{
    transform:translateY(-8px);
    box-shadow:0 15px 30px rgba(0,0,0,0.15);
}

.menu-card img{
    width:100%;
    height:250px;
    object-fit:cover;
}

.card-content{
    padding:20px;
}

.card-content h3{
    font-size:26px;
    color:#1f2937;
    margin-bottom:10px;
}

.rating{
    display:inline-block;
    background:#16a34a;
    color:white;
    padding:6px 12px;
    border-radius:20px;
    font-size:14px;
    margin-bottom:15px;
}

.description{
    color:#64748b;
    line-height:1.6;
    margin-top:15px;
    margin-bottom:15px;
}

.price{
    font-size:22px;
    font-weight:bold;
    color:#dc2626;
    margin-bottom:15px;
}

.add-btn{
    width:100%;
    padding:14px;
    border:none;
    border-radius:10px;
    background:#dc2626;
    color:white;
    font-size:16px;
    font-weight:600;
    cursor:pointer;
    transition:0.3s;
}

.add-btn:hover{
    background:#b91c1c;
}

/* ================= FOOTER ================= */

footer{
    background:#1f2937;
    color:white;
    text-align:center;
    padding:20px;
}

/* ================= RESPONSIVE ================= */

@media(max-width:1000px){

.menu-grid{
    grid-template-columns:repeat(2,1fr);
}

}

@media(max-width:700px){

.menu-grid{
    grid-template-columns:1fr;
}

nav{
    padding:20px;
}

.page-title h1{
    font-size:32px;
}

}

</style>
</head>
<body>

<nav>

<div class="logo">🍽 FoodHub</div>

<div class="nav-links">
<a href="restaurant">Home</a>
<a href="viewCart">Cart</a>
<a href="#">Orders</a>
<a href="#">Profile</a>
</div>

</nav>

<section class="page-title">
<h1>Our Menu</h1>
</section>

<section class="menu-section">

<div class="menu-grid">
<%
    List<Menu> menus=(List<Menu>)request.getAttribute("menus");

    for(Menu menu:menus){
%>

<div class="menu-card">
<img src="<%= menu.getImageURL() %>">
<div class="card-content">
<h3><%= menu.getMenuName() %></h3>
<span class="rating">⭐ <%= menu.getRatings() %></span>
<p class="description"><%= menu.getDescription() %></p>
<div class="price">₹<%= menu.getPrice() %></div>
<form action="addToCart" method="post">

    <input type="hidden"
           name="menuId"
           value="<%= menu.getMenuID() %>">

    <input type="hidden"
           name="restaurantId"
           value="<%= menu.getRestaurantID() %>">

    <button type="submit" class="add-btn">
        Add To Cart
    </button>

</form>
</div>
</div>
<%
    }
%>

</div>

</section>

<footer>
© 2026 FoodHub | Delicious Food Delivered Fast
</footer>

</body>
</html>