 <%@ include file="header.jsp" %>

<h2>Event Registration</h2>

<div class="registration-form">
    <form action="saveRegistration" method="post">
        <input type="hidden" name="event.eventId" value="${registration.event.eventId}"/>

        <div class="form-row">
            <label for="studentName">Name:</label>
            <input type="text" id="studentName" name="studentName" required/>
        </div>

        <div class="form-row">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required/>
        </div>

        <div class="form-row" style="text-align:center; margin-top:15px;">
            <button type="submit" class="btn">Register</button>
        </div>
    </form>
</div>

<%@ include file="footer.jsp" %>
 