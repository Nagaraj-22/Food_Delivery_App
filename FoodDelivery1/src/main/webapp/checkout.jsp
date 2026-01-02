<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Checkout</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "Segoe UI", Roboto, Arial, sans-serif;
        }

        body {
            background-color: #f4f4f4;
        }

        /* ===== HEADER ===== */
        .header {
            background-color: #e23744;
            color: white;
            padding: 18px;
            text-align: center;
            font-size: 26px;
            font-weight: bold;
        }

        /* ===== CHECKOUT CONTAINER ===== */
        .checkout-container {
            max-width: 700px;
            margin: 40px auto;
            background: #fff;
            border-radius: 14px;
            padding: 30px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.12);
        }

        .section {
            margin-bottom: 25px;
        }

        .section h3,
        .section label {
            font-size: 16px;
            font-weight: 600;
            color: #333;
            margin-bottom: 10px;
            display: block;
        }

        /* ===== ADDRESS ===== */
        textarea {
            width: 100%;
            height: 100px;
            resize: none;
            padding: 12px;
            font-size: 14px;
            border-radius: 10px;
            border: 1px solid #ccc;
            outline: none;
            transition: 0.3s;
        }

        textarea:focus {
            border-color: #e23744;
            box-shadow: 0 0 6px rgba(226,55,68,0.4);
        }

        /* ===== PAYMENT DROPDOWN ===== */
        .payment-select {
            width: 100%;
            padding: 14px;
            font-size: 15px;
            border-radius: 30px;
            border: 1px solid #ccc;
            background-color: #fff;
            cursor: pointer;
            outline: none;
            transition: 0.3s ease;
        }

        .payment-select:focus {
            border-color: #e23744;
            box-shadow: 0 0 6px rgba(226,55,68,0.4);
        }

        /* ===== BUTTON ===== */
        .checkout-btn {
            width: 100%;
            background-color: #e23744;
            color: white;
            border: none;
            padding: 14px;
            font-size: 16px;
            font-weight: bold;
            border-radius: 30px;
            cursor: pointer;
            transition: 0.3s ease;
        }

        .checkout-btn:hover {
            background-color: #c91f2f;
            box-shadow: 0 5px 15px rgba(226,55,68,0.6);
        }
    </style>
</head>

<body>

<div class="header">
    Checkout
</div>

<div class="checkout-container">

    <form action="checkout">

        <!-- DELIVERY ADDRESS -->
        <div class="section">
            <label for="address">Delivery Address</label>
            <textarea id="address" name="address"
                placeholder="Enter your complete delivery address..." required></textarea>
        </div>

        <!-- PAYMENT METHOD -->
        <div class="section">
            <label for="paymentMethod">Payment Method</label>
            <select name="paymentMethod" id="paymentMethod"
                    class="payment-select" required>
                <option value="" disabled selected>Choose payment method</option>
                <option value="Credit Card">Credit Card</option>
                <option value="Debit Card">Debit Card</option>
                <option value="UPI">UPI</option>
                <option value="Net Banking">Net Banking</option>
                <option value="Cash On Delivery">Cash On Delivery</option>
            </select>
        </div>

        <!-- PLACE ORDER BUTTON -->
        <button type="submit" class="checkout-btn">
            Proceed to Pay
        </button>

    </form>

</div>

</body>
</html>
