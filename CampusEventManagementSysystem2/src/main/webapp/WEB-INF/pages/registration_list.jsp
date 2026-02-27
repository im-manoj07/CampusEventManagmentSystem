 <%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Registered Students</h2>

<div class="description">
    <p>Below is the list of students who have registered for this event.</p>
</div>

<table class="styled-table">
    <thead>
        <tr>
            <th>Student Name</th>
            <th>Email Address</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="r" items="${registrations}">
            <tr>
                <td>${r.studentName}</td>
                <td>${r.email}</td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<div style="text-align:center; margin-top:20px;">
    <a href="events" class="btn">Back to Events</a>
</div>

<%@ include file="footer.jsp" %>
 