<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vegan menu</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景色 */
        text-align: center;
        margin: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像を設定 */
        background-repeat: no-repeat; /* 繰り返しなし */
        background-position: top left; /* 左上に配置 */
        background-size: 150px auto;
    }
    h1 {
        color: black;
        margin-bottom: 20px;
        border-bottom: 2px solid #006400; /* 見出し下のライトグリーンボーダー */
        padding-bottom: 10px;
    }
    form {
        display: inline-block;
        text-align: left;
        background-color: #fff; /* フォームは白色でクリーンに */
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    }
    input[type="radio"] {
        margin-right: 10px;
    }
    input[type="submit"] {
        display: block;
        margin: 20px auto 0;
        padding: 10px 20px;
        background-color: #228b22; /* 鮮やかな緑（ライムグリーン寄り） */
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
    }
    input[type="submit"]:hover {
        background-color: #98fb98; /* ホバー時に明るいライトグリーンに変化 */
    }
    label {
        cursor: pointer; /* クリック可能なポインター */
    }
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
    <h1>Vegan Menu</h1>
    

    <form action="OrderConfirm" method="post">
        <c:forEach var="vegan" items="${veganList}">
            <h3><input type="radio" id="radio" name="selectedMenu" value="${vegan.menuName}">
            <input type="hidden" name="selectedPrice" Value="${vegan.price }">
           <label for="radio"> ${vegan.menuName} - CA$ ${vegan.price}</label></h3>
             材料：${vegan.meat} ${vegan.cheese} ${vegan.cc} ${vegan.stringTomato} ${vegan.stringEgg} ${vegan.stringRedOni} ${vegan.stringSpinatch} ${vegan.stringLettuce} 
            ${vegan.stringGreenPp} ${vegan.stringPickles} ${vegan.stringCuc} ${vegan.stringBeets} ${vegan.stringCarrots}<br><br>
        </c:forEach>
        <input type="submit" value="送信">
    </form><br>
    <a href="Menu" class="back-button">戻る</a>
</body>
</html>