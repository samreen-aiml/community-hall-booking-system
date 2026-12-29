HALLAURA - COMMUNITY HALL BOOKING SYSTEM

FEATURES
- Premium responsive website design.
- Procedural interactive 3D hall preview (drag to rotate, wheel/pinch-style scroll to zoom).
- Three sample halls with capacities and estimated prices.
- Booking form with required-field checks, future-date check, capacity validation and same-hall/same-date conflict prevention.
- Booking stored in an H2 database.
- Unique booking reference and generated QR code.
- QR opens a public booking-details page when the app is hosted at a reachable URL.
- Voice assistant: browser speech recognition + spoken replies (English India locale, browser support required).
- Smart rule-based venue recommendation based on guest count and estimated pricing.
- Admin dashboard with booking list, counts, estimated value and cancel action.

REQUIREMENTS
- Java 17+
- Maven 3.8+
- Internet connection for Google Fonts and Three.js CDN on the landing page.
- Chrome recommended for voice input.

RUN ON WINDOWS
1. Extract this ZIP.
2. Open the extracted folder containing pom.xml in PowerShell.
3. Run: mvn spring-boot:run
4. Open: http://localhost:8080

IMPORTANT QR NOTE
The QR code uses the website address from which the booking is made. localhost QR works only on the same computer.
To scan using a different phone:
- Deploy this application to a public HTTPS server, OR
- Run it on a computer reachable on the same Wi-Fi and open the site using that computer's LAN IP (for example http://192.168.x.x:8080).
- Generate the QR while using that reachable address. Do not use localhost from another phone.

VOICE ASSISTANT NOTE
Voice recognition depends on browser support and microphone permission. Use Chrome and allow microphone access. The included assistant uses built-in browser speech APIs and rule-based responses; it is not a connected external generative AI service.

DATABASE
H2 file database is created in ./data. Do not delete this folder if you want to keep local bookings.
Admin dashboard is a demo interface and has no login/authentication configured. Add authentication before production use.

This is a complete standalone starter project. It does not overwrite or merge into an older project automatically.
