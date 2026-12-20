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
        background-color: #ccffcc; /* ライトグリーンの背景色 */
        text-align: center;
        margin: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像を設定 */
        background-repeat: no-repeat; /* 繰り返しなし */
        background-position: top left; /* 左上に配置 */
        background-size: 150px auto; /* ロゴのサイズを調整 */
    }
    h1 {
        color: #006600; /* 濃いグリーンの見出し */
        margin-bottom: 20px;
    }
    p {
        font-size: 18px;
        color: #339933; /* やや濃いグリーンの文字色 */
        margin-bottom: 10px;
    }
    form {
        margin: 10px auto;
    }
    input[type="submit"] {
        padding: 10px 20px;
        background-color: #66cc66; /* ライトグリーン系のボタン */
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
    }
    input[type="submit"]:hover {
        background-color: #339933; /* ホバー時に濃いグリーン */
    }
    a {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 20px;
        background-color: #99ff99; /* ライトグリーンのリンクボタン */
        color: white;
        text-decoration: none;
        border-radius: 5px;
        font-size: 16px;
    }
    a:hover {
        background-color: #66cc66; /* ホバー時に濃いグリーン */
    }
</style>
</head>
<body>

	<h2>
		オンラインオーダーページ
	</h2>
	<c:if test="${empty errorMessage}">
	<p>${user.userName }さん、こんにちは。</p>
	</c:if>
	
	<c:if test="${not empty errorMessage}">
    <p style="color:red;"><c:out value="${errorMessage}" /></p>
    <!-- エラーメッセージ表示後、セッションスコープから削除する -->
    <%
        session.removeAttribute("errorMessage");
    %>
</c:if>

	<form action="WholeMenu" method="get">
		<input type="submit" value="Menuから選ぶ">
	</form>
	<form action="BYO" method="get">
		<input type="submit" value="オリジナルのサンドイッチを作る">
	</form>
	<form action = "Order" method = "get">
		<input type = "submit" value = "注文状況を確認する">
	</form>
	<br>
    <a href="Logout" >ログアウト</a>
</body>
</html>