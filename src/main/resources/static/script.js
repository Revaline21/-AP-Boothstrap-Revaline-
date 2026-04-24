document.addEventListener("DOMContentLoaded", function() {
    const btn = document.getElementById("colorBtn");
    const card = document.getElementById("profileCard");
    const msg = document.getElementById("msg");

    if (btn) { // Cek apakah tombolnya ada
        btn.addEventListener("click", function() {
            // Kita gunakan class Bootstrap untuk mengubah warna
            if (card.classList.contains("bg-dark")) {
                card.classList.remove("bg-dark", "text-white");
                btn.classList.replace("btn-light", "btn-dark");
                msg.innerText = "Mode Terang Aktif";
            } else {
                card.classList.add("bg-dark", "text-white");
                btn.classList.replace("btn-dark", "btn-light");
                msg.innerText = "Mode Gelap Aktif!";
            }
        });
    }
});