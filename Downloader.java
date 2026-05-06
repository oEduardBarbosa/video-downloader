import java.io.*;
import java.net.URI;
import java.net.http.*;
import java.nio.file.*;

public class VideoDownloader {
    
    public static void main(String[] args) {
        String videoUrl = "https://www.youtube.com/watch?v=P1HFplZDtBc";
        String outputPath = "C:\\Downloads\\aula.mp4";
        
        try {
            downloadVideo(videoUrl, outputPath);
            System.out.println("Download concluído!");
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
    
    public static void downloadVideo(String url, String output) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        
        HttpResponse<InputStream> response = client.send(request, 
                HttpResponse.BodyHandlers.ofInputStream());
        
        Files.copy(response.body(), Paths.get(output), 
                StandardCopyOption.REPLACE_EXISTING);
    }
}