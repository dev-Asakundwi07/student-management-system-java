// ==========================================
// TAT SMS - LOGIN SYSTEM
// ==========================================


// 1. GET HTML ELEMENTS
const loginForm = document.getElementById("loginForm");
const emailInput = document.getElementById("email");
const pinInput = document.getElementById("pin");
const togglePin = document.getElementById("togglePin");
const loginMessage = document.getElementById("loginMessage");

// ==========================================
// 2. LOGIN FORM VALIDATION
// ==========================================

loginForm.addEventListener("submit", function(event){

    // Prevent page from refreshing
    event.preventDefault();

    // Get user input
    const email = emailInput.value.trim().toLowerCase();
    const pin = pinInput.value.trim();

    // Check whether fields are empty
    if (email === "" || pin === "") {
        showMessage("Please complete all fields.", "error");
        return;
    }

    // Validate email format
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(email)) {
        showMessage("Please enter a valid email address.", "error");
        return;
    }

    // Validate PIN (exactly 5 digits)
    const pinPattern = /^[0-9]{5}$/;
    if (!pinPattern.test(pin)) {
        showMessage("Your PIN must contain exactly 5 digits.", "error");
        return;
    }

    // ==========================================
    // 3. IDENTIFY EMAIL CATEGORY
    // ==========================================

    const studentPattern = /^[0-9]{9}@students\.tatschools\.aca$/;
    const staffPattern = /^[a-zA-Z0-9._%+-]+@tatschools\.aca$/;

    if (studentPattern.test(email)){
        console.log("Student email detected.");
    }else if(staffPattern.test(email)){
        console.log("Staff email detected.");
    }else{
        showMessage("Email address is not recognised.", "error");
        return;
    }

    // ==========================================
    // 4. AUTHENTICATION PLACEHOLDER
    // ==========================================

    showMessage(
        "Login details received. Authentication is not yet connected.",
        "success"
    );
});


// ==========================================
// 5. SHOW / HIDE PIN
// ==========================================

togglePin.addEventListener("click", function(){

    if(pinInput.type === "password"){
        pinInput.type = "text";
        togglePin.textContent = "Hide";
    }else{
        pinInput.type = "password";
        togglePin.textContent = "Show";
    }
});


// ==========================================
// 6. DISPLAY LOGIN MESSAGES
// ==========================================

function showMessage(message, type){
    loginMessage.textContent = message;
    loginMessage.className = type;
}
