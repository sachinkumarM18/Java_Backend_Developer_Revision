<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Order Details - Zepto</title>
<style>
* {
	box-sizing: border-box;
	margin: 0;
	padding: 0;
	font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto,
		Helvetica, Arial, sans-serif;
}

body {
	background-color: #f6f2ff; /* Soft purple tint */
	display: flex;
	justify-content: center;
	align-items: center;
	min-height: 100vh;
	padding: 20px;
}

.card {
	background: #ffffff;
	width: 100%;
	max-width: 440px;
	padding: 36px 28px;
	border-radius: 16px;
	box-shadow: 0 10px 25px rgba(59, 0, 106, 0.08);
}

.header {
	text-align: center;
	margin-bottom: 24px;
}

.brand {
	font-size: 32px;
	font-weight: 800;
	color: #3b006a; /* Zepto deep purple */
	letter-spacing: -1px;
	margin-bottom: 4px;
}

.tagline {
	font-size: 13px;
	font-weight: 600;
	color: #ff3269; /* Zepto pink/coral accent */
	text-transform: uppercase;
	letter-spacing: 0.5px;
}

h2 {
	font-size: 20px;
	color: #1f1f1f;
	margin-bottom: 20px;
	font-weight: 700;
	text-align: center;
}

.details-box {
	background-color: #faf8fc;
	border: 1px solid #ede6f5;
	border-radius: 12px;
	padding: 18px;
	margin-bottom: 20px;
}

.detail-row {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 12px 0;
	border-bottom: 1px solid #ede6f5;
}

.detail-row:last-child {
	border-bottom: none;
	padding-bottom: 0;
}

.detail-row:first-child {
	padding-top: 0;
}

.label {
	font-size: 14px;
	color: #666666;
	font-weight: 500;
}

.value {
	font-size: 14px;
	color: #1f1f1f;
	font-weight: 600;
	text-align: right;
}

.badge {
	background-color: #f0e6fa;
	color: #3b006a;
	padding: 4px 12px;
	border-radius: 20px;
	font-size: 13px;
	font-weight: 700;
}

.badge-payment {
	background-color: #e6f7ed;
	color: #0d8a3e;
}

.message-box {
	background-color: #fff0f4;
	border-left: 4px solid #ff3269;
	color: #3b006a;
	padding: 14px 16px;
	border-radius: 8px;
	font-size: 14px;
	font-weight: 500;
	line-height: 1.4;
	margin-bottom: 24px;
}

.btn-back {
	display: block;
	width: 100%;
	text-align: center;
	background-color: #ff3269;
	color: #ffffff;
	text-decoration: none;
	padding: 14px;
	border-radius: 10px;
	font-size: 15px;
	font-weight: 600;
	transition: background-color 0.2s, transform 0.1s;
}

.btn-back:hover {
	background-color: #e62559;
}

.btn-back:active {
	transform: scale(0.98);
}
</style>
</head>
<body>

	<div class="card">
		<div class="header">
			<div class="brand">zepto</div>
			<div class="tagline">Groceries in 10 minutes</div>
		</div>

		<h2>Order Details</h2>

		<div class="details-box">
			<div class="detail-row">
				<span class="label">Order ID</span> <span class="value">${orderResponse.orderId}</span>
			</div>
			<div class="detail-row">
				<span class="label">Order Number</span> <span class="value">${orderResponse.orderNumber}</span>
			</div>
			<div class="detail-row">
				<span class="label">Order Status</span> <span class="value"><span
					class="badge">${orderResponse.orderStatus}</span></span>
			</div>
			<div class="detail-row">
				<span class="label">Payment Status</span> <span class="value"><span
					class="badge badge-payment">${orderResponse.paymentStatus}</span></span>
			</div>
		</div>

		<div class="message-box">${orderResponse.message}</div>

		<a href="javascript:history.back()" class="btn-back">Track Another
			Order</a>
	</div>

</body>
</html>
