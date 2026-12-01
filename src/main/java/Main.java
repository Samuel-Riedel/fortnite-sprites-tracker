
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        SpriteTracker tracker = new SpriteTracker();
        SpriteApiClient apiTracker = new SpriteApiClient();
        JsonStorage jsonStorage = new JsonStorage();

        // Fetch sprites from the Fortnite API
        ArrayList<Sprite> returnedSprite = apiTracker.fetchSprites();

        // Add sprites to the tracker
        for (int i = 0; i < returnedSprite.size(); i++) {
            tracker.addSprite(returnedSprite.get(i));
        }

        // Test collection management
        tracker.markAsOwned(1);
        tracker.markAsMastered(1);
        tracker.markAsOwned(3);
        tracker.markAsOwned(5);

        // Display collection statistics
        System.out.println("Owned sprites: " + tracker.countOwnedSprites());
        System.out.println("Mastered sprites: " + tracker.countMasteredSprites());
        System.out.println("Missing sprites: " + tracker.countMissingSprites());

        // Display mastered sprites
        tracker.showMasteredSprites();

        // Convert the tracker collection into SavedSprite objects
        ArrayList<SavedSprite> savedSprites = tracker.createSavedSprites();

        // Save the player's collection to JSON
        jsonStorage.saveSprites(savedSprites);

        // Load the collection from JSON
        ArrayList<SavedSprite> deserializedJson = jsonStorage.loadSprites();

        // Display loaded collection information
        System.out.println("Saved sprites: " + deserializedJson.size());
    }
}
