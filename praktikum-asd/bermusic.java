import java.util.*;

// Node untuk Linked List (lagu)
class Song {
    String title;
    String artist;
    Song next;
    Song prev;

    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
        this.next = null;
        this.prev = null;
    }
}

// Playlist pakai Doubly Linked List
class Playlist {
    private Song head, tail, current;

    public void addSong(String title, String artist) {
        Song newSong = new Song(title, artist);
        if (head == null) {
            head = tail = newSong;
        } else {
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong;
        }
        System.out.println("\nLagu \"" + title + "\" berhasil ditambahkan!\n");
    }

    public void removeSong(String title) {
        if (head == null) {
            System.out.println("\nPlaylist kosong.\n");
            return;
        }

        Song temp = head;
        while (temp != null && !temp.title.equalsIgnoreCase(title)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("\nLagu tidak ditemukan.\n");
            return;
        }

        if (temp == head) head = head.next;
        if (temp == tail) tail = tail.prev;
        if (temp.prev != null) temp.prev.next = temp.next;
        if (temp.next != null) temp.next.prev = temp.prev;

        System.out.println("\nLagu \"" + title + "\" berhasil dihapus!\n");
    }

    public void display() {
        if (head == null) {
            System.out.println("\nPlaylist kosong.\n");
            return;
        }
        Song temp = head;
        System.out.println("\n=== Playlist Lagu ===");
        while (temp != null) {
            System.out.println("- " + temp.title + " | " + temp.artist);
            temp = temp.next;
        }
        System.out.println();
    }

    public void searchSong(String title) {
        Song temp = head;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                System.out.println("\nLagu ditemukan: " + temp.title + " - " + temp.artist + "\n");
                return;
            }
            temp = temp.next;
        }
        System.out.println("\nLagu \"" + title + "\" tidak ada di playlist.\n");
    }

    public void playFirst() {
        if (head == null) {
            System.out.println("\nPlaylist kosong.\n");
            return;
        }
        current = head;
        System.out.println("\nMemutar lagu: " + current.title + " - " + current.artist + "\n");
    }

    public void playNext() {
        if (current == null || current.next == null) {
            System.out.println("\nTidak ada lagu berikutnya.\n");
            return;
        }
        current = current.next;
        System.out.println("\nMemutar lagu berikutnya: " + current.title + " - " + current.artist + "\n");
    }

    public void playPrev() {
        if (current == null || current.prev == null) {
            System.out.println("\nTidak ada lagu sebelumnya.\n");
            return;
        }
        current = current.prev;
        System.out.println("\nMemutar lagu sebelumnya: " + current.title + " - " + current.artist + "\n");
    }

    public void shuffle() {
        if (head == null) {
            System.out.println("\nPlaylist kosong.\n");
            return;
        }

        List<Song> songs = new ArrayList<>();
        Song temp = head;
        while (temp != null) {
            songs.add(temp);
            temp = temp.next;
        }

        Collections.shuffle(songs);

        head = songs.get(0);
        head.prev = null;
        for (int i = 1; i < songs.size(); i++) {
            songs.get(i - 1).next = songs.get(i);
            songs.get(i).prev = songs.get(i - 1);
        }
        tail = songs.get(songs.size() - 1);
        tail.next = null;

        System.out.println("\nPlaylist berhasil di-shuffle!\n");
    }

    public int countSongs() {
        int count = 0;
        Song temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
}

// Main class aplikasi dengan validasi input
public class bermusic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Playlist playlist = new Playlist();
        int pilihan = 0;

        while (true) {
            System.out.println("=== APLIKASI PLAYLIST MUSIC ===");
            System.out.println("1. Tambah Lagu");
            System.out.println("2. Hapus Lagu");
            System.out.println("3. Lihat Playlist");
            System.out.println("4. Cari Lagu");
            System.out.println("5. Play First");
            System.out.println("6. Play Next");
            System.out.println("7. Play Previous");
            System.out.println("8. Shuffle Playlist");
            System.out.println("9. Hitung Jumlah Lagu");
            System.out.println("10. Keluar");

            // Validasi input angka menu
            while (true) {
                System.out.print("Pilih menu (1-10): ");
                if (sc.hasNextInt()) {
                    pilihan = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    if (pilihan >= 1 && pilihan <= 10) break;
                    else System.out.println("⚠️ Pilih angka antara 1 sampai 10!");
                } else {
                    System.out.println("⚠️ Input harus berupa angka!");
                    sc.nextLine(); // buang input salah
                }
            }

            switch (pilihan) {
                case 1:
                    String title, artist;
                    do {
                        System.out.print("Judul lagu: ");
                        title = sc.nextLine().trim();
                    } while (title.isEmpty());

                    do {
                        System.out.print("Nama artis: ");
                        artist = sc.nextLine().trim();
                    } while (artist.isEmpty());

                    playlist.addSong(title, artist);
                    break;

                case 2:
                    System.out.print("Judul lagu yang ingin dihapus: ");
                    String removeTitle = sc.nextLine().trim();
                    playlist.removeSong(removeTitle);
                    break;

                case 3:
                    playlist.display();
                    break;

                case 4:
                    System.out.print("Judul lagu yang dicari: ");
                    String searchTitle = sc.nextLine().trim();
                    playlist.searchSong(searchTitle);
                    break;

                case 5:
                    playlist.playFirst();
                    break;

                case 6:
                    playlist.playNext();
                    break;

                case 7:
                    playlist.playPrev();
                    break;

                case 8:
                    playlist.shuffle();
                    break;

                case 9:
                    System.out.println("\nJumlah lagu dalam playlist: " + playlist.countSongs() + "\n");
                    break;

                case 10:
                    System.out.println("\nTerima kasih telah menggunakan aplikasi.");
                    sc.close();
                    return;
            }
        }
    }
}
