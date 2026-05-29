const API = "http://localhost:8080/bank";

function show(msg) {
    document.getElementById("output").innerText =
        typeof msg === "string" ? msg : JSON.stringify(msg, null, 2);
}

function setView(id) {
    document.querySelectorAll(".card")
        .forEach(c => c.classList.remove("active"));

    document.getElementById(id).classList.add("active");
}

/* CREATE */
async function createAccount() {
    const name = document.getElementById("name").value;

    const res = await fetch(`${API}/accounts`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({ ownerName: name })
    });

    const data = await res.json();
    show(data);
}

/* BALANCE */
async function getBalance() {
    const id = document.getElementById("balId").value;

    const res = await fetch(`${API}/balance/${id}`);
    const data = await res.text();

    document.getElementById("balanceResult").innerText =
        "Balance: R " + data;
}

/* DEPOSIT */
async function deposit() {
    const body = {
        accountId: document.getElementById("depId").value,
        amount: document.getElementById("depAmount").value
    };

    await fetch(`${API}/deposit`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(body)
    });

    show("Deposit successful");
}

/* WITHDRAW */
async function withdraw() {
    const body = {
        accountId: document.getElementById("wId").value,
        amount: document.getElementById("wAmount").value
    };

    await fetch(`${API}/withdraw`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(body)
    });

    show("Withdraw successful");
}

/* TRANSFER */
async function transfer() {
    const body = {
        fromId: document.getElementById("from").value,
        toId: document.getElementById("to").value,
        amount: document.getElementById("amount").value
    };

    await fetch(`${API}/transfer`, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(body)
    });

    show("Transfer successful");
}