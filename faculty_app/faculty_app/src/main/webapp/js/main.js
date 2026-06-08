//modal helpers
function openModal(id) {
	document.getElementById(id).classList.add('open');
	document.body.style.overflow = 'hidden';
}


function closeModal(id) {
	document.getElementById(id).classList.remove('open');
	document.body.style.overflow = '';
}

//confirm delete
function confirmAction(mag) {
	return window.confirm(mag || 'Da li ste sigurni?');
}


function validateRequired(formId) {
    const form = document.getElementById(formId);
    if (!form) return false;


    const requiredInputs = form.querySelectorAll('[required]');
    let isValid = true;

    requiredInputs.forEach(input => {
        const value = input.value.trim();
        
        if (!value) {
            input.classList.add('invalid');
            isValid = false;
        } else {
            input.classList.remove('invalid');
        }
    });

    return isValid;
}


