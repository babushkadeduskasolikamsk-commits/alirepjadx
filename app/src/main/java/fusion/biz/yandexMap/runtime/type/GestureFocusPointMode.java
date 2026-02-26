package fusion.biz.yandexMap.runtime.type;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lfusion/biz/yandexMap/runtime/type/GestureFocusPointMode;", "", "<init>", "(Ljava/lang/String;I)V", "", "toFusion", "()Ljava/lang/String;", "Companion", "a", "AffectsTapGestures", "AffectsAllGestures", "yandex-map-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class GestureFocusPointMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GestureFocusPointMode[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final GestureFocusPointMode AffectsTapGestures = new GestureFocusPointMode("AffectsTapGestures", 0);
    public static final GestureFocusPointMode AffectsAllGestures = new GestureFocusPointMode("AffectsAllGestures", 1);

    /* renamed from: fusion.biz.yandexMap.runtime.type.GestureFocusPointMode$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final GestureFocusPointMode m51252a(Object obj) {
            return Intrinsics.areEqual(obj, "yandexMap_mapWindowConfig_gestureFocusPointMode_affectsTapGestures") ? GestureFocusPointMode.AffectsTapGestures : Intrinsics.areEqual(obj, "yandexMap_mapWindowConfig_gestureFocusPointMode_affectsAllGestures") ? GestureFocusPointMode.AffectsAllGestures : GestureFocusPointMode.AffectsTapGestures;
        }

        public Companion() {
        }
    }

    /* renamed from: fusion.biz.yandexMap.runtime.type.GestureFocusPointMode$b */
    public /* synthetic */ class C14587b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43114a;

        static {
            int[] iArr = new int[GestureFocusPointMode.values().length];
            try {
                iArr[GestureFocusPointMode.AffectsTapGestures.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GestureFocusPointMode.AffectsAllGestures.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43114a = iArr;
        }
    }

    private static final /* synthetic */ GestureFocusPointMode[] $values() {
        return new GestureFocusPointMode[]{AffectsTapGestures, AffectsAllGestures};
    }

    static {
        GestureFocusPointMode[] gestureFocusPointModeArr$values = $values();
        $VALUES = gestureFocusPointModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(gestureFocusPointModeArr$values);
        INSTANCE = new Companion(null);
    }

    private GestureFocusPointMode(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<GestureFocusPointMode> getEntries() {
        return $ENTRIES;
    }

    public static GestureFocusPointMode valueOf(String str) {
        return (GestureFocusPointMode) Enum.valueOf(GestureFocusPointMode.class, str);
    }

    public static GestureFocusPointMode[] values() {
        return (GestureFocusPointMode[]) $VALUES.clone();
    }

    @NotNull
    public final String toFusion() {
        int i11 = C14587b.f43114a[ordinal()];
        if (i11 == 1) {
            return "yandexMap_mapWindowConfig_gestureFocusPointMode_affectsTapGestures";
        }
        if (i11 == 2) {
            return "yandexMap_mapWindowConfig_gestureFocusPointMode_affectsAllGestures";
        }
        throw new NoWhenBranchMatchedException();
    }
}
