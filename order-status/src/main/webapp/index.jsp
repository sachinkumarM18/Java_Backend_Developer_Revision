<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Zepto Order Status</title>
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
	max-width: 400px;
	padding: 36px 28px;
	border-radius: 16px;
	box-shadow: 0 10px 25px rgba(59, 0, 106, 0.08);
	text-align: center;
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
	margin-bottom: 24px;
}

h2 {
	font-size: 20px;
	color: #1f1f1f;
	margin-bottom: 20px;
	font-weight: 600;
}

.form-group {
	text-align: left;
	margin-bottom: 20px;
}

label {
	display: block;
	font-size: 14px;
	font-weight: 500;
	color: #4a4a4a;
	margin-bottom: 8px;
}

input[type="text"] {
	width: 100%;
	padding: 14px 16px;
	border: 1.5px solid #e0d6eb;
	border-radius: 10px;
	font-size: 15px;
	color: #1f1f1f;
	transition: border-color 0.2s, box-shadow 0.2s;
	outline: none;
}

input[type="text"]:focus {
	border-color: #3b006a;
	box-shadow: 0 0 0 3px rgba(59, 0, 106, 0.1);
}

input[type="submit"] {
	width: 100%;
	background-color: #ff3269; /* Zepto vibrant CTA pink */
	color: #ffffff;
	border: none;
	padding: 14px;
	border-radius: 10px;
	font-size: 16px;
	font-weight: 600;
	cursor: pointer;
	transition: background-color 0.2s, transform 0.1s;
}

input[type="submit"]:hover {
	background-color: #e62559;
}

input[type="submit"]:active {
	transform: scale(0.98);
}
</style>
</head>
<body>

	<div class="card">
		<div class="brand">zepto</div>
		<div class="tagline">Groceries in 10 minutes</div>

		<h2>Hello World!</h2>

		<form action="orderStatus" method="get">
			<div class="form-group">
				<label for="orderId">Order ID</label> <input type="text"
					id="orderId" name="orderId" placeholder="e.g., ZPT123456" required>
			</div>
			<input type="submit" value="Check Order Status">
		</form>
	</div>

</body>
</html>
