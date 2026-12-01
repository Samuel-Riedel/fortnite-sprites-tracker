import java.time.LocalDate;
import java.util.ArrayList;

public class SavedSprite {
    private String apiId;
    private boolean owned;
    private boolean mastered;
    private LocalDate dateObtained;

    public SavedSprite(String apiId, boolean owned, boolean mastered, LocalDate dateObtained) {
        this.apiId = apiId;
        this.owned = owned;
        this.mastered = mastered;
        this.dateObtained = dateObtained;
    }

    public SavedSprite() {

    }

    public String getApiId() {
        return this.apiId;
    }

    public void setApiId(String apiId) {
        this.apiId = apiId;
    }

    public boolean isOwned() {
        return this.owned;
    }

    public void setOwned(boolean owned) {
        this.owned = owned;
    }

    public boolean isMastered() {
        return this.mastered;
    }

    public void setMastered(boolean mastered) {
        this.mastered = mastered;
    }

    public LocalDate getDateObtained() {
        return this.dateObtained;
    }

    public void setDateObtained(LocalDate dateObtained) {
        this.dateObtained = dateObtained;
    }
}
