import java.util.HashMap;
import java.util.NoSuchElementException;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KamusMini extends Application {

    // Pasangan kata (Inggris -> Indonesia), dimuat ke HashMap saat program dibuat
    private static final String[][] DATA = {
            {"book", "buku"}, {"pen", "pena"}, {"pencil", "pensil"}, {"table", "meja"},
            {"chair", "kursi"}, {"door", "pintu"}, {"window", "jendela"}, {"house", "rumah"},
            {"school", "sekolah"}, {"teacher", "guru"}, {"student", "siswa"}, {"friend", "teman"},
            {"family", "keluarga"}, {"father", "ayah"}, {"mother", "ibu"}, {"child", "anak"},
            {"man", "pria"}, {"woman", "wanita"}, {"water", "air"}, {"fire", "api"},
            {"earth", "bumi"}, {"wind", "angin"}, {"sun", "matahari"}, {"moon", "bulan"},
            {"star", "bintang"}, {"sky", "langit"}, {"rain", "hujan"}, {"cloud", "awan"},
            {"tree", "pohon"}, {"flower", "bunga"}, {"grass", "rumput"}, {"river", "sungai"},
            {"sea", "laut"}, {"mountain", "gunung"}, {"road", "jalan"}, {"car", "mobil"},
            {"bicycle", "sepeda"}, {"motorcycle", "sepeda motor"}, {"train", "kereta"},
            {"airplane", "pesawat"}, {"ship", "kapal"}, {"bus", "bus"}, {"food", "makanan"},
            {"rice", "nasi"}, {"bread", "roti"}, {"egg", "telur"}, {"meat", "daging"},
            {"fish", "ikan"}, {"chicken", "ayam"}, {"fruit", "buah"}, {"apple", "apel"},
            {"banana", "pisang"}, {"milk", "susu"}, {"coffee", "kopi"}, {"tea", "teh"},
            {"sugar", "gula"}, {"salt", "garam"}, {"eat", "makan"}, {"drink", "minum"},
            {"sleep", "tidur"}, {"walk", "berjalan"}, {"run", "berlari"}, {"read", "membaca"},
            {"write", "menulis"}, {"speak", "berbicara"}, {"listen", "mendengarkan"},
            {"see", "melihat"}, {"buy", "membeli"}, {"sell", "menjual"}, {"open", "membuka"},
            {"close", "menutup"}, {"come", "datang"}, {"go", "pergi"}, {"sit", "duduk"},
            {"stand", "berdiri"}, {"give", "memberi"}, {"take", "mengambil"}, {"love", "cinta"},
            {"happy", "bahagia"}, {"sad", "sedih"}, {"angry", "marah"}, {"big", "besar"},
            {"small", "kecil"}, {"long", "panjang"}, {"short", "pendek"}, {"hot", "panas"},
            {"cold", "dingin"}, {"new", "baru"}, {"old", "tua"}, {"good", "baik"},
            {"bad", "buruk"}, {"beautiful", "cantik"}, {"fast", "cepat"}, {"slow", "lambat"},
            {"easy", "mudah"}, {"difficult", "sulit"}, {"red", "merah"}, {"blue", "biru"},
            {"green", "hijau"}, {"yellow", "kuning"}, {"black", "hitam"}, {"white", "putih"},
            {"one", "satu"}, {"two", "dua"}, {"three", "tiga"}, {"four", "empat"},
            {"five", "lima"}, {"ten", "sepuluh"}, {"hundred", "seratus"}, {"day", "hari"},
            {"night", "malam"}, {"morning", "pagi"}, {"computer", "komputer"},
            {"phone", "telepon"}, {"money", "uang"}, {"time", "waktu"}, {"year", "tahun"},
            {"city", "kota"}, {"country", "negara"}, {"language", "bahasa"}, {"name", "nama"},
            {"hand", "tangan"}, {"head", "kepala"}, {"eye", "mata"}, {"ear", "telinga"}
    };

    private final HashMap<String, String> kamus = new HashMap<>();

    public KamusMini() {
        for (String[] pasangan : DATA) {
            kamus.put(pasangan[0], pasangan[1]);
        }
    }

    // Mengembalikan terjemahan, atau melempar exception jika get(k) bernilai null
    String cari(String kata) {
        String hasil = kamus.get(kata.trim().toLowerCase());
        if (hasil == null) {
            throw new NoSuchElementException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    int jumlahKata() {
        return kamus.size();
    }

    private static String gayaInput(String warnaBorder, String warnaIsi) {
        return "-fx-background-color: " + warnaIsi + "; -fx-border-color: " + warnaBorder
                + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 15px;"
                + " -fx-text-fill: #1B2333; -fx-padding: 0 12 0 12;";
    }

    private static Label teks(String isi) {
        Label label = new Label(isi);
        label.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #1B2333;");
        return label;
    }

    @Override
    public void start(Stage stage) {
        String gayaNormal = gayaInput("#B8C1D3", "white");
        String gayaError = gayaInput("#C0392B", "white");

        Label judul = new Label("Kamus Mini");
        judul.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #1B2333;");
        Label subjudul = new Label("Inggris → Indonesia");
        subjudul.setStyle("-fx-font-size: 13px; -fx-text-fill: #5B6577;");
        VBox header = new VBox(4, judul, subjudul);
        header.setAlignment(Pos.CENTER);

        TextField txtKata = new TextField();
        txtKata.setPrefHeight(40);
        txtKata.setStyle(gayaNormal);

        TextField txtTerjemahan = new TextField();
        txtTerjemahan.setEditable(false);
        txtTerjemahan.setPrefHeight(40);
        txtTerjemahan.setStyle(gayaInput("#D9DFEA", "#F4F6FA") + " -fx-font-weight: bold;");

        Button btnTerjemahkan = new Button("Terjemahkan");
        btnTerjemahkan.setMaxWidth(Double.MAX_VALUE);
        btnTerjemahkan.setPrefHeight(44);
        btnTerjemahkan.setStyle("-fx-background-color: #2F5BEA; -fx-text-fill: white; -fx-font-size: 15px;"
                + " -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");

        VBox kartu = new VBox(16,
                new VBox(6, teks("Kata"), txtKata),
                btnTerjemahkan,
                new VBox(6, teks("Terjemahan"), txtTerjemahan));
        kartu.setPadding(new Insets(20));
        kartu.setStyle("-fx-background-color: white; -fx-border-color: #D9DFEA;"
                + " -fx-border-radius: 12; -fx-background-radius: 12;");

        Runnable terjemahkan = () -> {
            try {
                txtTerjemahan.setText(cari(txtKata.getText()));
                txtKata.setStyle(gayaNormal);
            } catch (NoSuchElementException e) {
                txtTerjemahan.clear();
                txtKata.setStyle(gayaError);
                Alert peringatan = new Alert(Alert.AlertType.WARNING, e.getMessage());
                peringatan.setTitle("Peringatan");
                peringatan.setHeaderText(null);
                peringatan.showAndWait();
            }
        };
        btnTerjemahkan.setOnAction(e -> terjemahkan.run());
        txtKata.setOnAction(e -> terjemahkan.run());

        VBox root = new VBox(20, header, kartu);
        root.setPadding(new Insets(28));
        root.setStyle("-fx-background-color: #EEF1F7;");

        stage.setTitle("Kamus Mini");
        stage.setScene(new Scene(root, 420, 380));
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}