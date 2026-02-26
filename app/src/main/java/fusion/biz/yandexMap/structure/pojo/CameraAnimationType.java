package fusion.biz.yandexMap.structure.pojo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m57991d2 = {"Lfusion/biz/yandexMap/structure/pojo/CameraAnimationType;", "", "(Ljava/lang/String;I)V", "SMOOTH", "LINEAR", "yandex-map-structure"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CameraAnimationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CameraAnimationType[] $VALUES;
    public static final CameraAnimationType SMOOTH = new CameraAnimationType("SMOOTH", 0);
    public static final CameraAnimationType LINEAR = new CameraAnimationType("LINEAR", 1);

    private static final /* synthetic */ CameraAnimationType[] $values() {
        return new CameraAnimationType[]{SMOOTH, LINEAR};
    }

    static {
        CameraAnimationType[] cameraAnimationTypeArr$values = $values();
        $VALUES = cameraAnimationTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraAnimationTypeArr$values);
    }

    private CameraAnimationType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<CameraAnimationType> getEntries() {
        return $ENTRIES;
    }

    public static CameraAnimationType valueOf(String str) {
        return (CameraAnimationType) Enum.valueOf(CameraAnimationType.class, str);
    }

    public static CameraAnimationType[] values() {
        return (CameraAnimationType[]) $VALUES.clone();
    }
}
