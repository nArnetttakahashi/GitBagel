<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Whole menu</title>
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
        width: 300px; /* フォーム全体の幅を設定 */
    }

    input[type="radio"] {
        margin-right: 10px;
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

    p {
        color: red; /* エラーメッセージの色 */
        margin-bottom: 15px;
        font-weight: bold;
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
        background-color: #228B22; /* ホバー時に濃い緑 */
    }

    label {
        cursor: pointer; /* クリック可能なマウスポインター */
    }
</style>
</head>
<body>
    <h1>Our Whole Menu</h1>

    <form action="OrderConfirm" method="post">
    
    <c:if test="${not empty errorMessage}">
    <p style="color:red;"><c:out value="${errorMessage}" /></p>
    <!-- エラーメッセージ表示後、セッションスコープから削除する -->
    <%
        session.removeAttribute("errorMessage");
    %>
</c:if>
        <c:forEach var="menu" items="${menuList}">
            <h3><input type="radio" id="radio" name="selectedMenu" value="${menu.menuName}">
            <input type="hidden" name="selectedPrice" value="${menu.price}">
            <label for="radio">${menu.menuName} - CA$ ${menu.price}</label></h3>
<%--             材料：${menu.meat} ${menu.cheese} ${menu.cc} ${menu.stringTomato} ${menu.stringEgg} ${menu.stringRedOni} ${menu.stringSpinatch} ${menu.stringLettuce} 
            ${menu.stringGreenPp} ${menu.stringPickles} ${menu.stringCuc} ${menu.stringBeets} ${menu.stringCarrots}<br><br> --%>
        </c:forEach>
        <input type="submit" value="送信">
    </form><br>
    <a href="Menu" class="back-button">戻る</a>
</body>
</html>