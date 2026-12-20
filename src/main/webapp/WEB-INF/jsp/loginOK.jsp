<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Rocky Mountain Bagel Co オンラインオーダー</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #ccffcc; /* ライトグリーンの背景色 */
        text-align: center;
        margin: 0;
        padding: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像を設定 */
        background-repeat: no-repeat; /* 繰り返しなし */
        background-position: top left; /* 左上に配置 */
        background-size: 150px auto;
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
    a {
        display: inline-block;
        padding: 10px 20px;
        background-color: #66cc66; /* ライトグリーン系のボタン */
        color: white;
        text-decoration: none;
        border-radius: 5px;
        font-size: 16px;
    }
    a:hover {
        background-color: #339933; /* ホバー時に濃いグリーン */
    }
</style>
</head>
<body>
	<h1>ログインに成功しました</h1>
	<p>ようこそ${user.userName }さん</p>
	<a href="Main">メインページへ</a>
</body>
</html>