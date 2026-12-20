<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Rocky Mountain Bagel</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0;
        text-align: center;
        margin: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像を設定 */
        background-repeat: no-repeat; /* 繰り返しなし */
        background-position: top left; /* 左上に配置 */
        background-size: 150px auto; /* ロゴのサイズを調整 */
    }
    h1 {
        color: #333;
        text-align: center;
    }
    p {
        color: red;
        text-align: center;
        font-weight: bold;
    }
    form {
        width: 300px;
        margin: 0 auto;
        background-color: #fff;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    }
    table {
        width: 100%;
        margin-bottom: 10px;
    }
    th {
        text-align: left;
        padding-bottom: 5px;
    }
    td {
        padding-bottom: 5px;
    }
    input[type="text"], input[type="password"], input[type="submit"] {
        width: 100%;
        padding: 8px;
        border: 1px solid #ccc;
        border-radius: 4px;
    }
    input[type="submit"] {
        background-color: #228b22;
        color: white;
        cursor: pointer;
    }
    input[type="submit"]:hover {
        background-color: #98fb98;
    }
    a {
        display: block;
        text-align: center;
        margin-top: 10px;
        color: #228b22;
        text-decoration: none;
    }
    a:hover {
        text-decoration: underline;
    }
</style>
</head>
<body>
	<h1>Rocky Mountain Bagelへようこそ</h1>
	<c:if test="${error}">
	<p>ユーザー名またはパスワードが間違っています</p>
	<!-- セッションスコープの破棄 -->
	<%
	session.invalidate();
	%>
	</c:if>
	<form action="Login" method="post">
		<table>
			<tr>
				<th>ユーザー名</th>
				<td><input type="text" name="userName"></td>
			</tr>
			<tr>
				<th>パスワード</th>
				<td><input type="password" name="pass"></td>
			</tr>
		</table>
		<input type="submit" value="ログイン">
	</form>
	<a href="Register">新規ユーザー登録</a>
<!-- 	<a href="updateController">登録内容を変更する(未実装)</a> -->
</body>
</html>