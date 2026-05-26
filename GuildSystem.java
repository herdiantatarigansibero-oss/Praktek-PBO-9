import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {
    public static void main(String[] args) {
        
        // ==================================================
        // 1. SET (Pencegahan KTP Dobel)
        // ==================================================
        // Menggunakan HashSet untuk memastikan ID bersifat unik ( uniqueness )
        HashSet<String> registeredID = new HashSet<>();
        
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Upaya memasukkan ID yang sama (dobel), secara otomatis akan diabaikan oleh Set
        
        // ==================================================
        // 2. LIST (History Log)
        // ==================================================
        // Menggunakan ArrayList untuk menyimpan riwayat login secara berurutan
        ArrayList<String> loginHistory = new ArrayList<>();
        
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");
        
        // ==================================================
        // 3. MAP (Database Cepat)
        // ==================================================
        // Menggunakan HashMap untuk relasi Key (ID) dan Value (Job Class)
        HashMap<String, String> memberJob = new HashMap<>();
        
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");
        
        // ==================================================
        // OUTPUT (PRINT KE TERMINAL)
        // ==================================================
        System.out.println("=== GUILD SYSTEM REPORT ===");
        
        // A. Print Ukuran Set (Bukti tidak ada duplikasi)
        System.out.println("Total Registered Unique ID: " + registeredID.size());
        
        // B. Looping pada List untuk print history
        System.out.println("\n--- Login History Log ---");
        for (String log : loginHistory) {
            System.out.println(log);
        }
        
        // C. Ambil data Job dari Map menggunakan Key "A02"
        System.out.println("\n--- Job Class Check ---");
        // // Ambil data Job dari ID "A02" secara instan menggunakan method .get()
        // Penjelasan: Method .get(key) mencari Value berdasarkan Key yang diberikan.
        String jobA02 = memberJob.get("A02"); 
        
        System.out.println("Job Class for ID A02: " + jobA02);
    }
}