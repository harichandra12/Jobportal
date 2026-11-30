// Confirm dialogs for forms with data-confirm, and a check for resume files.
document.addEventListener("submit", function (e) {
  var f = e.target;

  var msg = f.getAttribute("data-confirm");
  if (msg && !window.confirm(msg)) {
    e.preventDefault();
    return;
  }

  var file = f.querySelector('input[type="file"]');
  if (file && file.files.length > 0) {
    var x = file.files[0];
    if (!/\.pdf$/i.test(x.name)) {
      alert("Only PDF files are allowed.");
      e.preventDefault();
      return;
    }
    if (x.size > 2 * 1024 * 1024) {
      alert("File too large (max 2 MB).");
      e.preventDefault();
      return;
    }
  }

  var pw = f.querySelector('input[name="password"][minlength]');
  if (pw && pw.value.length < 6) {
    alert("Password must be at least 6 characters.");
    e.preventDefault();
  }
});
