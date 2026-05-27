const API = "http://localhost:8080";

async function addEmployee() {

    const employee = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        department: document.getElementById("department").value
    };

    await fetch(API + "/add", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    });

    getEmployees();
}

async function getEmployees() {

    const response = await fetch(API + "/all");

    const data = await response.json();

    let output = "";

    data.forEach(emp => {

        output += `
            <div class="card">

                <h3>${emp.name}</h3>

                <p>Email: ${emp.email}</p>

                <p>Department: ${emp.department}</p>

                <button onclick="deleteEmployee(${emp.id})">
                    Delete
                </button>

                <button onclick="updateEmployee(${emp.id})">
                    Update
                </button>

                <hr>

            </div>
        `;
    });

    document.getElementById("employeeList").innerHTML = output;
}

async function deleteEmployee(id) {

    await fetch(API + "/delete/" + id, {
        method: "DELETE"
    });

    getEmployees();
}

async function updateEmployee(id) {

    const newName = prompt("Enter new name");
    const newEmail = prompt("Enter new email");
    const newDepartment = prompt("Enter new department");

    const employee = {
        name: newName,
        email: newEmail,
        department: newDepartment
    };

    await fetch(API + "/update/" + id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    });

    getEmployees();
}

getEmployees();