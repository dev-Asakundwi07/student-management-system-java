// ==========================================
// TAT SMS - LOGIN SYSTEM
// ==========================================


// 1. GET HTML ELEMENTS

const loginForm = document.getElementById("loginForm");

const emailInput = document.getElementById("email");

const pinInput = document.getElementById("pin");

const togglePin = document.getElementById("togglePin");

const loginMessage = document.getElementById("loginMessage");

const themeToggle = document.getElementById("themeToggle");

// ==========================================
// 2. LOGIN FORM VALIDATION
// ==========================================

loginForm.addEventListener("submit", function (event) {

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

    const studentPattern = /^[0-9]{9}@tat4life\.ac\.za$/;

    const staffPattern = /^[a-zA-Z0-9._%+-]+@tat4life\.ac\.za$/;


    if (studentPattern.test(email)) {

        console.log("Student email detected.");

    } else if (staffPattern.test(email)) {

        console.log("Staff email detected.");

    } else {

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

togglePin.addEventListener("click", function () {

    if (pinInput.type === "password") {

        pinInput.type = "text";

        togglePin.textContent = "Hide";

    } else {

        pinInput.type = "password";

        togglePin.textContent = "Show";

    }

});


// ==========================================
// 6. DISPLAY LOGIN MESSAGES
// ==========================================

function showMessage(message, type) {

    loginMessage.textContent = message;

    loginMessage.className = type;

}


// ==========================================
// 7. DARK / LIGHT THEME
// ==========================================

// Load previously selected theme

const savedTheme = localStorage.getItem("tatTheme");

if (savedTheme) {

    document.documentElement.setAttribute("data-theme", savedTheme);

} else {

    document.documentElement.setAttribute("data-theme", "light");

}

// Switch themes

function updateThemeButton(theme) {

    if (theme === "dark") {

        themeToggle.textContent = "Light Mode";

    } else {

        themeToggle.textContent = "Dark Mode";

    }

}


// Apply button text when page loads

const currentTheme =
    document.documentElement.getAttribute("data-theme");

updateThemeButton(currentTheme);

// Switch themes when clicked

themeToggle.addEventListener("click", function(){

    const currentTheme = document.documentElement.getAttribute("data-theme");

    let newTheme;

    if(currentTheme === "light"){
        newTheme = "dark";
    }else{
        newTheme = "light";
    }

    document.documentElement.setAttribute("data-theme", newTheme);

    localStorage.setItem("tatTheme", newTheme);

    updateThemeButton(newTheme);

});