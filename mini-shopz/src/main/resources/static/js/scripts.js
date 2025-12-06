// Toast Notification Function
function showToast(message) {
    const container = document.createElement('div');
    container.className = 'toast';
    container.textContent = message;

    const toastContainer = document.querySelector('.toast-container');
    if (!toastContainer) {
        const newContainer = document.createElement('div');
        newContainer.className = 'toast-container';
        document.body.appendChild(newContainer);
        newContainer.appendChild(container);
    } else {
        toastContainer.appendChild(container);
    }

    setTimeout(() => {
        container.remove();
    }, 3000); // disappear after 3s
}

// Admin image preview
function previewImage(inputId, previewId) {
    const input = document.getElementById(inputId);
    const preview = document.getElementById(previewId);

    input.addEventListener('change', function() {
        const file = this.files[0];
        if (file) {
            const reader = new FileReader();
            reader.onload = function(e) {
                preview.src = e.target.result;
            }
            reader.readAsDataURL(file);
        }
    });
}
