package fr.utbm.ap4b.view;

import java.util.function.Consumer;
import fr.utbm.ap4b.model.CourseType;

public class HandPanel extends CardCollectionPanel<CourseCardViewData> {

    private Consumer<CourseType> colorSelectionListener;

    public HandPanel() {
        super(new CourseCardRenderer());
    }

    public void setColorSelectionListener(Consumer<CourseType> listener) {
        this.colorSelectionListener = listener;
    }

    private void onCardSelected(CourseType color) {
        if (colorSelectionListener != null) {
            colorSelectionListener.accept(color);
        }
    }

}
