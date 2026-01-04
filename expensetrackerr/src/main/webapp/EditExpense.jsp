<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="EditExpense" method="post">
<label for="amount">Amount</label>
		 <input type="Number" name="amount" id="amount"  placeholder="enter amount">
		 <br>
		<label for="date">Date</label>
		 <input type="date" name="date"	id="date" placeholder="Enter date like yyyy-mm-dd">
		  <br>
		  <label for="category">Choose category</label> <select id="category" name="category">
			<option value="">Select</option>
			<option value="food">Food & Groceries</option>
			<option value="travel">Travel</option>
			<option value="shopping">Shopping</option>
			<option value="bills">Electricity / Water Bills</option>
			<option value="health">Health & Fitness</option>
			<option value="education">Education</option>
			<option value="entertainment">Entertainment</option>
			<option value="others">Others</option>
		</select>
		 <br>
		 <label for="about">Info</label>
		  <input type="text" name="about"id="about" placeholder="About expenses">
		   <br>
		   
		<button type="submit">submit</button>
		</form>
</body>
</html>