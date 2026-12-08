
const amountInput = document.getElementById("amount");
const fromCurrency = document.getElementById("from");
const toCurrency = document.getElementById("to");

const convertBtn = document.getElementById("convertBtn");
const resetBtn = document.getElementById("resetBtn");

const convertedAmount = document.getElementById("convertedAmount");
const errorMessage = document.getElementById("errorMessage");
const historyList = document.getElementById("historyList");

// Store conversion history
let conversionHistory = [];

// Convert button
convertBtn.addEventListener("click", async function () {

    const amount = Number(amountInput.value);
    const from = fromCurrency.value;
    const to = toCurrency.value;

    errorMessage.textContent = "";

    if (
        amountInput.value.trim() === "" ||
        !Number.isFinite(amount) ||
        amount < 0
    ) {
        errorMessage.textContent = "Please enter a valid amount.";
        return;
    }

    convertBtn.disabled = true;
    convertBtn.textContent = "Converting...";

    try {

        const response = await fetch(
            `/convert?amount=${encodeURIComponent(amount)}&from=${encodeURIComponent(from)}&to=${encodeURIComponent(to)}`
        );

        const data = await response.json();

        if (!response.ok) {
            throw new Error(data.error || "Conversion failed.");
        }

        const result = Number(data.result);

        convertedAmount.textContent =
            data.currency + " " + result.toFixed(2);

        // Save conversion in history
        const historyItem = {
            amount: amount,
            from: from,
            to: to,
            result: result,
            date: new Date().toLocaleString()
        };

        conversionHistory.unshift(historyItem);

        // Display latest 10 conversions
        if (conversionHistory.length > 10) {
            conversionHistory.pop();
        }

        displayHistory();

    } catch (error) {

        errorMessage.textContent =
            error.message || "Unable to connect to Java server.";

    } finally {

        convertBtn.disabled = false;
        convertBtn.textContent = "Convert Currency";
    }
});

// Display conversion history
function displayHistory() {

    historyList.innerHTML = "";

    if (conversionHistory.length === 0) {

        const item = document.createElement("li");
        item.textContent = "No conversions yet.";
        historyList.appendChild(item);

        return;
    }

    conversionHistory.forEach(function (item) {

        const listItem = document.createElement("li");

        listItem.textContent =
            `${item.from} ${item.amount} → ${item.to} ${item.result.toFixed(2)} | ${item.date}`;

        historyList.appendChild(listItem);
    });
}

// Reset button
resetBtn.addEventListener("click", function () {

    amountInput.value = "";
    fromCurrency.value = "INR";
    toCurrency.value = "USD";

    convertedAmount.textContent = "Your result will appear here";
    errorMessage.textContent = "";

});
