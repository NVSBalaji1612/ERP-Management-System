window.loggedInUser =
JSON.parse(
    localStorage.getItem("loggedInUser")
);

if(!window.loggedInUser){
    window.location.href =
    "../../modules/users/login.html";
}