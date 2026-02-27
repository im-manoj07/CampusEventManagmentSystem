 <%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<h2>Event List</h2>

<div class="description">
    <p>Check all upcoming college events below. Click "View" for details or "View Registrations" to see who has registered.</p>
</div>

<table class="styled-table">
    <thead>
        <tr>
            <th>Name</th>
            <th>Date</th>
            <th>Location</th>
            <th>Details</th>
            <th>Registrations</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="e" items="${events}">
            <tr>
                <td>${e.eventName}</td>
                <td>${e.eventDate}</td>
                <td>${e.location}</td>
                <td><a href="eventDetails?id=${e.eventId}" class="btn">View</a></td>
                <td><a href="viewRegistrations?eventId=${e.eventId}" class="btn">View</a></td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<%@ include file="footer.jsp" %>
 