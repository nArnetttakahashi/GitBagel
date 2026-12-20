<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your order has been completed</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景色 */
        text-align: center;
        margin: 20px;
        padding: 20px;
        /* 必要に応じて背景画像など追加可能 */
    }

    /* 確認メッセージ用 */
    p.message {
        font-size: 18px;
        color: #333;
        margin-bottom: 20px;
    }

    /* ボタン風リンク */
    a, .back-button {
        display: inline-block;
        font-size: 18px;
        color: #32CD32; /* ライムグリーン */
        background-color: #e6ffe6; /* 薄い緑 */
        padding: 10px 20px;
        border: 2px solid #32CD32;
        border-radius: 5px;
        text-decoration: none;
        margin: 10px;
        transition: all 0.3s ease;
    }
    a:hover, .back-button:hover {
        background-color: #32CD32;
        color: #fff;
        border-color: #228B22;
    }

    /* フォーム全体のレイアウト */
    form {
        margin: 10px auto;
        width: 80%;
        max-width: 600px;
    }

    /* 送信ボタン */
    input[type="submit"] {
        padding: 10px 20px;
        background-color: #228b22; /* 鮮やかな緑 */
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
        transition: background-color 0.3s ease;
        margin-bottom: 20px;
    }
    input[type="submit"]:hover {
        background-color: #98fb98; /* ホバー時に明るいライトグリーン */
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
    <p class="message">Thanks! <br>Your order has been through!</p>
    
    <form action="index.jsp" method="post">
        <input type="submit" value="トップページへ">
    </form>    
    <form action="Order" method="get">
        <input type="submit" value="注文状況確認">
    </form>
    <a href="Main" class="back-button">メニューページへ戻る</a><br>
    <a href="Logout" class="back-button" >ログアウト</a>
</body>

</html>