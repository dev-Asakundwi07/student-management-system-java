// ==========================================
// TAT SMS - DARK / LIGHT THEME
// Shared by the login page and the dashboards
// ==========================================


// 1. GET THE THEME BUTTON

const themeToggle = document.getElementById("themeToggle");

// 2. LOAD PREVIOUSLY SELECTED THEME

const savedTheme = localStorage.getItem("tatTheme");

if(savedTheme){
    document.documentElement.setAttribute("data-theme", savedTheme);
}else{
    document.documentElement.setAttribute("data-theme", "light");
}

// 3. UPDATE THE BUTTON TEXT

function updateThemeButton(theme){

    if(theme === "dark"){
        themeToggle.textContent = "Light Mode";
    }else{
        themeToggle.textContent = "Dark Mode";
    }
}

// Apply button text when page loads

const currentTheme = document.documentElement.getAttribute("data-theme");

updateThemeButton(currentTheme);

// 4. SWITCH THEMES WHEN CLICKED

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
