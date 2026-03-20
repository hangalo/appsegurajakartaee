
package ecommerce.ficheiros;

import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;

@Named(value = "uploadFile")
@RequestScoped
public class UploadFile {

    private Part filePart;
    private String fileName;

    @Inject
    FacesContext facesContext;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Part getFilePart() {
        return filePart;
    }

    public void setFilePart(Part filePart) {
        this.filePart = filePart;
    }

    public String upload() {

        //obtem o nome do ficheiro
        fileName = getFileName(filePart);

        String userHome = System.getProperty("user.home");

        Path path = Paths.get(userHome, "fotos", fileName);
        File file = path.toFile();

        try (InputStream fileContent = filePart.getInputStream(); FileOutputStream fos = new FileOutputStream(file)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fileContent.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        } catch (IOException ex) {
            System.err.println("Erro"+ex.getLocalizedMessage());;
        }
        FacesMessage info = new FacesMessage("Ficheiro carregado com sucesso!");
        facesContext.addMessage(null, info);

        return null;
    }

    private String getFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        String[] items = contentDisp.split(";");
        for (String s : items) {
            if (s.trim().startsWith("filename")) {
                return s.substring(s.indexOf("=") + 2, s.length() - 1);
            }
        }
        return "";
    }

}
