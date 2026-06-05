import java.io.Serializable;

// Wajib implements Serializable untuk Object Serialization
public class Member implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String nama;

    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nama: " + nama;
    }
}