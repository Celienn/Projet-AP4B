package fr.utbm.ap4b.view;

import fr.utbm.ap4b.model.CourseType;

public class CourseViewData {

    private final int uid;
    private final int sourceUid;
    private final int targetUid;
    private final int length;
    private final CourseType type;
    private Integer ownerPlayerId;  // Pas final car : 
                                    // 0 si la route n'est pas prise par un joueur, 
                                    // et change de valeur si prise par une joueur

    public CourseViewData(int uid, int sourceUid, int targetUid, int length, CourseType type, Integer ownerPlayerId) {
        this.uid = uid;
        this.sourceUid = sourceUid;
        this.targetUid = targetUid;
        this.length = length;
        this.type = type;
        this.ownerPlayerId = ownerPlayerId;
    }

    public int getUid() {
        return this.uid;
    }

    public int getSourceUid() {
        return this.sourceUid;
    }

    public int getTargetUid() {
        return this.targetUid;
    }

    public int getLength() {
        return this.length;
    }

    public CourseType getType() {
        return this.type;
    }

    public Integer getOwnerPlayerId() {
        return this.ownerPlayerId;
    }
}
