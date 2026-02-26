package fusion.biz.yandexMap.structure.pojo;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lfusion/biz/yandexMap/structure/pojo/CameraUpdateReason;", "", "<init>", "(Ljava/lang/String;I)V", "", "toFusion", "()Ljava/lang/String;", "Companion", "a", "Gestures", "Application", "Unknown", "yandex-map-structure"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CameraUpdateReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CameraUpdateReason[] $VALUES;
    public static final CameraUpdateReason Gestures = new CameraUpdateReason("Gestures", 0);
    public static final CameraUpdateReason Application = new CameraUpdateReason("Application", 1);
    public static final CameraUpdateReason Unknown = new CameraUpdateReason("Unknown", 2);

    /* renamed from: fusion.biz.yandexMap.structure.pojo.CameraUpdateReason$b */
    public /* synthetic */ class C14591b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43116a;

        static {
            int[] iArr = new int[CameraUpdateReason.values().length];
            try {
                iArr[CameraUpdateReason.Gestures.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraUpdateReason.Application.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraUpdateReason.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43116a = iArr;
        }
    }

    private static final /* synthetic */ CameraUpdateReason[] $values() {
        return new CameraUpdateReason[]{Gestures, Application, Unknown};
    }

    static {
        CameraUpdateReason[] cameraUpdateReasonArr$values = $values();
        $VALUES = cameraUpdateReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraUpdateReasonArr$values);
        INSTANCE = new Companion(null);
    }

    private CameraUpdateReason(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<CameraUpdateReason> getEntries() {
        return $ENTRIES;
    }

    public static CameraUpdateReason valueOf(String str) {
        return (CameraUpdateReason) Enum.valueOf(CameraUpdateReason.class, str);
    }

    public static CameraUpdateReason[] values() {
        return (CameraUpdateReason[]) $VALUES.clone();
    }

    @NotNull
    public final String toFusion() {
        int i11 = C14591b.f43116a[ordinal()];
        if (i11 == 1) {
            return "Gestures";
        }
        if (i11 == 2) {
            return "Application";
        }
        if (i11 == 3) {
            return "Unknown";
        }
        throw new NoWhenBranchMatchedException();
    }
}
