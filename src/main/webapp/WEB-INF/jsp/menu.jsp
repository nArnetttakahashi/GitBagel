<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Main Menu</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景色 */
        text-align: center;
        margin: 20px;
        padding: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像 */
        background-repeat: no-repeat; /* 繰り返しなし */
        background-position: top left; /* 左上に配置 */
        background-size: 150px auto; /* サイズ調整 */
    }
    h1 {
        color: #006400; /* 深緑の見出し */
        margin-bottom: 20px;
        border-bottom: 2px solid #d0f0c0; /* 見出し下のライトグリーンボーダー */
        padding-bottom: 10px;
    }
    p {
        font-size: 18px;
        color: #228B22; /* 鮮やかな緑色のテキスト */
        margin-bottom: 20px;
    }
    a {
        display: inline-block;
        margin: 10px;
        padding: 10px 20px;
        background-color: #32CD32; /* ライムグリーンのリンク背景 */
        color: white;
        text-decoration: none;
        border-radius: 5px;
        font-size: 16px;
    }
    a:hover {
        background-color: #228B22; /* ホバー時は濃い緑色 */
    }
</style>
</head>
<body>
	<h1>メニュー検索</h1>
	<a href="Vegan">Vegan Bagel</a>
	<br>
	<a href="Veggie">Vegetarian Bagel</a>
	<br>
	<a href="Meat">Bagels with meat</a>
	<br>
	<a href="WholeMenu">全てのメニューを一括表示する</a>
	<br>
			<a href=Main>戻る</a>
</body>
</html>