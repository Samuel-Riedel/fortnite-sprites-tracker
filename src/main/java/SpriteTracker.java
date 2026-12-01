import java.util.ArrayList;

public class SpriteTracker {

  ArrayList<Sprite> spriteList = new ArrayList<Sprite>();

  public void addSprite(Sprite sprite) {
    spriteList.add(sprite);
  }

  ArrayList<Sprite> getSpriteList() {
    return this.spriteList;
  }

  public void displaySprites() {
    for (int i = 0; i < spriteList.size(); i++) {
      System.out.println(spriteList.get(i).toString());

    }
  }

  public void removeSprite(Sprite sprite) {
    spriteList.remove(sprite);

  }

  public Sprite findSpriteById(int id) {
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).id == id)
        return spriteList.get(i);
    }
    return null;
  }

  public Sprite findSpriteByName(String name) {
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).name.equalsIgnoreCase(name))
        return spriteList.get(i);
    }
    return null;
  }

  public void markAsOwned(int id) {
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).id == id)
        spriteList.get(i).owned = true;
    }
  }

  public void markAsMastered(int id) {
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).id == id)
        spriteList.get(i).mastered = true;
    }
  }

  public ArrayList<Sprite> findMissingSprites() {
    ArrayList<Sprite> missingSpritesList = new ArrayList<Sprite>();
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).owned == false)
        missingSpritesList.add(spriteList.get(i));
    }
    return missingSpritesList;

  }

  public int countOwnedSprites() {
    int ownedSpriteCounter = 0;
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).owned == true)
        ownedSpriteCounter += 1;
    }
    return ownedSpriteCounter;
  }

  public int countMasteredSprites() {
    int masteredSpriteCounter = 0;
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).mastered == true)
        masteredSpriteCounter += 1;
    }
    return masteredSpriteCounter;
  }

  public int countMissingSprites() {
    int missingSpriteCounter = 0;
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).isMissing() == true)
        missingSpriteCounter += 1;
    }
    return missingSpriteCounter;
  }

  public void showOwnedSprites() {
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).owned == true) {
        System.out.println("Id: " + spriteList.get(i).id + " Name: " + spriteList.get(i).name);
      }
    }
  }

  public void showMasteredSprites() {
    for (int i = 0; i < spriteList.size(); i++) {
      if (spriteList.get(i).mastered == true) {
        System.out.println("Id: " + spriteList.get(i).id + " Name: " + spriteList.get(i).name + " Mastered: "
            + spriteList.get(i).mastered); // The last print of code does not make sense to print
      }
    }
  }

  public ArrayList<SavedSprite> createSavedSprites() {// thisis the name of the method
    ArrayList<SavedSprite> playerSprites = new ArrayList<SavedSprite>(); // this contains a variable which will store an
                                                                         // object ? or a list ? i dont know

    for (int i = 0; i < spriteList.size(); i++) { // here i initializd the for loop
      if (spriteList.get(i).mastered == true || spriteList.get(i).owned == true) {// this is the condition of the for
                                                                                  // loop
                                                                                  // loop
        Sprite currentSprite = spriteList.get(i);
        SavedSprite ownedOrMasteredSprite = new SavedSprite(
            currentSprite.apiId,
            currentSprite.owned,
            currentSprite.mastered,
            null);
        System.out.println(spriteList.get(i)); // here i print each one of the objects im iterating from the list called
                                               // spriteList which contains all the sprites from the fortniteApi
        playerSprites.add(ownedOrMasteredSprite);// here i store each one of the sprites that are true for mi condition
                                                 // i created on the if loop
      }

    }
    return playerSprites;// here i return the object i think it need to be a list and not a an object

  }

}