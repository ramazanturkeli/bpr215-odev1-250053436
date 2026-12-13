public class DownloadManager {
    private CircularArrayQueue<Download> queue;
    private int pendingMb;

    public DownloadManager() {
        this.queue = new CircularArrayQueue<>();
        this.pendingMb = 0;
    }

    public void add(Download download) {
        queue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (queue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }
        Download finished = queue.dequeue();
        pendingMb -= finished.getSizeMb();
        System.out.println(finished.getFileName() + " indirildi (" + finished.getSizeMb() + " MB)");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("Kuyruk: " + queue + " | Boyut: " + queue.size() + " | Kapasite: " + queue.capacity() + " | Bekleyen: " + pendingMb + " MB");
    }
}