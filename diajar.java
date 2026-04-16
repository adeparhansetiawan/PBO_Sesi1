import javax.swing.JOptionPane;
    public class diajar {
        public static void main(String[] args) {
            
            // Menampilkan input dialog
            String pelajaran = JOptionPane.showInputDialog(
                    "Anda sedang belajar apa?"  
            );
            // Menampilan message dialog
            JOptionPane.showMessageDialog(
                null,
                "Belajar " + pelajaran + " sangat mudah"
            );
        }        
}
