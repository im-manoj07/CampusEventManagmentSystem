<%@ include file="header.jsp" %>

<h2>Event Details</h2>

<div class="event-details">
    <div class="detail-row">
        <div class="label">Event Name:</div>
        <div class="value">${event.eventName}</div>
    </div>
    <div class="detail-row">
        <div class="label">Description:</div>
        <div class="value">${event.description}</div>
    </div>
    <div class="detail-row">
        <div class="label">Date:</div>
        <div class="value">${event.eventDate}</div>
    </div>
    <div class="detail-row">
        <div class="label">Location:</div>
        <div class="value">${event.location}</div>
    </div>
    <div class="detail-row">
        <div class="label">Organizer:</div>
        <div class="value">${event.organizer}</div>
    </div>
</div>

<div style="text-align:center; margin-top:25px;">
    <a href="events" class="btn">Back to Events</a>
    <a href="registerEvent?eventId=${event.eventId}" class="btn">Register</a>
</div>

<%@ include file="footer.jsp" %>
 