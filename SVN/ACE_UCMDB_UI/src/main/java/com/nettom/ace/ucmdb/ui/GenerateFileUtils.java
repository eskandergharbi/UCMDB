package com.nettom.ace.ucmdb.ui;



import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.vaadin.flow.component.UI;

public class GenerateFileUtils {

  
    public static void generateAndOpenTempFile(byte[] fileBytes, String fileNamePrefix, String fileExtension, String successMessage, String errorMessagePrefix) {
        UI.getCurrent().access(() -> {
            try {
                if (fileBytes == null) {
                    NotificationManager.autoCloseableErrorNotification(errorMessagePrefix + "Failed to generate file.", 3000);
                    return;
                }

              
                File tempFile = File.createTempFile(fileNamePrefix, fileExtension);
              
                String originalFileName = fileNamePrefix + fileExtension;
                File renamedFile = new File(tempFile.getParent(), originalFileName);

                if (tempFile.renameTo(renamedFile)) {
                    tempFile = renamedFile;
                }
                tempFile.deleteOnExit();

                try (FileOutputStream fos = new FileOutputStream(tempFile)) {
                    fos.write(fileBytes);
                }

                if (Desktop.isDesktopSupported()) {
                    Desktop desktop = Desktop.getDesktop();
                    desktop.open(tempFile);
                } else {
                    String os = System.getProperty("os.name").toLowerCase();
                    if (os.contains("win")) {
                        Runtime.getRuntime().exec(new String[]{"cmd", "/c", "start", tempFile.getAbsolutePath()});
                    } else if (os.contains("nix") || os.contains("nux")) {
                        Runtime.getRuntime().exec(new String[]{"xdg-open", tempFile.getAbsolutePath()});
                    } else if (os.contains("mac")) {
                        Runtime.getRuntime().exec(new String[]{"open", tempFile.getAbsolutePath()});
                    } else {
                        NotificationManager.autoCloseableErrorNotification("Unable to open file on this operating system.", 3000);
                    }
                }

                NotificationManager.autoCloseableSuccessNotification(successMessage, 3000);
            } catch (IOException e) {
                NotificationManager.autoCloseableErrorNotification(errorMessagePrefix + "Error opening file: " + e.getMessage(), 3000);
            } catch (Exception e) {
                NotificationManager.autoCloseableErrorNotification(errorMessagePrefix + "Error generating file: " + e.getMessage(), 3000);
            }
        });
    }
}
