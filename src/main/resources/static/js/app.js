const API = "http://localhost:8080";
let token = localStorage.getItem("token");

function login() {
    fetch(API + "/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            username: username.value,
            password: password.value
        })
    })
        .then(res => res.json())
        .then(data => {
            localStorage.setItem("token", data.token);
            window.location = "dashboard.html";
        });
}

function logout() {
    localStorage.removeItem("token");
    window.location = "index.html";
}

function go(page) {
    window.location = page;
}

function authHeader() {
    return {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + localStorage.getItem("token")
    };
}

function addEmployee() {
    fetch(API + "/api/employees", {
        method: "POST",
        headers: authHeader(),
        body: JSON.stringify({
            name: name.value,
            email: email.value,
            department: department.value,
            salary: salary.value
        })
    }).then(() => alert("Employee added"));
}

function getEmployees() {
    fetch(API + "/api/employees", {
        headers: authHeader()
    })
        .then(res => res.json())
        .then(data => {
            result.innerText = JSON.stringify(data, null, 2);
        });
}

function markAttendance() {
    fetch(API + "/api/attendance", {
        method: "POST",
        headers: authHeader(),
        body: JSON.stringify({
            employeeId: empId.value,
            date: date.value,
            present: present.value === "true"
        })
    }).then(() => alert("Attendance marked"));
}

function applyLeave() {
    fetch(API + "/api/leave", {
        method: "POST",
        headers: authHeader(),
        body: JSON.stringify({
            employeeId: leaveEmpId.value,
            fromDate: fromDate.value,
            toDate: toDate.value
        })
    }).then(() => alert("Leave applied"));
}

function calculatePayroll() {
    fetch(API + "/api/payroll", {
        method: "POST",
        headers: authHeader(),
        body: JSON.stringify({
            employeeId: payEmpId.value,
            basicPay: basicPay.value
        })
    }).then(res => res.json())
        .then(data => alert("Payroll ID: " + data.id));
}

function downloadPayslip() {
    window.open(API + "/api/payslip/" + payrollId.value);
}
