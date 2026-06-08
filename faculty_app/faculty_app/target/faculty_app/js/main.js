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


