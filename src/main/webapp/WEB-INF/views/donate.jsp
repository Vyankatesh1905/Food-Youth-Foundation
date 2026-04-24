<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Donate Food - Food Youth Foundation</title>

    <link rel="stylesheet" href="/assets/css/app.css"/>

    <style>
        .date-group {
            display: flex;
            flex-direction: column;
            gap: 6px;
        }

        .date-group label {
            font-size: 13px;
            font-weight: 600;
            color: #666;
            margin-left: 4px;
        }

        .success-message {
            background: #e8fff1;
            color: #0f8b4c;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 15px;
            font-weight: 600;
        }

        .error-message {
            background: #ffeaea;
            color: #d93025;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 15px;
            font-weight: 600;
        }
    </style>
</head>

<body>

<div class="layout">
    <jsp:include page="sidebar.jsp"/>

    <!-- Main -->
    <main class="main">

        <!-- Topbar -->
        <div class="topbar">
            <div>High-end Donation Form</div>
        </div>

        <!-- Form Card -->
        <div class="card" style="margin-top:16px;">

            <!-- Success Message -->
            <c:if test="${not empty successMessage}">
                <div class="success-message">
                    ${successMessage}
                </div>
            </c:if>

            <!-- Error Message -->
            <c:if test="${not empty error}">
                <div class="error-message">
                    ${error}
                </div>
            </c:if>

            <!-- Donation Form -->
            <form method="post"
                  action="/donate"
                  enctype="multipart/form-data"
                  class="form-grid">

                <!-- Donor Name -->
                <input type="text"
                       name="donorName"
                       placeholder="Donor Name"
                       required>

                <!-- Phone -->
                <input type="text"
                       name="donorPhone"
                       placeholder="Phone Number"
                       required>

                <!-- Food Name -->
                <input type="text"
                       name="foodName"
                       placeholder="Food Name"
                       required>

                <!-- Food Type -->
                <select name="foodType" required>
                    <option value="">Select Food Type</option>
                    <option value="Cooked">Cooked</option>
                    <option value="Raw">Raw</option>
                    <option value="Dry Ration">Dry Ration</option>
                    <option value="Packed Food">Packed Food</option>
                </select>

                <!-- Quantity -->
                <input type="number"
                       name="quantity"
                       placeholder="Quantity"
                       required>

                <!-- Pickup Date -->
                <div class="date-group">
                    <label>Pickup Date</label>
                    <input type="date"
                           name="pickupDate"
                           required>
                </div>

                <!-- Expiry Date -->
                <div class="date-group">
                    <label>Food Expiry Date</label>
                    <input type="date"
                           name="expiryDate"
                           required>
                </div>

                <!-- City -->
                <input type="text"
                       name="city"
                       placeholder="City"
                       required>

                <!-- Pickup Address -->
                <input type="text"
                       name="pickupAddress"
                       placeholder="Pickup Address"
                       required>

                <!-- NGO Preference -->
                <input type="text"
                       name="ngoPreference"
                       placeholder="NGO Preference">

                <!-- Image Upload -->
                <input type="file"
                       name="foodImage"
                       accept="image/*">

                <!-- Instructions -->
                <textarea name="instructions"
                          placeholder="Special Instructions"></textarea>

                <!-- Pickup Availability -->
                <select name="pickupAvailability">
                    <option value="Immediate">Immediate</option>
                    <option value="Within 2 Hours">Within 2 Hours</option>
                    <option value="Flexible">Flexible</option>
                </select>

                <!-- Submit Button -->
                <button class="btn" type="submit">
                    Submit Donation
                </button>

            </form>

        </div>

    </main>

</div>

</body>
</html>