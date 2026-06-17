<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Конец игры</title>
</head>
<body>
    <h1>Капитан ${player.name}, приключение окончено!</h1>

    <hr>

    <c:choose>
        <c:when test="${player.lastResult.name() eq 'WIN'}">
            <h2>Победа!</h2>
        </c:when>
        <c:when test="${player.lastResult.name() eq 'LOSE'}">
            <h2>Поражение</h2>
        </c:when>
        <c:otherwise>
            <h2>Нейтральный исход</h2>
        </c:otherwise>
    </c:choose>

    <p>${player.endMessage}</p>

    <form action="${pageContext.request.contextPath}/restart" method="post">
        <button type="submit">Начать заново</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/welcome">Вернуться на главную</a>
    </p>

    <br>
    <div style="border: 1px solid #777; padding: 10px; width: fit-content;">
        <b>Статистика:</b><br>
        IP: <i>${userIp}</i><br>
        Имя: <i>${player.name}</i><br>
        Сыграно игр: <i>${gamesCount}</i>
    </div>
</body>
</html>
