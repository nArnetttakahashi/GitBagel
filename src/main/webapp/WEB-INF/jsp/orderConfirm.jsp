<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
String selectedMenu = (String) request.getAttribute("menu");
String selectedPrice = (String) request.getAttribute("price")()
%>
<%
String[] selectedVeggies = request.getParameterValues("veggie");
String[] selectedMeats = request.getParameterValues("meat");
String[] selectedCheeses = request.getParameterValues("cheese");
String[] selectedOthers = request.getParameterValues("others");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>オーダー確認画面</title>
<style>
    /* 全体背景と基本設定 */
    body {
        font-family: Arial, sans-serif;
        background-color: #d0f0c0; /* 優しいライトグリーン背景色 */
        text-align: center;
        margin: 20px;
        padding: 20px;
        background-image: url('images/OIP.jpg'); /* 背景画像（あれば） */
        background-repeat: no-repeat;
        background-position: top left;
        background-size: 150px auto;
    }

    /* 見出し */
    h1 {
        color: black;
        margin-bottom: 20px;
        font-size: 2em;
        border-bottom: 2px solid #006400; /* 深緑の下線 */
        padding-bottom: 10px;
    }

    /* p、ul、li の基本設定 */
    p {
        font-size: 16px;
        color: #444;
        margin: 10px 0;
    }

    ul {
        list-style-type: none;
        padding: 0;
        margin: 10px auto;
        text-align: left;
        width: 80%;
    }

    li {
        font-size: 14px;
        margin: 5px 0;
    }

    /* フォームコンテナ（複数フォームある場合のレイアウト調整） */
    .form-container {
        display: flex;
        flex-direction: column;
        align-items: center;
        gap: 20px;
        width: 100%;
    }

    /* フォーム */
    form {
        display: inline-block;
        text-align: left;
        background-color: white; /* 薄い緑で爽やかに */
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        margin: 20px auto;
        width: 80%;
        max-width: 600px;
    }

    /* 送信ボタン */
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
        background-color: #98fb98; /* ホバー時は明るいライトグリーン */
    }

    /* 戻るボタン（リンク） */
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
	<h1>オーダー確認画面</h1>
	<p>注文内容は以下の通りでよろしいですか？</p>
	<div class="form-container">
	<form action="Order" method="post">
		<input type="hidden" name="userName" value="${user.userName}">
		<input type="hidden" name="ingredients" value="${ingredients}">
		<input type="hidden" name="selectedMenu" value="${selectedMenu}">
		<input type="hidden" name="BYOprice" value="${BYOprice}">
		<input type="hidden" name="selectedPrice" value="${selectedPrice}">

		<%
		if (selectedMenu != null) {
		%>
		<p>
			${user.userName}さんの選んだメニュー:</p>
			<h2><%=selectedMenu%></h2>
			<p>The total price is: $<strong>${selectedPrice}</strong></p>
		<%} else if (selectedVeggies != null) {%>

		<p>${user.userName}さんの選んだ材料</p>

		<h2>
		<p>Veggie:</p>
		<ul>
			<%
			for (String veggie : selectedVeggies) {
			%>
			<li><%=veggie%></li>
			<%
			}
			}
			%>
		</ul>


		<%
		if (selectedMenu != null) {
		} else if (selectedMeats != null) {
		%>
		<p>Meat:</p>
		<ul>
			<%
			for (String meat : selectedMeats) {
			%>
			<li><%=meat%></li>
			<%
			}
			}%>
		</ul>

		<%
		if (selectedMenu != null) {
		} else if (selectedCheeses != null) {
		%>
		<p>Cheese:</p>
		<ul>
			<%
			for (String cheese : selectedCheeses) {
			%>
			<li><%=cheese%></li>
			<%
			}
			}
			%>
			<%
			if (selectedMenu != null){
			}else if(selectedOthers != null){
			%>
		</ul>
		<p>Others:</p>
		<ul>
		<%
	for (String other : selectedOthers){
		%>
		<li><%=other%></li>
		<%
		}
		}
		%>
		</ul>
			<%
			if(selectedVeggies != null || selectedMeats != null || selectedCheeses != null || selectedOthers != null){
			%>
				<p>The total price is: CA$<strong>${BYOprice}</strong></p>
			<%
			}
			%>
		</h2>
		<input type="submit">		
	</form>
	
	<c:if test="${not empty menu}">
	<form action="Order" method="post">
		<p>選択中の材料は、</p>
		<p>${menu.menuName} CA$ <strong>${menu.price}</strong></p>
		<p>と同じようです。</p><br>
			<p>${menu.menuName} CA$ <strong>${menu.price}をオーダーしますか？</p>
			
		<input type="submit" name="selectedMenu" value="${menu.menuName}">をオーダー
		<input type="hidden" name="price" value="${menu.price}">
		<input type="hidden" name="userName" value="${user.userName}">
	</form>
	</c:if>
	</div>
			<c:if test="${not empty create}">
    <p style="color:green;"><c:out value="${create}" />新規メニュー登録（未実装）</p>

</c:if>
	    <a href="Menu" class="back-button">戻る</a>
	</body>
</html>