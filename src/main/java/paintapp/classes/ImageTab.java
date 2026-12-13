package paintapp.classes;

import javafx.scene.control.Tab;
import paintapp.controllers.ImageController;
import paintapp.services.FileService;

import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ContextMenu;

/**
 * Represents an individual image tab within the application.
 * Maintains its own image controller, file service, and web sharing preference.
 */
public class ImageTab extends Tab {

    private final ImageController imageController;
    private final FileService fileService;

    private final CheckMenuItem shareOnWebItem;

    /**
     * Creates a new image tab.
     * @param title the text displayed on the tab
     */
    public ImageTab(String title) {
        super(title);

        imageController = new ImageController();
        fileService = new FileService();

        shareOnWebItem = new CheckMenuItem("Show on webserver");
        ContextMenu tabMenu = new ContextMenu(shareOnWebItem);
        setContextMenu(tabMenu);

        setContent(imageController.getScrollPane());
        setClosable(false);
    }

    /**
     * Returns the controller responsible for this tab's image.
     * @return the tab's image controller
     */
    public ImageController getImageController() {
        return imageController;
    }
    /**
     * Returns the file service associated with this tab.
     * @return the tab's file service
     */
    public FileService getFileService() {
        return fileService;
    }
    /**
     * Checks whether the tab is selected for web sharing.
     * @return true if the image should appear in the web gallery
     */
    public boolean isSharedOnWeb() {
        return shareOnWebItem.isSelected();
    }

}