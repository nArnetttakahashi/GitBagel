<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bagel with meat menu</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景色 */
        text-align: center;
        margin: 20px;
        padding: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像 */
        background-repeat: no-repeat;
        background-position: top left;
        background-size: 150px auto;
    }
    h1 {
        color: black;
        margin-bottom: 20px;
        border-bottom: 2px solid #006400; /* 深緑の下線 */
        padding-bottom: 10px;
    }
    form {
        display: inline-block;
        text-align: left;
        background-color: white; /* 薄い緑で爽やかに */
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        margin-top: 20px;
    }
    input[type="radio"] {
        margin: 10px 0;
    }
    input[type="submit"] {
        display: block;
        margin: 20px auto;
        padding: 10px 20px;
        background-color: #228b22; /* 鮮やかな緑 */
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
    }
    input[type="submit"]:hover {
        background-color: #98fb98; /* ホバー時は明るいライトグリーン */
    }
    label {
        cursor: pointer; /* クリック可能なポインター */
    }
    /* 戻るボタン専用のスタイル */
    a.back-button {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 20px;
        background-color: #32CD32; /* ライムグリーン */
        color: white;
        text-decoration: none;
        border-radius: 5px;
        font-size: 16px;
    }
    a.back-button:hover {
        background-color: #228B22; /* ホバー時に濃い緑色 */
    }
</style>
</head>
<body>
    <h1>Bagel with Meat </h1>
	<form action="OrderConfirm" method="post">
		<c:forEach var="meat" items="${meatList}">
			<h3><input type="radio" id ="radio" name="selectedMenu" value="${meat.menuName}">
			<input type="hidden" name="selectedPrice" Value="${meat.price }">
        <label for="radio">${meat.menuName} - CA$ ${meat.price}</label></h3>
        材料：${meat.meat} ${meat.cheese} ${meat.cc} ${meat.stringTomato} ${meat.stringEgg} ${meat.stringRedOni} ${meat.stringSpinatch} ${meat.stringLettuce} 
            ${meat.stringGreenPp} ${meat.stringPickles} ${meat.stringCuc} ${meat.stringBeets} ${meat.stringCarrots}<br><br>
		</c:forEach>
		<input type="submit" value="送信">
	</form><br>
    <a href="Menu" class="back-button">戻る</a>
</body>
</html>