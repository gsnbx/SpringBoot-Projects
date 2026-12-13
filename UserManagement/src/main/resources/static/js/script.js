
const API_URL = "/users/list";

// Load all users from Spring Boot
function loadUsers() {

    fetch(API_URL)
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to fetch users");
            }
            return response.json();
        })
        .then(users => {

            const tableBody = document.getElementById("userTableBody");

            tableBody.innerHTML = "";

            users.forEach(user => {

                const row = `
                    <tr>
                        <td>${user.id}</td>
                        <td>${user.name}</td>
                        <td>${user.email}</td>
                        <td>
                            <button class="btn btn-sm btn-warning" onclick="editUser(${user.id}, '${encodeURIComponent(user.name)}', '${encodeURIComponent(user.email)}')">
                                Edit
                            </button>
                            <button class="btn btn-sm btn-danger" onclick="deleteUser(${user.id})">
                                Delete
                            </button>
                        </td>
                    </tr>
                `;

                tableBody.innerHTML += row;
            });

        })
        .catch(error => {
            console.error("Error:", error);
        });
}

// Load users when page opens
document.addEventListener("DOMContentLoaded", loadUsers);


// Create a new user
document.getElementById("addUserForm").addEventListener("submit", function(event) {

    event.preventDefault();

    const user = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value
    };

    fetch("/users/new", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to create user");
        }
        return response.json();
    })
    .then(data => {

        alert("User created successfully!");

        // Reset form
        document.getElementById("addUserForm").reset();

        // Close modal
        const modal = bootstrap.Modal.getInstance(
            document.getElementById("addUserModal")
        );
        modal.hide();

        // Refresh user table
        loadUsers();

    })
    .catch(error => {
        console.error("Error:", error);
        alert("Unable to create user!");
    });

});


// Open Edit User Modal
function editUser(id, name, email) {

    document.getElementById("editId").value = id;
    document.getElementById("editName").value = decodeURIComponent(name);
    document.getElementById("editEmail").value = decodeURIComponent(email);

    // Leave password blank
    document.getElementById("editPassword").value = "";

    const modal = new bootstrap.Modal(
        document.getElementById("editUserModal")
    );

    modal.show();
}


// Update User
document.getElementById("editUserForm").addEventListener("submit", function(event) {

    event.preventDefault();

    const id = document.getElementById("editId").value;
    const password = document.getElementById("editPassword").value;

    const user = {
        name: document.getElementById("editName").value,
        email: document.getElementById("editEmail").value
    };

    if (password.trim() !== "") {
        user.password = password;
    }

    fetch(`/users/edit/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to update user");
        }
        return response.json();
    })
    .then(data => {

        alert("User updated successfully!");

        document.getElementById("editUserForm").reset();

        bootstrap.Modal.getInstance(
            document.getElementById("editUserModal")
        ).hide();

        loadUsers();

    })
    .catch(error => {
        console.error("Error:", error);
        alert("Unable to update user!");
    });

});


// Delete User
function deleteUser(id) {

    const confirmDelete = confirm(
        "Are you sure you want to delete this user?"
    );

    if (!confirmDelete) {
        return;
    }

    fetch(`/users/delete/${id}`, {
        method: "DELETE"
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Failed to delete user");
        }

        alert("User deleted successfully!");

        loadUsers();

    })
    .catch(error => {
        console.error("Error:", error);
        alert("Unable to delete user!");
    });

}


