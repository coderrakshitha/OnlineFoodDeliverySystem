<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List,com.model.Cart,com.model.User" %>

<%
User u = (User) request.getAttribute("user");
List<Cart> cartList = (List<Cart>) request.getAttribute("cartList");

double total = 0;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, sans-serif;
}

body{
    background:#f5f5f5;
    padding:30px;
}

.container{
    max-width:1200px;
    margin:auto;
    display:flex;
    gap:25px;
}

/* LEFT SIDE */

.checkout-box{
    flex:2;
    background:#fff;
    padding:30px;
    border-radius:15px;
    box-shadow:0 2px 10px rgba(0,0,0,0.1);
}

.checkout-box h2{
    margin-bottom:25px;
}

.form-group{
    margin-bottom:20px;
}

.form-group label{
    display:block;
    margin-bottom:8px;
    font-weight:600;
}

.form-group input,
.form-group textarea,
.form-group select{
    width:100%;
    padding:12px;
    border:1px solid #ccc;
    border-radius:8px;
    font-size:15px;
}

.form-group textarea{
    height:100px;
    resize:none;
}

.btn{
    width:100%;
    padding:14px;
    background:#000;
    color:white;
    border:none;
    border-radius:8px;
    font-size:16px;
    cursor:pointer;
}

.btn:hover{
    background:#333;
}

/* RIGHT SIDE */

.summary-box{
    flex:1;
    background:#fff;
    padding:25px;
    border-radius:15px;
    box-shadow:0 2px 10px rgba(0,0,0,0.1);
    height:fit-content;
}

.summary-box h3{
    margin-bottom:20px;
}

.item{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:18px;
}

.item-left{
    display:flex;
    align-items:center;
    gap:12px;
}

.item-left img{
    width:60px;
    height:60px;
    border-radius:8px;
    object-fit:cover;
}

.item-info{
    display:flex;
    flex-direction:column;
}

.item-name{
    font-weight:bold;
}

.qty{
    color:gray;
    font-size:14px;
}

.price{
    font-weight:bold;
}

.total{
    border-top:1px solid #ddd;
    margin-top:15px;
    padding-top:15px;
    font-size:20px;
    font-weight:bold;
}

@media(max-width:768px){

    .container{
        flex-direction:column;
    }

}

</style>

</head>

<body>

<div class="container">

    <!-- LEFT SECTION -->
    <div class="checkout-box">

        <h2>Checkout</h2>

        <form action="placeOrder" method="post">

            <div class="form-group">
                <label>Full Name</label>
                <input type="text"
                       value="<%= u.getUser_name() %>"
                       readonly>
            </div>

            <div class="form-group">
                <label>Email</label>
                <input type="text"
                       value="<%= u.getEmail() %>"
                       readonly>
            </div>

            <div class="form-group">
                <label>Shipping Address</label>
                <textarea name="address" required></textarea>
            </div>

            <div class="form-group">
                <label>Payment Method</label>
                <select name="paymentMode">
                    <option>Cash On Delivery</option>
                    <option>UPI</option>
                    <option>Credit Card</option>
                    <option>Debit Card</option>
                </select>
            </div>

            <button type="submit" class="btn">
                Place Order
            </button>

    </div>

    <!-- RIGHT SECTION -->
    <div class="summary-box">

        <h3>Order Summary</h3>

        <%
        if(cartList != null){

            for(Cart c : cartList){

                double itemTotal = c.getPrice() * c.getQuantity();
                total += itemTotal;
        %>

        <div class="item">

            <div class="item-left">

                <img src="<%= c.getImageURL() %>">

                <div class="item-info">
                    <span class="item-name">
                        <%= c.getMenuName() %>
                    </span>

                    <span class="qty">
                        Qty : <%= c.getQuantity() %>
                    </span>
                </div>

            </div>

            <span class="price">
                ₹<%= itemTotal %>
            </span>

        </div>

        <%
            }
        }
        %>

        <div class="total">
            Total: ₹<%= total %>
        </div>

    </div>

    </form>

</div>

</body>
</html>