# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini merupakan aplikasi **Sistem Pendaftaran Event Trail "Almatsay 9 Trail Adventure"** yang dibuat menggunakan bahasa pemrograman Java sebagai tugas akhir mata kuliah **Pemrograman Berbasis Objek 1**.

## Deskripsi

Aplikasi ini digunakan untuk membantu panitia dalam mengelola proses pendaftaran peserta event trail. Program menyediakan fitur pengelolaan data club, data rider, pemilihan kategori trail, ukuran jersey, status pembayaran, serta menampilkan daftar peserta yang telah terdaftar.

Aplikasi ini mengimplementasikan konsep-konsep penting dalam Pemrograman Berorientasi Objek (Object Oriented Programming/OOP) seperti **Class, Object, Atribut, Constructor, Mutator (Setter), Accessor (Getter), Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, Input Output Sederhana, Array, dan Error Handling.**

---

# Penjelasan Kode

## 1. Class

Class merupakan blueprint atau cetakan untuk membuat object.

Class yang digunakan pada proyek ini yaitu:

- Event
- Club
- Rider
- Kategori
- FunTrail
- ExtremeTrail
- Pendaftaran
- Main

```java
public class Rider {

}

public class Club {

}

public class Main {

}
```

---

## 2. Object

Object merupakan hasil dari pembuatan class.

```java
Event event = new Event(
        "Almatsay 9 Trail Adventure",
        "Kiram Park",
        "20 September 2026");

Club club = new Club(idClub, namaClub, asal);

Rider rider = new Rider(
        nama,
        umur,
        noHp,
        motor,
        ukuranJersey,
        club);
```

---

## 3. Atribut

Atribut merupakan data yang dimiliki oleh suatu class.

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

---

## 4. Constructor

Constructor digunakan saat object pertama kali dibuat.

```java
public Rider(String namaRider, int umur, String noHp,
             String motor, String ukuranJersey, Club club){

}
```

---

## 5. Mutator (Setter)

Setter digunakan untuk mengubah nilai atribut.

```java
public void setUkuranJersey(String ukuranJersey){
    this.ukuranJersey = ukuranJersey;
}
```

---

## 6. Accessor (Getter)

Getter digunakan untuk mengambil nilai atribut.

```java
public String getUkuranJersey(){
    return ukuranJersey;
}
```

---

## 7. Encapsulation

Encapsulation diterapkan dengan menjadikan atribut bersifat private dan hanya dapat diakses melalui getter dan setter.

```java
private String namaRider;
private String motor;
private String ukuranJersey;
```

---

## 8. Inheritance

Konsep inheritance diterapkan pada class **FunTrail** dan **ExtremeTrail** yang mewarisi class **Kategori**.

```java
public class FunTrail extends Kategori{

}

public class ExtremeTrail extends Kategori{

}
```

---

## 9. Polymorphism

Polymorphism diterapkan menggunakan method overriding.

```java
@Override
public double hitungBiaya(){
    return biaya;
}
```

---

## 10. Seleksi

Program menggunakan seleksi **if-else** dan **switch-case**.

```java
if(riderPilih.isSudahDaftar()){
    System.out.println("Rider sudah terdaftar!");
}

switch(pilihJersey){
    case 1:
        ukuranJersey = "S";
        break;
}
```

---

## 11. Perulangan

Program menggunakan perulangan **for** dan **do-while**.

```java
for(int i=0;i<jumlahClub;i++){
    daftarClub[i].tampilkanClub();
}

do{

}while(pilihan!=5);
```

---

## 12. Input Output Sederhana

Input dilakukan menggunakan Scanner dan output menggunakan System.out.println().

```java
Scanner input = new Scanner(System.in);

System.out.print("Nama Rider : ");
String nama = input.nextLine();

System.out.println("Data berhasil disimpan.");
```

---

## 13. Array

Array digunakan untuk menyimpan data club, rider, dan pendaftaran.

```java
Club[] daftarClub = new Club[100];

Rider[] daftarRider = new Rider[100];

Pendaftaran[] daftarPendaftaran = new Pendaftaran[100];
```

---

## 14. Error Handling

Program menggunakan try-catch untuk menangani kesalahan input dari pengguna.

```java
try{
    pilihan = input.nextInt();
}catch(Exception e){
    System.out.println("Input harus berupa angka!");
}
```

---

# Fitur Program

- Menambahkan Data Club
- Menambahkan Data Rider
- Pendaftaran Event Trail
- Pilihan Kategori Fun Trail
- Pilihan Kategori Extreme Trail
- Nomor Rider Otomatis
- Nomor Pendaftaran Otomatis
- Input Ukuran Jersey
- Status Pembayaran
- Menampilkan Daftar Peserta Event

---

# Struktur Class

```text
Main
│
├── Event
├── Club
├── Rider
├── Kategori
│     ├── FunTrail
│     └── ExtremeTrail
└── Pendaftaran
```

---

# Usulan Nilai

| No | Materi      | Nilai |
|:--:|-------------|:----:|
| 1  |Class           |5|
| 2  |Object          |5|
| 3  |Atribut         |5|
| 4  |Constructor     |5|
| 5  |Mutator         |5|
| 6  |Accessor        |5|
| 7  |Encapsulation   |5|
| 8  |Inheritance     |5|
| 9  |Polymorphism    |10|
| 10 |Seleksi         |5|
| 11 |Perulangan      |5|
| 12 |IO Sederhana    |10|
| 13 |Array           |15|
| 14 |Error Handling  |15|
||**TOTAL**        |**100**|

---

# Pembuat

**Nama : Balqis**

**NPM : 2410010076**

**Kelas : 4A Teknik Informatika Reguler Banjarbaru**

**Mata Kuliah : Pemrograman Berbasis Objek 1**

**Judul Proyek : Sistem Pendaftaran Event Trail "Almatsay 9 Trail Adventure"**