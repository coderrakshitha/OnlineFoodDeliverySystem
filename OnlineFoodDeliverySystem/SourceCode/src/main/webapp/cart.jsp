<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List,com.model.Cart" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart</title>

<style>

/* PAGE */
body{
    margin:0;
    font-family:Arial;
    background:#f4f6f9;
}

/* HEADER */
.header{
    background:#1f2937;
    color:white;
    padding:20px;
    text-align:center;
    font-size:26px;
    font-weight:bold;
}

/* CONTAINER */
.container{
    width:65%;
    margin:auto;
    padding-top:25px;
}

/* CART CARD */
.cart-item{
    display:flex;
    align-items:center;
    justify-content:space-between;
    background:white;
    padding:25px;
    margin-bottom:18px;
    border-radius:18px;
    box-shadow:0 6px 18px rgba(0,0,0,0.1);
    min-height:160px;
}

/* IMAGE */
.cart-item img{
    width:140px;
    height:120px;
    object-fit:cover;
    border-radius:12px;
}

/* LEFT */
.left{
    display:flex;
    align-items:center;
    gap:20px;
    flex:2;
}

/* DETAILS */
.details h3{
    margin:0;
    font-size:22px;
    color:#1f2937;
}

.details p{
    margin:6px 0;
    color:#555;
}

/* MIDDLE */
.middle{
    text-align:center;
    flex:1;
}

.price{
    color:#16a34a;
    font-size:18px;
    font-weight:bold;
}

.total-item{
    margin-top:6px;
    font-size:15px;
}

/* QTY BUTTONS */
.qty-box{
    display:flex;
    align-items:center;
    justify-content:center;
    gap:10px;
    margin-top:10px;
}

.qty-btn{
    width:32px;
    height:32px;
    border:none;
    background:#1f2937;
    color:white;
    font-size:18px;
    border-radius:6px;
    cursor:pointer;
    transition:0.2s;
}

.qty-btn:hover{
    background:#374151;
}

.qty{
    font-size:18px;
    font-weight:bold;
}

/* RIGHT REMOVE */
.right{
    flex:0.5;
    text-align:right;
}

.remove-btn{
    background:#dc2626;
    color:white;
    border:none;
    padding:10px 14px;
    border-radius:8px;
    cursor:pointer;
    font-weight:bold;
    transition:0.3s;
}

.remove-btn:hover{
    background:#b91c1c;
}

/* TOTAL */
.total{
    text-align:right;
    font-size:22px;
    font-weight:bold;
    margin-top:25px;
    padding:18px;
    background:white;
    border-radius:10px;
}

/* EMPTY */
.empty{
    text-align:center;
    font-size:22px;
    margin-top:50px;
    color:gray;
}

.back-btn{
    float:right;
    background:#f59e0b;
    color:#1f2937;
    border:none;
    padding:10px 15px;
    border-radius:8px;
    font-weight:bold;
    cursor:pointer;
    transition:0.3s;
}

.back-btn:hover{
    background:#d97706;
}
.order-section{
    text-align:right;
    margin-top:15px;
}

.order-btn{
    background:#16a34a;
    color:white;
    border:none;
    padding:12px 18px;
    font-size:16px;
    font-weight:bold;
    border-radius:8px;
    cursor:pointer;
    transition:0.3s;
}

.order-btn:hover{
    background:#15803d;
}

</style>

</head>

<body>

<div class="header">
    🛒 My Cart

    <a href="callMenu?restaurantid=<%= session.getAttribute("restaurantid") %>">
        <button class="back-btn">⬅ Back to Menu</button>
    </a>
</div>

<div class="container">

<%
List<Cart> cartList = (List<Cart>) request.getAttribute("cartList");

double total = 0;

if(cartList != null && !cartList.isEmpty()){

    for(Cart c : cartList){

        double itemTotal = c.getPrice() * c.getQuantity();
        total += itemTotal;
%>

<div class="cart-item">

    <!-- LEFT -->
    <div class="left">
        <img src="<%= c.getImageURL() %>">

        <div class="details">
            <h3><%= c.getMenuName() %></h3>
            <p>Quantity: <%= c.getQuantity() %></p>
        </div>
    </div>

    <!-- MIDDLE -->
    <div class="middle">
        <div class="price">₹ <%= c.getPrice() %></div>
        <div class="total-item">Total: ₹ <%= itemTotal %></div>

        <!-- QTY CONTROLS -->
        <div class="qty-box">

            <a href="decreaseQty?cartId=<%= c.getCartId() %>">
                <button class="qty-btn">-</button>
            </a>

            <span class="qty"><%= c.getQuantity() %></span>

            <a href="increaseQty?cartId=<%= c.getCartId() %>">
                <button class="qty-btn">+</button>
            </a>

        </div>
    </div>

    <!-- RIGHT -->
    <div class="right">
        <a href="removeFromCart?cartId=<%= c.getCartId() %>">
            <button class="remove-btn">Remove</button>
        </a>
    </div>

</div>

<%
    }
%>

<div class="total">
Grand Total: ₹ <%= total %>
</div>

<div class="order-section">
    <a href="checkout">
        <button class="order-btn">Order Now</button>
    </a>
</div>

<%
}else{
%>

<div class="empty">
Your cart is empty 🛒
</div>

<%
}
%>

</div>

</body>
</html>