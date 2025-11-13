document.addEventListener("DOMContentLoaded", () => {
    const loginForm = document.getElementById("loginForm");
    const messageBox = document.getElementById("messageBox"); // our message area

    loginForm.addEventListener("submit", async (e) => {
        e.preventDefault();

        const username = document.getElementById("username").value.trim();
        const password = document.getElementById("password").value.trim();

        // Clear previous message
        messageBox.innerHTML = "";

        try {
            const response = await fetch("http://localhost:9098/api/users/login", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ username, password })
            });

            if (response.ok) {
                // ✅ Success
                showMessage("Login Successful! 🎉", "success");
            } else {
                // ⚠️ Error
                showMessage("Invalid username or password!", "error");
            }
        } catch (error) {
            console.error("Error:", error);
            showMessage("Something went wrong. Please try again later.", "error");
        }
    });

    function showMessage(text, type) {
        messageBox.className = type; // either "success" or "error"
        messageBox.textContent = text;

        // Optional: auto-hide after 4 seconds
        setTimeout(() => {
            messageBox.textContent = "";
        }, 4000);
    }
});
