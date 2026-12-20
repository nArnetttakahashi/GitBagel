<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>注文状況確認</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景色 */
        text-align: center;
        margin: 20px;
        padding: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像を設定 */
        background-repeat: no-repeat; /* 繰り返しなし */
        background-position: top left; /* 左上に配置 */
        background-size: 150px auto; /* ロゴのサイズを調整 */
    }

    h1 {
        color: black;
        margin-bottom: 20px;
        border-bottom: 2px solid #006400; /* 深緑の下線 */
        padding-bottom: 10px;
    }

    form {
        margin-bottom: 20px;
    }

    input[type="submit"] {
        padding: 10px 20px;
        background-color: #228b22; /* 鮮やかな緑 */
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
        transition: background-color 0.3s ease;
    }

    input[type="submit"]:hover {
        background-color: #98fb98; /* ホバー時に明るいライトグリーン */
    }

    /* リンクをボタン風にスタイル */
    a {
        display: inline-block;
        margin: 10px;
        padding: 10px 20px;
        background-color: #e6ffe6; /* 薄い緑 */
        border: 2px solid #32CD32; /* ライムグリーンのボーダー */
        border-radius: 5px;
        color: #32CD32;
        text-decoration: none;
        transition: all 0.3s ease;
    }

    a:hover {
        background-color: #32CD32; /* ホバー時に濃い緑 */
        color: #fff;
    }

    .order-list-container {
        width: 80%;
        margin: 0 auto;
        background-color: #e6ffe6; /* 薄い緑を採用 */
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    }

    hr {
        border: 0;
        border-top: 1px dotted #ccc; /* ドット罫線 */
        margin: 20px 0;
    }

    p {
        text-align: left;
        color: #555;
        line-height: 1.6;
    }
</style>

</head>
<body>
	<h1>注文状況</h1>
	<form action="Order" method="get">
		<input type="submit" value="更新">
	</form>
		<a href=Main>戻る</a><br>
	<a href="index.jsp">ログアウト</a>
	<div class="order-list-container">

		<c:forEach var="order" items="${orderList }">
			<hr>
			<p>
				オーダー番号：${order.orderNo}<br>
				時間：${order.dateTime}<br>
				お名前:${order.userName }<br>
				お値段: CA$ ${order.price}<br>
				注文内容： ${order.menuName }
				${order.ingredients }<br>
			</p>
		</c:forEach>
	</div>
</body>
</html>