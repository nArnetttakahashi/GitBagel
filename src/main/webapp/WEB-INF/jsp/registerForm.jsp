<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ユーザー登録</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f9f9f9;
        text-align: center;
        margin: 0;
        padding: 20px;
    }
    h1, p {
        color: #333;
        margin-bottom: 20px;
    }
    p {
        font-size: 18px;
    }
    .error-message {
        color: red;
        font-size: 16px;
        margin-bottom: 20px;
    }
    form {
        display: inline-block;
        text-align: left;
        background-color: #fff;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    }
    input[type="text"], input[type="password"] {
        width: 100%;
        padding: 8px;
        margin-bottom: 10px;
        border: 1px solid #ccc;
        border-radius: 4px;
    }
    input[type="submit"] {
        display: block;
        margin: 20px auto;
        padding: 10px 20px;
        background-color: #007BFF;
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
    }
    input[type="submit"]:hover {
        background-color: #0056b3;
    }
</style>
</head>
<body>
<c:if test="${not empty errorMessage}">
    <p style="color:red;"><c:out value="${errorMessage}" /></p>
</c:if>
<p>ユーザー登録</p>
	<form action="Register" method="post">
		ユーザー名:<input type="text" name="userName"><br>
		パスワード:<input type="password" name="pass"><br>
		メールアドレス:<input type="text" name="mail"><br>
		<input type="submit" value="確認">
	</form>
	    <a href="index.jsp">トップへ戻る</a>
</body>
</html>