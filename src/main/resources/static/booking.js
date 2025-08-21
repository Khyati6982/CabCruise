document.getElementById('bookingForm').addEventListener('submit', async function(e) {
    e.preventDefault();

    const passenger = {
        name: document.getElementById('name').value,
        email: document.getElementById('email').value,
        phoneNumber: document.getElementById('phone').value,
        travelDate: document.getElementById('travelDate').value
    };

    const passengerResponse = await fetch('/passenger/add', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(passenger)
    });

    const savedPassenger = await passengerResponse.json();

    const booking = {
        source: document.getElementById('source').value,
        destination: document.getElementById('destination').value,
        travelDate: document.getElementById('travelDate').value,
        passenger: { passengerId: savedPassenger.passengerId }
    };

    const bookingResponse = await fetch('/booking/create', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(booking)
    });

	if (bookingResponse.ok) {
	    const bookingData = await bookingResponse.json();

	    // Store booking info in localStorage
	    localStorage.setItem("bookingSummary", JSON.stringify({
	        name: passenger.name,
	        source: bookingData.source,
	        destination: bookingData.destination,
	        travelDate: bookingData.travelDate,
	        fare: bookingData.fare
	    }));

	    window.location.href = "summary.html";
	} else {
        alert("Booking failed. Try again.");
    }
});
