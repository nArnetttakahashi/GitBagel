<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Veggie menu</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景色 */
        text-align: center;
        margin: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像を設定 */
        background-repeat: no-repeat; /* 繰り返しなし */
        background-position: top left; /* 左上に配置 */
        background-size: 150px auto; /* ロゴのサイズを調整 */
    }
    h1 {
        color: black;
        margin-bottom: 20px;
        border-bottom: 2px solid #006400; /* 下線に深緑 */
        padding-bottom: 10px;
    }
    form {
        display: inline-block;
        text-align: left;
        background-color: white; /* 薄い緑で、全体と被らない爽やかな印象 */
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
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
        background-color: #98fb98; /* ホバー時に明るいライトグリーン */
    }
    label {
        cursor: pointer; /* クリック可能なポインター */
    }
    /* 戻るボタンのスタイル */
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
    <h1>Veggie Menu</h1>

    <form action="OrderConfirm" method="post">
        <c:forEach var="veggie" items="${veggieList}">
            <h3><input type="radio" id="radio" name="selectedMenu" value="${veggie.menuName}">
            <input type="hidden" name="selectedPrice" Value="${veggie.price }">
            <label for="radio">${veggie.menuName} - CA$ ${veggie.price}</label></h3>
            材料：${veggie.meat} ${veggie.cheese} ${veggie.cc} ${veggie.stringTomato} ${veggie.stringEgg} ${veggie.stringRedOni} ${veggie.stringSpinatch} ${veggie.stringLettuce} 
            ${veggie.stringGreenPp} ${veggie.stringPickles} ${veggie.stringCuc} ${veggie.stringBeets} ${veggie.stringCarrots}<br>
        </c:forEach>
        <input type="submit" value="送信">
    </form><br>
    <a href="Menu" class="back-button">戻る</a>
</body>
</html>