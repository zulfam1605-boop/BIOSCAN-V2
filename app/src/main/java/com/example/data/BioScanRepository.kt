package com.example.data

import com.example.model.KingdomType
import com.example.model.LearningMaterial
import com.example.model.MaterialSection
import com.example.model.QuizQuestion
import com.example.model.SpecimenMission
import com.example.model.VideoLessonInfo
import com.example.model.VideoLessonSlide

object BioScanRepository {

    val materials: List<LearningMaterial> = listOf(
        // ==================== MATERI 1 ====================
        LearningMaterial(
            id = 1,
            codeLabel = "Materi 1 dari 3",
            title = "Makhluk Hidup atau Benda Mati?",
            subtitle = "Karakteristik & Ciri-Ciri Makhluk Hidup",
            objective = "Siswa mampu mengidentifikasi karakteristik makhluk hidup dan membedakan makhluk hidup dengan benda mati berdasarkan ciri-ciri yang diamati.",
            topics = listOf(
                "Bergerak",
                "Tumbuh dan berkembang",
                "Bereproduksi",
                "Menanggapi rangsangan",
                "Mengambil dan menggunakan energi",
                "Bernapas",
                "Menghasilkan zat sisa (ekskresi)",
                "Tersusun atas satu atau banyak sel"
            ),
            sections = listOf(
                MaterialSection(
                    title = "1. Bergerak",
                    summary = "Semua makhluk hidup dapat bergerak, baik berpindah tempat maupun menggerakkan bagian tubuhnya. Hewan bergerak aktif menggunakan kaki, sayap, atau sirip. Tumbuhan juga bergerak, misalnya gerak tumbuh pucuk ke arah cahaya matahari.",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Kucing berlari mengejar bola, sedangkan bunga matahari perlahan memutar menghadap arah datangnya sinar matahari pagi. Berbeda dengan mobil yang hanya bergerak jika dinyalakan mesinnya.",
                    illustrationKey = "move"
                ),
                MaterialSection(
                    title = "2. Tumbuh dan Berkembang",
                    summary = "Tumbuh adalah bertambahnya ukuran tubuh (tinggi, berat, dan volume) yang bersifat tetap dan tidak kembali ke ukuran semula. Berkembang adalah proses menuju kedewasaan sehingga fungsi organ menjadi matang.",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Biji kacang hijau yang kamu tanam di kapas basah bertambah tinggi setiap hari (tumbuh), lalu muncul daun dan bunga yang siap menghasilkan biji baru (berkembang). Batu tidak pernah tumbuh besar dengan sendirinya.",
                    illustrationKey = "growth"
                ),
                MaterialSection(
                    title = "3. Bereproduksi (Berkembang Biak)",
                    summary = "Makhluk hidup menghasilkan keturunan baru agar jenisnya tetap lestari dan tidak punah. Reproduksi dapat terjadi secara kawin (generatif) maupun tak kawin (vegetatif).",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Induk ayam bertelur dan menetas menjadi anak ayam, sedangkan tanaman pisang menumbuhkan tunas baru di samping induknya.",
                    illustrationKey = "reproduce"
                ),
                MaterialSection(
                    title = "4. Menanggapi Rangsangan (Iritabilitas)",
                    summary = "Makhluk hidup peka terhadap perubahan lingkungan di sekitarnya seperti cahaya, sentuhan, suara, suhu, dan bau, lalu memberikan tanggapan yang sesuai.",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Daun putri malu (Mimosa pudica) langsung mengatup saat disentuh jari, dan pupil mata kita mengecil saat terkena cahaya senter yang terang.",
                    illustrationKey = "stimulus"
                ),
                MaterialSection(
                    title = "5. Mengambil dan Menggunakan Energi",
                    summary = "Setiap makhluk hidup memerlukan nutrisi dan energi untuk beraktivitas, tumbuh, serta memperbaiki sel tubuh. Tumbuhan membuat makanannya sendiri melalui fotosintesis (autotrof), sedangkan hewan dan manusia memakan organisme lain (heterotrof).",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Kamu sarapan nasi dan lauk sebelum berangkat ke sekolah agar bertenaga, sementara pohon mangga menyerap air dan CO₂ untuk fotosintesis di daun.",
                    illustrationKey = "energy"
                ),
                MaterialSection(
                    title = "6. Bernapas (Respirasi)",
                    summary = "Bernapas adalah proses mengambil oksigen (O₂) dari lingkungan untuk membakar sari makanan sehingga menghasilkan energi, lalu melepaskan karbon dioksida (CO₂) dan uap air.",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Manusia bernapas dengan paru-paru, ikan dengan insang, cacing tanah melalui kulit lembap, dan tumbuhan bertukar gas melalui stomata di daun.",
                    illustrationKey = "breath"
                ),
                MaterialSection(
                    title = "7. Menghasilkan Zat Sisa (Ekskresi)",
                    summary = "Proses metabolisme di dalam tubuh menghasilkan zat sisa yang tidak lagi berguna dan harus dikeluarkan agar tidak menjadi racun bagi tubuh.",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Setelah berolahraga lari, kulitmu mengeluarkan keringat; ginjal menyaring sisa metabolisme menjadi urine; dan tumbuhan melepaskan uap air serta oksigen lewat daun.",
                    illustrationKey = "excretion"
                ),
                MaterialSection(
                    title = "8. Tersusun Atas Satu atau Banyak Sel",
                    summary = "Sel adalah unit struktural dan fungsional terkecil penyusun tubuh makhluk hidup. Organisme bersel satu disebut uniseluler (seperti bakteri dan Amoeba), sedangkan yang bersel banyak disebut multiseluler (seperti manusia, pohon, dan jamur besar).",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Benda mati seperti gelas kaca atau pensil kayu tersusun dari partikel tak hidup, bukan sel hidup yang bermetabolisme dan membelah diri.",
                    illustrationKey = "cell"
                )
            ),
            videoLesson = VideoLessonInfo(
                title = "Video Pembelajaran: Membedakan Makhluk Hidup & Benda Mati",
                durationLabel = "03:20 • Animasi Interaktif IPA",
                summary = "Simulasi pengamatan laboratorium membandingkan tanaman hijau, ikan kecil, dan robot mainan berdasarkan 8 ciri makhluk hidup.",
                videoEmbedUrl = "https://www.youtube.com/results?search_query=ciri+ciri+makhluk+hidup+ipa+kelas+7",
                slides = listOf(
                    VideoLessonSlide(
                        timestampLabel = "00:00",
                        heading = "Mengapa Robot Bukan Makhluk Hidup?",
                        narration = "Robot mainan memang bisa berjalan dan bersuara, tetapi ia tidak tersusun dari sel, tidak bernapas, tidak tumbuh besar, dan tidak bisa berkembang biak."
                    ),
                    VideoLessonSlide(
                        timestampLabel = "01:05",
                        heading = "Tumbuhan Diam, Apakah Hidup?",
                        narration = "Tumbuhan tidak berpindah tempat seperti hewan, namun ia tumbuh tinggi, berfotosintesis, bernapas lewat stomata, menanggapi cahaya, dan menghasilkan biji."
                    ),
                    VideoLessonSlide(
                        timestampLabel = "02:15",
                        heading = "8 Checklist BioScan",
                        narration = "Sebuah objek disebut makhluk hidup jika memiliki seluruh 8 karakteristik kehidupan secara alami: bergerak, tumbuh, bereproduksi, peka rangsang, butuh energi, bernapas, ekskresi, dan tersusun atas sel."
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = 1,
                    question = "Saat jari tangan menyentuh daun putri malu (Mimosa pudica), daunnya segera mengatup. Peristiwa tersebut menunjukkan ciri makhluk hidup berupa...",
                    options = listOf(
                        "Menghasilkan zat sisa",
                        "Menanggapi rangsangan (iritabilitas)",
                        "Melakukan respirasi",
                        "Tersusun atas banyak sel"
                    ),
                    correctIndex = 1,
                    explanation = "Daun putri malu mengatup sebagai respons langsung terhadap rangsangan sentuhan."
                ),
                QuizQuestion(
                    id = 2,
                    question = "Mobil mainan dapat melaju kencang saat baterainya penuh, namun tetap dianggap benda mati karena...",
                    options = listOf(
                        "Memerlukan energi listrik untuk bergerak",
                        "Terbuat dari bahan plastik yang ringan",
                        "Tidak bernapas, tidak tumbuh, dan tidak tersusun atas sel",
                        "Tidak memiliki roda berjumlah empat"
                    ),
                    correctIndex = 2,
                    explanation = "Benda mati seperti mobil mainan tidak memiliki sel hidup, tidak bernapas, tidak tumbuh, dan tidak bereproduksi."
                ),
                QuizQuestion(
                    id = 3,
                    question = "Pengeluaran keringat setelah berolahraga merupakan contoh ciri makhluk hidup yaitu...",
                    options = listOf(
                        "Ekskresi (mengeluarkan zat sisa)",
                        "Reproduksi",
                        "Fotosintesis",
                        "Adaptasi bentuk tubuh"
                    ),
                    correctIndex = 0,
                    explanation = "Keringat adalah zat sisa metabolisme yang dikeluarkan tubuh melalui kelenjar keringat (ekskresi)."
                ),
                QuizQuestion(
                    id = 4,
                    question = "Perbedaan yang tepat antara tumbuhan dan hewan dalam memperoleh energi adalah...",
                    options = listOf(
                        "Hewan berfotosintesis di siang hari, tumbuhan berburu mangsa",
                        "Tumbuhan membuat makanan sendiri melalui fotosintesis, hewan memakan organisme lain",
                        "Tumbuhan tidak membutuhkan energi untuk tumbuh",
                        "Hanya hewan yang melakukan respirasi seluler"
                    ),
                    correctIndex = 1,
                    explanation = "Tumbuhan bersifat autotrof (membuat makanan via fotosintesis), sedangkan hewan heterotrof."
                ),
                QuizQuestion(
                    id = 5,
                    question = "Unit terkecil penyusun tubuh semua makhluk hidup yang tidak dimiliki oleh batu maupun air adalah...",
                    options = listOf(
                        "Kristal",
                        "Molekul logam",
                        "Sel",
                        "Baterai"
                    ),
                    correctIndex = 2,
                    explanation = "Semua makhluk hidup tersusun atas satu sel (uniseluler) atau banyak sel (multiseluler)."
                )
            )
        ),

        // ==================== MATERI 2 ====================
        LearningMaterial(
            id = 2,
            codeLabel = "Materi 2 dari 3",
            title = "Mengapa Makhluk Hidup Dikelompokkan?",
            subtitle = "Tujuan, Manfaat, dan Dasar Klasifikasi",
            objective = "Siswa mampu memahami tujuan dan dasar klasifikasi makhluk hidup.",
            topics = listOf(
                "Pengertian klasifikasi makhluk hidup",
                "Tujuan klasifikasi",
                "Manfaat klasifikasi",
                "Persamaan dan perbedaan ciri organisme",
                "Dasar pengelompokan makhluk hidup",
                "Pentingnya klasifikasi dalam mempelajari keanekaragaman"
            ),
            sections = listOf(
                MaterialSection(
                    title = "1. Pengertian Klasifikasi Makhluk Hidup",
                    summary = "Klasifikasi adalah cara mengelompokkan makhluk hidup secara sistematis ke dalam golongan-golongan tertentu berdasarkan persamaan dan perbedaan ciri yang dimilikinya. Ilmu yang mempelajari klasifikasi disebut Taksonomi.",
                    exampleLabel = "Analogi Sehari-hari",
                    everydayExample = "Bayangkan perpustakaan sekolah atau supermarket: buku IPA, IPS, dan cerita disusun di rak berbeda supaya kamu tidak bingung mencarinya. Begitu pula ilmuwan mengelompokkan jutaan spesies di Bumi.",
                    illustrationKey = "classification"
                ),
                MaterialSection(
                    title = "2. Tujuan Klasifikasi",
                    summary = "Klasifikasi bertujuan untuk: (1) Mengelompokkan makhluk hidup berdasarkan persamaan dan perbedaan cirinya, (2) Mendeskripsikan ciri-ciri suatu jenis makhluk hidup agar mudah dikenali, dan (3) Mengetahui hubungan kekerabatan antarorganisme.",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Dengan klasifikasi, kita tahu bahwa harimau dan kucing berada dalam kelompok berkerabat dekat karena sama-sama memiliki cakar tajam dan gigi taring pemakan daging.",
                    illustrationKey = "tree"
                ),
                MaterialSection(
                    title = "3. Manfaat Klasifikasi",
                    summary = "Manfaat utama klasifikasi adalah memudahkan kita mempelajari keanekaragaman makhluk hidup yang sangat banyak, membantu mengidentifikasi jenis organisme yang bermanfaat (obat, pangan, sandang), dan memudahkan komunikasi ilmiah di seluruh dunia.",
                    exampleLabel = "Contoh Sehari-hari",
                    everydayExample = "Petani dan apoteker dapat cepat mengenali kelompok tanaman obat seperti jahe, kunyit, dan lengkuas karena tergolong famili temu-temuan (Zingiberaceae).",
                    illustrationKey = "benefits"
                ),
                MaterialSection(
                    title = "4. Persamaan dan Perbedaan Ciri Organisme",
                    summary = "Setiap organisme diamati cirinya secara teliti: mulai dari bentuk luar (morfologi), struktur dalam (anatomi), cara hidup, hingga cara berkembang biak. Organisme dengan banyak persamaan ciri ditempatkan pada kelompok yang lebih dekat.",
                    exampleLabel = "Contoh Pengamatan",
                    everydayExample = "Kelelawar dan burung sama-sama punya sayap untuk terbang, tetapi kelelawar menyusui anaknya dan berambut (Mamalia), sedangkan burung bertelur dan berbulu (Aves).",
                    illustrationKey = "compare"
                ),
                MaterialSection(
                    title = "5. Dasar Pengelompokan Makhluk Hidup",
                    summary = "Pengelompokan dapat dilakukan berdasarkan beberapa dasar: (a) Ciri fisik/morfologi (jumlah kaki, bentuk daun, tipe akar), (b) Habitat tempat hidup (darat, air), (c) Manfaat bagi manusia (tanaman hias, sayuran, obat), dan (d) Tingkat kekerabatan evolusioner.",
                    exampleLabel = "Contoh Pengelompokan",
                    everydayExample = "Di kebun sekolah: bayam, kangkung, dan sawi dikelompokkan sebagai tanaman sayur; sedangkan mawar, melati, dan anggrek sebagai tanaman hias.",
                    illustrationKey = "grouping"
                ),
                MaterialSection(
                    title = "6. Pentingnya Klasifikasi bagi Keanekaragaman Hayati",
                    summary = "Jutaan spesies di hutan, laut, dan daratan mustahil dipelajari satu per satu tanpa sistem pengelompokan. Klasifikasi membantu upaya pelestarian (konservasi) spesies langka serta penemuan spesies baru.",
                    exampleLabel = "Contoh Nyata di Indonesia",
                    everydayExample = "Peneliti di taman nasional Indonesia menggunakan kunci determinasi untuk mendata spesies anggrek langka atau orangutan yang perlu dilindungi.",
                    illustrationKey = "diversity"
                )
            ),
            videoLesson = VideoLessonInfo(
                title = "Video Pembelajaran: Rahasia Mengelompokkan Makhluk Hidup",
                durationLabel = "03:45 • Animasi Interaktif IPA",
                summary = "Belajar menyusun kelompok organisme berdasarkan persamaan dan perbedaan ciri fisik menggunakan kunci dikotomi sederhana.",
                videoEmbedUrl = "https://www.youtube.com/results?search_query=klasifikasi+makhluk+hidup+ipa+kelas+7",
                slides = listOf(
                    VideoLessonSlide(
                        timestampLabel = "00:00",
                        heading = "Mengapa Perlu Dikelompokkan?",
                        narration = "Ada jutaan jenis makhluk hidup di Bumi! Tanpa klasifikasi, mempelajari perbedaan antara bakteri, jamur, tumbuhan, dan hewan akan terasa sangat rumit."
                    ),
                    VideoLessonSlide(
                        timestampLabel = "01:15",
                        heading = "Amati Persamaan & Perbedaan",
                        narration = "Langkah pertama klasifikasi adalah mengamati ciri morfologi: apakah memiliki tulang belakang, bagaimana bentuk daun atau akarnya, dan bagaimana cara berkembang biaknya."
                    ),
                    VideoLessonSlide(
                        timestampLabel = "02:30",
                        heading = "Semakin Dekat Kelompok, Semakin Banyak Persamaan",
                        narration = "Kucing dan singa punya banyak persamaan ciri dibanding kucing dan katak. Artinya, hubungan kekerabatan kucing dan singa jauh lebih dekat!"
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = 1,
                    question = "Tujuan utama para ilmuwan melakukan klasifikasi makhluk hidup adalah...",
                    options = listOf(
                        "Mengurangi jumlah spesies di alam",
                        "Mempermudah mempelajari dan mengenali keanekaragaman makhluk hidup",
                        "Mengubah sifat alami hewan dan tumbuhan",
                        "Menghapus nama daerah setiap organisme"
                    ),
                    correctIndex = 1,
                    explanation = "Klasifikasi menyederhanakan objek studi biologi yang sangat beragam agar mudah dipelajari dan dikenali."
                ),
                QuizQuestion(
                    id = 2,
                    question = "Cabang ilmu biologi yang khusus mempelajari pengelompokan dan penamaan makhluk hidup disebut...",
                    options = listOf(
                        "Ekologi",
                        "Taksonomi",
                        "Genetika",
                        "Anatomi"
                    ),
                    correctIndex = 1,
                    explanation = "Taksonomi adalah ilmu yang mempelajari klasifikasi, identifikasi, dan penamaan makhluk hidup."
                ),
                QuizQuestion(
                    id = 3,
                    question = "Seorang siswa mengelompokkan jahe, kunyit, dan temulawak menjadi satu kelompok berdasarkan manfaatnya sebagai...",
                    options = listOf(
                        "Tanaman pangan pokok",
                        "Tanaman obat-obatan",
                        "Tanaman pelindung jalan",
                        "Tanaman air"
                    ),
                    correctIndex = 1,
                    explanation = "Jahe, kunyit, dan temulawak dikelompokkan sebagai tanaman obat (apotek hidup) berdasarkan manfaatnya."
                ),
                QuizQuestion(
                    id = 4,
                    question = "Paus hidup di air seperti ikan, tetapi dalam klasifikasi modern paus dimasukkan ke kelompok Mamalia bersama sapi karena...",
                    options = listOf(
                        "Sama-sama memiliki sirip punggung",
                        "Sama-sama bernapas dengan paru-paru dan menyusui anaknya",
                        "Sama-sama memakan rumput laut",
                        "Sama-sama hidup di samudra dalam"
                    ),
                    correctIndex = 1,
                    explanation = "Dasar klasifikasi ilmiah melihat persamaan ciri penting seperti cara bernapas dengan paru-paru dan kelenjar susu, bukan sekadar tempat hidup."
                ),
                QuizQuestion(
                    id = 5,
                    question = "Semakin banyak persamaan ciri yang dimiliki oleh dua jenis makhluk hidup, maka...",
                    options = listOf(
                        "Semakin jauh hubungan kekerabatannya",
                        "Semakin dekat hubungan kekerabatannya",
                        "Keduanya pasti hidup di laut",
                        "Keduanya tidak dapat dikelompokkan"
                    ),
                    correctIndex = 1,
                    explanation = "Banyaknya persamaan ciri menunjukkan tingkat kekerabatan yang dekat antarorganisme."
                )
            )
        ),

        // ==================== MATERI 3 ====================
        LearningMaterial(
            id = 3,
            codeLabel = "Materi 3 dari 3",
            title = "Makhluk Hidup Beraneka Ragam",
            subtitle = "Mengenal Klasifikasi Lima Kingdom",
            objective = "Siswa mampu menjelaskan keanekaragaman makhluk hidup dan mengenali klasifikasi lima kingdom.",
            topics = listOf(
                "Keanekaragaman makhluk hidup",
                "Kingdom Monera",
                "Kingdom Protista",
                "Kingdom Fungi",
                "Kingdom Plantae",
                "Kingdom Animalia",
                "Ciri-ciri setiap kingdom",
                "Contoh organisme tiap kingdom"
            ),
            sections = listOf(
                MaterialSection(
                    title = "1. Keanekaragaman Makhluk Hidup & Sistem 5 Kingdom",
                    summary = "Robert H. Whittaker mengelompokkan seluruh makhluk hidup di Bumi ke dalam lima kerajaan besar (5 Kingdom): Monera, Protista, Fungi, Plantae, dan Animalia berdasarkan struktur sel, jumlah sel, dan cara memperoleh makanan.",
                    exampleLabel = "Peta Konsep Singkat",
                    everydayExample = "Di taman sekolah ada rumput (Plantae), kupu-kupu (Animalia), jamur kayu (Fungi), air kolam berisi Amoeba (Protista), serta bakteri tanah (Monera).",
                    illustrationKey = "five_kingdoms"
                ),
                MaterialSection(
                    title = "2. Kingdom Monera (Prokariota)",
                    summary = "Monera adalah makhluk hidup bersel satu (uniseluler) yang tidak memiliki membran inti sel (prokariotik). Ukurannya mikroskopis dan berkembang biak dengan membelah diri.",
                    exampleLabel = "Contoh Organisme",
                    everydayExample = "Bakteri Escherichia coli di usus manusia, bakteri Lactobacillus bulgaricus untuk membuat yogurt, dan ganggang biru-hijau (Cyanobacteria).",
                    illustrationKey = "monera"
                ),
                MaterialSection(
                    title = "3. Kingdom Protista (Eukariota Sederhana)",
                    summary = "Protista sudah memiliki membran inti sel (eukariotik), umumnya bersel satu atau berkoloni sederhana, tetapi bukan hewan, tumbuhan, maupun jamur sejati. Ada yang mirip hewan (protozoa), mirip tumbuhan (alga), dan mirip jamur.",
                    exampleLabel = "Contoh Organisme",
                    everydayExample = "Amoeba proteus yang bergerak dengan kaki semu (pseudopodia), Paramecium berambut getar, Euglena berklorofil, serta rumput laut/alga hijau.",
                    illustrationKey = "protista"
                ),
                MaterialSection(
                    title = "4. Kingdom Fungi (Jamur)",
                    summary = "Fungi adalah organisme eukariotik yang TIDAK memiliki klorofil sehingga tidak dapat berfotosintesis (heterotrof). Tubuhnya tersusun dari benang-benang halus bernama hifa, berdinding sel kitin, dan berkembang biak dengan spora.",
                    exampleLabel = "Contoh Organisme",
                    everydayExample = "Jamur tiram yang sering dimasak, jamur tempe (Rhizopus oryzae), jamur roti, dan ragi (Saccharomyces) untuk mengembangkan adonan roti.",
                    illustrationKey = "fungi"
                ),
                MaterialSection(
                    title = "5. Kingdom Plantae (Tumbuhan)",
                    summary = "Plantae adalah organisme bersel banyak (multiseluler), eukariotik, memiliki dinding sel selulosa, dan berklorofil sehingga dapat membuat makanan sendiri melalui fotosintesis (autotrof).",
                    exampleLabel = "Contoh Organisme",
                    everydayExample = "Tumbuhan lumut di tembok lembap, tumbuhan paku (suplir), serta tumbuhan berbiji seperti mangga, padi, kelapa, dan bunga mawar.",
                    illustrationKey = "plantae"
                ),
                MaterialSection(
                    title = "6. Kingdom Animalia (Hewan)",
                    summary = "Animalia adalah organisme multiseluler, eukariotik, tidak memiliki dinding sel maupun klorofil (heterotrof), dan umumnya mampu bergerak aktif untuk mencari makanan. Terbagi menjadi hewan tak bertulang belakang (avertebrata) dan bertulang belakang (vertebrata).",
                    exampleLabel = "Contoh Organisme",
                    everydayExample = "Singa, ikan badut, kupu-kupu, siput, katak, burung elang, dan kucing.",
                    illustrationKey = "animalia"
                )
            ),
            videoLesson = VideoLessonInfo(
                title = "Video Pembelajaran: Menjelajahi 5 Kingdom Kehidupan",
                durationLabel = "04:10 • Animasi Interaktif IPA",
                summary = "Tur visual singkat dari makhluk mikroskopis Monera dan Protista hingga Fungi, Plantae, dan Animalia.",
                videoEmbedUrl = "https://www.youtube.com/results?search_query=klasifikasi+5+kingdom+ipa+kelas+7",
                slides = listOf(
                    VideoLessonSlide(
                        timestampLabel = "00:00",
                        heading = "Prokariota vs Eukariota",
                        narration = "Hanya Kingdom Monera yang bersifat prokariotik (belum punya membran inti sel). Keempat kingdom lainnya—Protista, Fungi, Plantae, dan Animalia—sudah eukariotik!"
                    ),
                    VideoLessonSlide(
                        timestampLabel = "01:25",
                        heading = "Mengapa Jamur Dipisah dari Tumbuhan?",
                        narration = "Meskipun tumbuh menetap di tanah atau kayu, jamur tidak punya klorofil dan tidak bisa berfotosintesis. Jamur menyerap nutrisi dari sisa makhluk hidup!"
                    ),
                    VideoLessonSlide(
                        timestampLabel = "02:50",
                        heading = "Siap Menguji Mata Penelitinya?",
                        narration = "Setelah memahami ciri khas 5 kingdom ini, selesaikan soal evaluasi lalu coba fitur Mission BioScan untuk mengidentifikasi spesimen asli!"
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    id = 1,
                    question = "Kingdom yang anggotanya bersifat prokariotik (tidak memiliki membran inti sel) dan bersel satu adalah...",
                    options = listOf(
                        "Kingdom Protista",
                        "Kingdom Fungi",
                        "Kingdom Monera",
                        "Kingdom Plantae"
                    ),
                    correctIndex = 2,
                    explanation = "Kingdom Monera (bakteri dan ganggang biru) adalah satu-satunya kingdom yang bersifat prokariotik."
                ),
                QuizQuestion(
                    id = 2,
                    question = "Jamur tiram tidak dimasukkan ke dalam Kingdom Plantae karena...",
                    options = listOf(
                        "Memiliki akar serabut yang sangat dalam",
                        "Tidak memiliki klorofil sehingga tidak dapat berfotosintesis",
                        "Tidak memiliki membran inti sel",
                        "Dapat berlari mencari cahaya"
                    ),
                    correctIndex = 1,
                    explanation = "Fungi tidak memiliki klorofil dan memperoleh makanan dengan menyerap zat organik (heterotrof/saprofit)."
                ),
                QuizQuestion(
                    id = 3,
                    question = "Amoeba dan Paramecium adalah organisme mikroskopis eukariotik bersel satu yang termasuk ke dalam Kingdom...",
                    options = listOf(
                        "Monera",
                        "Protista",
                        "Fungi",
                        "Animalia"
                    ),
                    correctIndex = 1,
                    explanation = "Amoeba dan Paramecium adalah protozoa bersel satu yang sudah memiliki membran inti sel (eukariotik) sehingga masuk Kingdom Protista."
                ),
                QuizQuestion(
                    id = 4,
                    question = "Berikut ini yang merupakan pasangan kingdom dan contoh organisme yang TEPAT adalah...",
                    options = listOf(
                        "Monera — Tumbuhan lumut",
                        "Fungi — Bakteri yogurt",
                        "Plantae — Pohon mangga dan paku suplir",
                        "Protista — Jamur tempe"
                    ),
                    correctIndex = 2,
                    explanation = "Pohon mangga, tumbuhan paku, dan lumut termasuk Kingdom Plantae karena multiseluler dan berklorofil."
                ),
                QuizQuestion(
                    id = 5,
                    question = "Ciri utama Kingdom Animalia yang membedakannya dengan Kingdom Plantae adalah...",
                    options = listOf(
                        "Animalia bersel banyak, sedangkan Plantae bersel satu",
                        "Animalia heterotrof dan tidak berdinding sel, sedangkan Plantae autotrof dan berdinding sel",
                        "Animalia tidak memiliki inti sel",
                        "Plantae bergerak aktif berpindah tempat"
                    ),
                    correctIndex = 1,
                    explanation = "Hewan (Animalia) bersifat heterotrof dan tidak punya dinding sel atau klorofil, berbeda dari tumbuhan (Plantae)."
                )
            )
        )
    )

    val missions: List<SpecimenMission> = listOf(
        SpecimenMission(
            id = "mission_plantae",
            kingdom = KingdomType.PLANTAE,
            specimenName = "Tumbuhan Lumut",
            scientificName = "Bryophyta sp.",
            observationHint = "Petunjuk Pengamatan: Amati warna hijau daunnya dan tempat tumbuhnya di permukaan batu lembap.",
            description = "Organisme kecil berwarna hijau cerah yang tumbuh berkelompok menyerupai karpet lembut di dinding atau bebatuan yang lembap dan teduh.",
            characteristics = listOf(
                "Tersusun atas banyak sel (multiseluler) dan memiliki membran inti (eukariotik).",
                "Memiliki pigmen klorofil sehingga mampu membuat makanan sendiri (fotosintesis).",
                "Memiliki dinding sel yang tersusun dari selulosa.",
                "Berkembang biak menggunakan spora yang dihasilkan di dalam kapsul spora."
            ),
            successExplanation = "Tepat sekali! Tumbuhan lumut termasuk Kingdom Plantae karena bersifat multiseluler, eukariotik, berdinding sel selulosa, dan memiliki klorofil untuk berfotosintesis.",
            wrongHints = mapOf(
                KingdomType.MONERA to "Perhatikan lagi: organisme ini tersusun dari banyak sel yang terlihat jelas tanpa mikroskop, bukan sel tunggal prokariotik.",
                KingdomType.PROTISTA to "Belum tepat. Organisme ini memiliki jaringan sederhana berbentuk karpet hijau di daratan lembap dan bukan protista akuatik.",
                KingdomType.FUNGI to "Hati-hati! Jamur tidak memiliki klorofil yang memberi warna hijau untuk fotosintesis, sedangkan spesimen ini berwarna hijau berklorofil.",
                KingdomType.ANIMALIA to "Coba amati lagi: organisme ini tidak bergerak berpindah tempat mencari makan, melainkan membuat makanannya sendiri dengan cahaya matahari."
            )
        ),
        SpecimenMission(
            id = "mission_fungi",
            kingdom = KingdomType.FUNGI,
            specimenName = "Jamur Tiram",
            scientificName = "Pleurotus ostreatus",
            observationHint = "Petunjuk Pengamatan: Perhatikan tudungnya yang putih pucat tanpa warna hijau serta tumbuhnya di kayu lapuk.",
            description = "Organisme bertudung mirip cangkang tiram berwarna putih krem yang tumbuh menempel pada batang kayu lapuk yang lembap.",
            characteristics = listOf(
                "Bersifat eukariotik dan tersusun dari benang-benang halus yang disebut hifa.",
                "Tidak memiliki klorofil sehingga tidak dapat berfotosintesis.",
                "Memperoleh nutrisi dengan menguraikan bahan organik pada kayu lapuk (saprofit).",
                "Dinding selnya tersusun dari zat kitin dan berkembang biak dengan spora."
            ),
            successExplanation = "Luar biasa! Jamur tiram adalah anggota Kingdom Fungi karena tidak berklorofil, tersusun atas hifa, berdinding sel kitin, dan menyerap nutrisi dari bahan organik.",
            wrongHints = mapOf(
                KingdomType.PLANTAE to "Jangan tertipu bentuknya yang menetap di kayu! Spesimen ini tidak punya klorofil dan tidak bisa berfotosintesis seperti tumbuhan.",
                KingdomType.MONERA to "Belum tepat. Spesimen ini berukuran besar (makroskopis), multiseluler, dan memiliki membran inti sel.",
                KingdomType.PROTISTA to "Perhatikan strukturnya: organisme ini membentuk badan buah bertudung dan tersusun dari benang hifa.",
                KingdomType.ANIMALIA to "Spesimen ini tidak bergerak aktif dan memiliki dinding sel kitin serta menghasilkan spora."
            )
        ),
        SpecimenMission(
            id = "mission_animalia",
            kingdom = KingdomType.ANIMALIA,
            specimenName = "Singa",
            scientificName = "Panthera leo",
            observationHint = "Petunjuk Pengamatan: Amati cara ia bergerak aktif di padang rumput dan mencari mangsa sebagai sumber energi.",
            description = "Karnivora bertubuh kekar dengan surai cokelat keemasan yang hidup berkelompok di padang savana dan aktif berburu mangsa.",
            characteristics = listOf(
                "Bersel banyak (multiseluler) dan selnya bersifat eukariotik tanpa dinding sel.",
                "Tidak memiliki klorofil sehingga bersifat heterotrof (memakan organisme lain).",
                "Dapat bergerak aktif berpindah tempat menggunakan empat kaki berotot.",
                "Memiliki sistem saraf dan indra yang tajam untuk menanggapi rangsangan."
            ),
            successExplanation = "Benar sekali! Singa termasuk Kingdom Animalia karena multiseluler, tidak berdinding sel, bersifat heterotrof, dan bergerak aktif berpindah tempat.",
            wrongHints = mapOf(
                KingdomType.PLANTAE to "Coba cek lagi: organisme ini tidak berwarna hijau, tidak berfotosintesis, dan bergerak aktif berburu mangsa.",
                KingdomType.FUNGI to "Belum tepat. Jamur menyerap makanan dari bahan lapuk dan tidak punya sistem gerak otot.",
                KingdomType.PROTISTA to "Protista umumnya mikroskopis sederhana, sedangkan singa adalah hewan vertebrata bertubuh besar.",
                KingdomType.MONERA to "Monera adalah bakteri mikroskopis bersel satu, sangat berbeda dengan singa yang multiseluler kompleks."
            )
        ),
        SpecimenMission(
            id = "mission_protista",
            kingdom = KingdomType.PROTISTA,
            specimenName = "Amoeba",
            scientificName = "Amoeba proteus",
            observationHint = "Petunjuk Pengamatan: Amati lewat mikroskop! Bentuk selnya selalu berubah-ubah dan tampak inti sel yang jelas.",
            description = "Organisme mikroskopis air tawar yang tubuhnya terdiri dari satu sel fleksibel dan bergerak menjulurkan tonjolan sitoplasma.",
            characteristics = listOf(
                "Hanya terdiri atas satu sel (uniseluler) namun sudah memiliki membran inti sel (eukariotik).",
                "Bergerak dan menangkap makanan menggunakan kaki semu (pseudopodia).",
                "Memiliki vakuola kontraktil untuk mengatur kadar air di dalam sel.",
                "Hidup di perairan tawar atau tempat yang sangat lembap."
            ),
            successExplanation = "Hebat! Amoeba termasuk Kingdom Protista (mirip hewan/protozoa) karena bersel satu, sudah memiliki membran inti sel (eukariotik), dan bergerak dengan kaki semu.",
            wrongHints = mapOf(
                KingdomType.MONERA to "Hampir mirip karena sama-sama bersel satu! Bedanya, lihat bagian tengah selnya: organisme ini SUDAH memiliki membran inti sel yang jelas (eukariotik).",
                KingdomType.FUNGI to "Belum tepat. Organisme ini bersel satu yang bergerak bebas di air dengan kaki semu, bukan jamur berhifa.",
                KingdomType.PLANTAE to "Perhatikan lagi: organisme ini mikroskopis bersel satu dan tidak membentuk jaringan tumbuhan.",
                KingdomType.ANIMALIA to "Meskipun bergerak aktif menangkap mangsa, hewan sejati (Animalia) selalu bersel banyak (multiseluler), sedangkan organisme ini hanya satu sel."
            )
        ),
        SpecimenMission(
            id = "mission_monera",
            kingdom = KingdomType.MONERA,
            specimenName = "Bakteri",
            scientificName = "Escherichia coli",
            observationHint = "Petunjuk Pengamatan: Perhatikan bagian dalam selnya di bawah mikroskop elektron—DNA mengambang tanpa selubung membran inti!",
            description = "Mikroorganisme sangat kecil berbentuk batang (basil) dengan flagela tipis yang dapat ditemukan di tanah, air, maupun saluran pencernaan.",
            characteristics = listOf(
                "Berukuran sangat kecil (mikroskopis) dan tersusun hanya dari satu sel (uniseluler).",
                "Bersifat prokariotik: materi genetiknya (DNA) tidak dibungkus oleh membran inti sel.",
                "Memiliki dinding sel dan sebagian memiliki flagela untuk bergerak.",
                "Berkembang biak sangat cepat dengan cara membelah diri (pembelahan biner)."
            ),
            successExplanation = "Sempurna! Bakteri adalah bagian dari Kingdom Monera karena bersel satu dan bersifat prokariotik (tidak memiliki membran inti sel).",
            wrongHints = mapOf(
                KingdomType.PROTISTA to "Sangat dekat! Namun perhatikan inti selnya: Protista sudah memiliki membran inti (eukariotik), sedangkan spesimen ini TIDAK punya membran inti (prokariotik).",
                KingdomType.FUNGI to "Belum tepat. Jamur bersifat eukariotik dan umumnya membentuk hifa, bukan bakteri prokariotik.",
                KingdomType.PLANTAE to "Coba perhatikan ukurannya: spesimen ini bersel satu mikroskopis tanpa jaringan akar, batang, atau daun.",
                KingdomType.ANIMALIA to "Animalia adalah hewan bersel banyak eukariotik, bukan mikroorganisme prokariotik bersel satu."
            )
        )
    )

    fun getMaterialById(id: Int): LearningMaterial =
        materials.firstOrNull { it.id == id } ?: materials.first()

    fun getMissionById(id: String): SpecimenMission =
        missions.firstOrNull { it.id == id } ?: missions.first()
}
