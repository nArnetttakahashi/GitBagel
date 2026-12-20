<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Build Your Own</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景 */
        text-align: center;
        margin: 0;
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

    h2 {
        color: #006400; /* ヘッダーのアクセントに深緑 */
        margin: 15px 0;
    }

    form {
        display: inline-block;
        text-align: left;
        background-color: #e6ffe6; /* 薄い緑 */
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        margin-top: 20px;
    }

    input[type="checkbox"] {
        margin-right: 8px;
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
        transition: background-color 0.3s ease;
    }

    input[type="submit"]:hover {
        background-color: #98fb98; /* ホバー時の明るいライトグリーン */
    }

    label {
        cursor: pointer; /* クリック可能なポインター */
    }

    /* 戻るリンクをボタン風に */
    a {
        display: inline-block;
        margin: 10px;
        padding: 10px 20px;
        background-color: #e6ffe6;
        border: 2px solid #32CD32; /* ライムグリーンのボーダー */
        border-radius: 5px;
        color: #32CD32;
        text-decoration: none;
        transition: all 0.3s ease;
    }

    a:hover {
        background-color: #32CD32;
        color: #fff;
    }
</style>
</head>
<body>
	<h1>Build your own Bagel!</h1>
	<h2>${user.userName }さん、材料を選択してください</h2>   
	
	<form action="OrderConfirm" method="POST">
		<!-- Veggieセクション -->
		<h2>お好みのお野菜</h2>
		<label for="checkbox1"><input type="checkbox" id ="checkbox1" name="veggie" value="Tomato">トマト</label><br>
		<label for="checkbox2"><input type="checkbox" id ="checkbox2" name="veggie" value="Lettuce">レタス</label><br>
		<label for="checkbox3"><input type="checkbox" id ="checkbox3" name="veggie" value="Cucumber">きゅうり</label><br>
		<label for="checkbox4"><input type="checkbox" id ="checkbox4" name="veggie" value="Red Onion">赤玉ねぎ</label><br>
		<label for="checkbox5"><input type="checkbox" id ="checkbox5" name="veggie" value="Spinatch">ほうれん草</label><br>
		<label for="checkbox6"><input type="checkbox" id ="checkbox6" name="veggie" value="Green Pepper">パプリカ</label><br>
		<label for="checkbox7"><input type="checkbox" id ="checkbox7" name="veggie" value="Pickles">ピクルス</label><br>
		<label for="checkbox8"><input type="checkbox" id ="checkbox8" name="veggie" value="Beets">ビーツ</label><br>
		<label for="checkbox9"><input type="checkbox" id ="checkbox9" name="veggie" value="Carrots">にんじん</label><br>
		
		<!-- Meatセクション -->
		<h2>お肉/お魚</h2>
		<label for="checkbox10"><input type="checkbox" id ="checkbox10" name="meat" value="Beef">ビーフ</label><br>
		<label for="checkbox11"><input type="checkbox" id ="checkbox11" name="meat" value="Ham">ハム</label><br>
		<label for="checkbox12"><input type="checkbox" id ="checkbox12" name="meat" value="Turkey">ターキーハム</label><br>
		<label for="checkbox13"><input type="checkbox" id ="checkbox13" name="meat" value="Tuna">ツナマヨ</label><br>
		<label for="checkbox14"><input type="checkbox" id ="checkbox14" name="meat" value="Salmon">スモークサーモン</label><br>
		<label for="checkbox15"><input type="checkbox" id ="checkbox15" name="meat" value="Bacon">ベーコン</label><br>
		</label>

		<!-- Cheeseセクション -->
		<h2>チーズ</h2>
		<label for="checkbox16"><input type="checkbox" id ="checkbox16" name="cheese" value="Cheddar">チェダーチーズ</label><br>
		<label for="checkbox17"><input type="checkbox" id ="checkbox17" name="cheese" value="Mozzarella">モッツァレラチーズ</label><br>
		<label for="checkbox19"><input type="checkbox" id ="checkbox19" name="cheese" value="Swiss Cheese">スイスチーズ</label><br>
		<label for="checkbox20"><input type="checkbox" id ="checkbox20" name="cheese" value="Feta">フェタチーズ</label><br>
		
		<h2>クリームチーズ/バター/卵</h2>
		<label for="checkbox21"><input type="checkbox" id ="checkbox21" name="others" value="Egg">卵</label><br>
		<label for="checkbox22"><input type="checkbox" id ="checkbox22" name="others" value="Plain Cream Cheese">プレーンクリームチーズ</label><br>
		<label for="checkbox23"><input type="checkbox" id ="checkbox23" name="others" value="Garlic Cream Cheese">ガーリッククリームチーズ</label><br>
		<label for="checkbox25"><input type="checkbox" id ="checkbox25" name="others" value="Hummus">フムス</label><br>
		<label for="checkbox26"><input type="checkbox" id ="checkbox26" name="others" value="Butter">バター</label><br>

		<input type="submit" value="Submit">
	</form><br>
	<a href=Main>戻る</a>
</body>
</html>