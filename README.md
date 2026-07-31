# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi **Sistem Pendaftaran Event Trail "Almatsay 9 Trail Adventure"** menggunakan Java sebagai tugas akhir dari mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini menerima input berupa data club, data rider, kategori trail, ukuran jersey, dan status pembayaran, kemudian memberikan output berupa informasi peserta yang telah terdaftar pada event trail.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overriding (Polymorphism), Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

### 1. **Class**

Class adalah template atau blueprint dari object. Pada kode ini, `Event`, `Club`, `Rider`, `Kategori`, `FunTrail`, `ExtremeTrail`, `Pendaftaran`, dan `Main` adalah contoh dari class.

```java
public class Rider {
    ...
}

public class Club {
    ...
}

public class Main {
    ...
}
```

### 2. **Object**

Object adalah instance dari class. Pada kode ini, `new Event()`, `new Club()`, dan `new Rider()` adalah contoh pembuatan object.

```java
Event event = new Event(
    "Almatsay 9 Trail Adventure",
    "Kiram Park",
    "20 September 2026"
);

Club club = new Club(idClub, namaClub, asal);

Rider rider = new Rider(
    nama,
    umur,
    noHp,
    motor,
    ukuranJersey,
    club
);
```

### 3. **Atribut**

Atribut adalah variabel yang ada dalam class. Pada kode ini, `namaRider`, `motor`, `ukuranJersey`, `club`, dan `sudahDaftar` adalah contoh atribut.

```java
private String noRider;
private String namaRider;
private int umur;
private String noHp;
private String motor;
private String ukuranJersey;
private Club club;
private boolean sudahDaftar;
```

### 4. **Constructor**

Constructor adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Rider`.

```java
public Rider(String namaRider, int umur, String noHp,
             String motor, String ukuranJersey, Club club){
    ...
}
```

### 5. **Mutator**

Mutator atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setUkuranJersey()` adalah contoh method mutator.

```java
public void setUkuranJersey(String ukuranJersey){
    this.ukuranJersey = ukuranJersey;
}
```

### 6. **Accessor**

Accessor atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getUkuranJersey()` adalah contoh method accessor.

```java
public String getUkuranJersey(){
    return ukuranJersey;
}
```

### 7. **Encapsulation**

Encapsulation adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method getter dan setter. Pada kode ini, atribut `namaRider`, `motor`, dan `ukuranJersey` dienkapsulasi.

```java
private String namaRider;
private String motor;
private String ukuranJersey;
```

### 8. **Inheritance**

Inheritance adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `FunTrail` dan `ExtremeTrail` mewarisi class `Kategori` dengan sintaks `extends`.

```java
public class FunTrail extends Kategori {
    ...
}

public class ExtremeTrail extends Kategori {
    ...
}
```

### 9. **Polymorphism**

Polymorphism adalah konsep di mana sebuah method dapat memiliki implementasi yang berbeda. Pada kode ini, method `hitungBiaya()` pada class `FunTrail` dan `ExtremeTrail` merupakan override dari method `hitungBiaya()` pada class `Kategori`.

```java
@Override
public double hitungBiaya(){
    return biaya;
}
```

### 10. **Seleksi**

Seleksi adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dan `switch`.

```java
if(riderPilih.isSudahDaftar()){
    System.out.println("Rider sudah terdaftar!");
}

switch(pilihJersey){
    case 1:
        ukuranJersey = "S";
        break;
    default:
        ukuranJersey = "L";
}
```

### 11. **Perulangan**

Perulangan adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan `for` dan `do while`.

```java
for(int i = 0; i < jumlahClub; i++){
    daftarClub[i].tampilkanClub();
}

do{

}while(pilihan != 5);
```

### 12. **Input Output Sederhana**

Input Output Sederhana digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println()` untuk menampilkan output.

```java
Scanner input = new Scanner(System.in);

System.out.print("Nama Rider : ");
String nama = input.nextLine();

System.out.println("Data berhasil disimpan.");
```

### 13. **Array**

Array adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, digunakan array untuk menyimpan data club, rider, dan pendaftaran.

```java
Club[] daftarClub = new Club[100];

Rider[] daftarRider = new Rider[100];

Pendaftaran[] daftarPendaftaran = new Pendaftaran[100];
```

### 14. **Error Handling**

Error Handling digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani kesalahan input.

```java
try{
    pilihan = input.nextInt();
}catch(Exception e){
    System.out.println("Input harus berupa angka!");
}
```

## Usulan nilai

| No  | Materi         | Nilai |
| :--: | -------------- | :---: |
| 1 | Class | 5 |
| 2 | Object | 5 |
| 3 | Atribut | 5 |
| 4 | Constructor | 5 |
| 5 | Mutator | 5 |
| 6 | Accessor | 5 |
| 7 | Encapsulation | 5 |
| 8 | Inheritance | 5 |
| 9 | Polymorphism | 10 |
| 10 | Seleksi | 5 |
| 11 | Perulangan | 5 |
| 12 | IO Sederhana | 10 |
| 13 | Array | 15 |
| 14 | Error Handling | 15 |
| | **TOTAL** | **100** |

## Pembuat

Nama : **Balqis**

NPM : **2410010076**
