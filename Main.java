public class Main {

    public static void main(String[] args) {

        // membuat objek akun
        BankAccount akun = new BankAccount("ACC-001", "Dafa");

        // menampilkan data awal
        System.out.println("Nama Pemilik : " + akun.getOwnerName());
        System.out.println("Saldo Awal   : " + akun.getBalance());

        System.out.println();

        // deposit berhasil
        akun.deposit(500000);

        // deposit gagal
        akun.deposit(-100);

        System.out.println();

        // withdraw gagal
        akun.withdraw(1000000);

        // withdraw berhasil
        akun.withdraw(200000);

        System.out.println();

        // saldo akhir
        System.out.println("Saldo Akhir  : " + akun.getBalance());
    }
}