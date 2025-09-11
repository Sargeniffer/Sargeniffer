const css_stylesheet = document.getElementById("theme");

const toggle_btn = document.getElementById("toggle-theme");

toggle_btn.addEventListener("click", changeTheme)

function changeTheme (){
    const oldTheme = getTheme();
    
    const newTheme = (oldTheme === "dark")? "main" : "dark";


  localStorage.setItem("theme", newTheme);
  css_stylesheet.href = `./${newTheme}.css`;
}



function getTheme (){
    let theme = localStorage.getItem("theme");

    if (theme === null) {
        theme = "main";
        //localStorage.setItem("theme", theme)
    }

    return theme;
}
/*
(() => {
    let theme = getTheme()
    css_stylesheet.href = `./css/${newTheme}.css`;
})()
*/
