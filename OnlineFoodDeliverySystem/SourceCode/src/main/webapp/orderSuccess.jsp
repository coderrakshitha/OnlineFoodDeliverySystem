<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Order Success</title>

<style>

body{
    font-family:Arial;
    background:#f4f6f9;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
    margin:0;
}

/* MAIN BOX */
.box{
    background:white;
    padding:50px 60px;
    text-align:center;
    border-radius:18px;
    box-shadow:0 10px 30px rgba(0,0,0,0.15);
    width:400px;
}

/* SUCCESS TITLE */
h1{
    color:#16a34a;
    font-size:32px;
    font-weight:900;
    margin-bottom:15px;
}

/* MESSAGE */
p{
    color:#555;
    font-size:16px;
    margin-bottom:30px;
}

/* BUTTON */
.btn{
    display:inline-block;
    padding:15px 30px;
    background:#f59e0b;
    color:#1f2937;
    font-size:18px;
    font-weight:bold;
    border:none;
    border-radius:10px;
    cursor:pointer;
    text-decoration:none;
    transition:0.3s;
}

/* HOVER EFFECT */
.btn:hover{
    background:#d97706;
    transform:scale(1.05);
}

</style>

</head>

<body>

<div class="box">

    <!-- SUCCESS MESSAGE -->
    <h1>🎉 ORDER PLACED SUCCESSFULLY!</h1>

    <p>Thank you for ordering with FoodHub 🍽<br>
       Your delicious food is being prepared!</p>

    <!-- BACK TO HOME -->
    <a href="restaurant" class="btn">
        Back to Home
    </a>

</div>

</body>
</html>