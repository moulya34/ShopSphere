(function () {
    "use strict";

    var forms = document.querySelectorAll(".needs-validation");
    Array.prototype.slice.call(forms).forEach(function (form) {
        form.addEventListener("submit", function (event) {
            var passwordForm = form.hasAttribute("data-password-match");
            if (passwordForm) {
                var password = form.querySelector("#password");
                var confirmPassword = form.querySelector("#confirmPassword");
                if (password && confirmPassword && password.value !== confirmPassword.value) {
                    confirmPassword.setCustomValidity("Passwords do not match.");
                } else if (confirmPassword) {
                    confirmPassword.setCustomValidity("");
                }
            }

            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
            }
            form.classList.add("was-validated");
        }, false);
    });

    var confirmButtons = document.querySelectorAll("[data-confirm]");
    Array.prototype.slice.call(confirmButtons).forEach(function (button) {
        button.addEventListener("click", function (event) {
            var message = button.getAttribute("data-confirm");
            if (message && !window.confirm(message)) {
                event.preventDefault();
            }
        });
    });

    var galleryButtons = document.querySelectorAll(".product-gallery-thumb");
    Array.prototype.slice.call(galleryButtons).forEach(function (button) {
        button.addEventListener("click", function () {
            var mainImage = document.getElementById("mainProductImage");
            if (!mainImage) {
                return;
            }
            mainImage.src = button.getAttribute("data-image");
            mainImage.alt = button.getAttribute("data-alt") || mainImage.alt;
            Array.prototype.slice.call(galleryButtons).forEach(function (item) {
                item.classList.remove("active");
            });
            button.classList.add("active");
        });
    });
})();
