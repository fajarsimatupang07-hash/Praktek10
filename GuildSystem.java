import java.io.*;
import java.util.ArrayList;

public class GuildSystem {
    public static void main(String[] args) {
        String filename = "guild_data.dat";

        // --- PROSES SAVE (Skenario Pertama) ---
        ArrayList<Member> guildList = new ArrayList<>();
        guildList.add(new Member("M01", "Royson"));
        guildList.add(new Member("M02", "Budi"));
        guildList.add(new Member("M03", "Andi"));

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(guildList);
            System.out.println("Data berhasil disimpan.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // --- PROSES LOAD (Skenario Kedua) ---
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            
            // SYARAT MUTLAK: Downcasting hasil readObject menjadi ArrayList<Member>
            // Melakukan downcasting dari Object menjadi ArrayList<Member> agar bisa diolah kembali
            ArrayList<Member> loadedList = (ArrayList<Member>) ois.readObject();

            // Gunakan Foreach loop untuk mencetak data
            for (Member m : loadedList) {
                System.out.println(m);
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}