document.addEventListener("DOMContentLoaded", function () {
    const checkoutForm = document.getElementById("checkoutForm");
    const paymentInputs = document.querySelectorAll("input[name='paymentType']");
    const cardPanel = document.getElementById("cardPanel");
    const cardInputs = cardPanel ? cardPanel.querySelectorAll("input") : [];
    const paymentModal = document.getElementById("paymentModal");

    function selectedPayment() {
        return document.querySelector("input[name='paymentType']:checked");
    }

    function updateCardPanel() {
        const selected = selectedPayment();

        if (!selected || !cardPanel) {
            return;
        }

        cardPanel.classList.remove("active");

        cardInputs.forEach(function (input) {
            input.required = false;
        });

        if (selected.value === "card") {
            cardPanel.classList.add("active");

            cardInputs.forEach(function (input) {
                input.required = true;
            });
        }
    }

    paymentInputs.forEach(function (input) {
        input.addEventListener("change", updateCardPanel);
    });

    if (checkoutForm) {
        checkoutForm.addEventListener("submit", function (event) {
            const selected = selectedPayment();

            if (!selected) {
                return;
            }

            if (selected.value === "cod") {
                return;
            }

            event.preventDefault();

            if (selected.value === "card" && !checkoutForm.checkValidity()) {
                checkoutForm.reportValidity();
                return;
            }

            if (paymentModal) {
                paymentModal.classList.add("active");
            }

            setTimeout(function () {
                checkoutForm.submit();
            }, 1800);
        });
    }

    updateCardPanel();
});