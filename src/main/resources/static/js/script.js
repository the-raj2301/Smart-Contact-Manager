const input = document.getElementById("profileImage");
const img = document.querySelector(".profile-wrapper img");
const text = document.getElementById("fileSelectedText");

input.addEventListener("change", function() {
	if (!this.files.length) return;

	const reader = new FileReader();
	reader.onload = () => img.src = reader.result;
	reader.readAsDataURL(this.files[0]);

	text.classList.remove("d-none");
});

