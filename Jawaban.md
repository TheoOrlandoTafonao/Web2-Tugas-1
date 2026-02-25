Latihan 1

Eksperimen 1

Buka /test/view  → Apa yang muncul?   Ini dari @Controller
Buka /test/text  → Apa yang muncul?   Ini dari @Controller + @ResponseBody → text langsung
Apa perbedaannya?
@Controller mengembalikan nama file HTML (view).
@ResponseBody mengembalikan isi langsung seperti text atau JSON ke browser, bukan membuka halaman template.

Eksperimen 2

Apakah berhasil?           [Ya/Tidak] Tidak
HTTP Status code:          http://localhost:8080/products
Error message:             
Whitelabel Error Page
This application has no explicit mapping for /error, so you are seeing this as a fallback.

Tue Feb 24 20:27:01 WIB 2026
There was an unexpected error (type=Internal Server Error, status=500).
Kesimpulan: Jika Controller return nama view yang tidak ada, Spring akan mengembalikan error 500 (Internal Server Error)
karena Spring tidak menemukan file template yang dimaksud.

Eksperimen 3
Manakah yangm memakai URL @RequestParam?
/greet                          : Tidak
/greet?name=Budi                : Ya
/greet?name=Budi&waktu=Siang    : Ya
/greet/Ani                      : Tidak
/greet/Ani/detail               : Tidak
/greet/Ani/detail?lang=EN       : Ya

URL yang memakai keduanya       : /greet/Ani/detail?lang=EN

Jawaban Pertanyaan Refleksi :
1. Perbedaan @Controller dan @RestController
@Controller digunakan untuk menampilkan halaman HTML (view/template).
@RestController digunakan untuk mengembalikan data langsung (JSON/text), biasanya untuk REST API.

2. Keuntungan template reusable (product/list.html)
Lebih hemat kode, tidak duplikasi file, lebih mudah maintenance, dan perubahan tampilan cukup dilakukan di satu tempat.

3. Kenapa Controller inject ProductService?
Agar mengikuti prinsip separation of concerns.
Controller menangani request, Service menangani logika bisnis.
Kalau Controller langsung kelola data, kode jadi tidak rapi dan sulit dikembangkan.

4. Perbedaan model.addAttribute() vs return langsung (@RestController)
model.addAttribute() mengirim data ke template HTML untuk ditampilkan.
Return langsung (@RestController) mengirim data sebagai response (biasanya JSON).

5. Jika buka /products/abc
Akan terjadi error (400 Bad Request) karena abc tidak bisa dikonversi ke Long.
Spring gagal mengubah PathVariable ke tipe data yang sesuai.

6. Keuntungan @RequestMapping("/products") di level class
Menghindari pengulangan path di setiap method, membuat kode lebih rapi dan mudah dikelola.

7. Arti "Model" yang berbeda
Model (parameter di Controller) → Objek untuk mengirim data ke view (Thymeleaf).
Folder model/ atau class Product → Representasi data / entity dalam aplikasi.

Latihan 2

Eksperimen 1

Apakah error?              [Ya/Tidak] Ya
Error message:             
Whitelabel Error Page
This application has no explicit mapping for /error, so you are seeing this as a fallback.

Tue Feb 24 22:43:33 WIB 2026
There was an unexpected error (type=Internal Server Error, status=500).
Kesimpulan: Jika nama fragment salah, Thymeleaf akan menghasilkan error (500 Internal Server Error)
karena fragment yang dipanggil tidak ditemukan di template.

Eksperimen 2
CSS masih bekerja?         [Ya/Tidak] Ya

Apakah halaman error?      [Ya/Tidak] Tidak
Apakah CSS diterapkan?     [Ya/Tidak] Tidak
Kesimpulan: th:href="@{}" lebih baik karena path akan otomatis menyesuaikan context path aplikasi (lebih aman dan fleksibel).
Jika file CSS tidak ada, halaman tetap tampil tetapi tanpa styling CSS.

Jawaban Pertanyaan Refleksi :
1. Keuntungan Thymeleaf Fragment (navbar & footer)
Menghindari duplikasi kode, lebih mudah maintenance, dan jika ingin ubah navbar/footer cukup edit satu file saja.

2. Perbedaan static/ dan templates/

    templates/ → berisi file HTML yang diproses oleh Thymeleaf.

    static/ → berisi file statis (CSS, JS, gambar) yang dikirim langsung ke browser.
    CSS ada di static/ karena tidak perlu diproses oleh Thymeleaf.

3. Perbedaan th:replace dan th:insert

    th:replace → mengganti seluruh tag dengan isi fragment.

    th:insert → hanya menyisipkan isi fragment di dalam tag tersebut.
    Jadi struktur HTML hasilnya bisa berbeda saat di-inspect.

4. Kenapa pakai @{} untuk URL?
Karena otomatis menyesuaikan context path aplikasi, jadi lebih aman jika aplikasi tidak berjalan di root (/).

5. Jika tidak pakai DI dan langsung new ProductService()
Kode jadi tidak fleksibel, sulit di-test, tidak mengikuti prinsip Spring,
dan sulit diganti jika nanti pakai database atau implementasi lain.