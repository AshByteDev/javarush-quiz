<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Квест — шаг игры</title>
</head>
<body>
    <h1>Капитан ${player.name}</h1>

    <hr>

    <h2>${question.text}</h2>

    <form action="${pageContext.request.contextPath}/game" method="post">
        <c:forEach var="answer" items="${question.answers}" varStatus="status">
            <p>
                <label>
                    <input type="radio" name="answer" value="${status.index}" required>
                    ${answer.text}
                </label>
            </p>
        </c:forEach>
        <button type="submit">Отдать приказ</button>
    </form>

    <br>
    <div style="border: 1px solid #777; padding: 10px; width: fit-content;">
        <b>Статистика:</b><br>
        IP: <i>${userIp}</i><br>
        Имя: <i>${player.name}</i><br>
        Сыграно игр: <i>${gamesCount}</i>
    </div>
</body>
</html>
