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
@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lfusion/biz/yandexMap/runtime/type/PointOfView;", "", "<init>", "(Ljava/lang/String;I)V", "", "toFusion", "()Ljava/lang/String;", "Companion", "a", "ScreenCenter", "AdaptToFocusPointHorizontally", "yandex-map-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PointOfView {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PointOfView[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final PointOfView ScreenCenter = new PointOfView("ScreenCenter", 0);
    public static final PointOfView AdaptToFocusPointHorizontally = new PointOfView("AdaptToFocusPointHorizontally", 1);

    /* renamed from: fusion.biz.yandexMap.runtime.type.PointOfView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final PointOfView m51253a(Object obj) {
            return Intrinsics.areEqual(obj, "yandexMap_mapWindowConfig_pointOfView_screenCenter") ? PointOfView.ScreenCenter : Intrinsics.areEqual(obj, "yandexMap_mapWindowConfig_pointOfView_adaptToFocusPointHorizontally") ? PointOfView.AdaptToFocusPointHorizontally : PointOfView.ScreenCenter;
        }

        public Companion() {
        }
    }

    /* renamed from: fusion.biz.yandexMap.runtime.type.PointOfView$b */
    public /* synthetic */ class C14589b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43115a;

        static {
            int[] iArr = new int[PointOfView.values().length];
            try {
                iArr[PointOfView.ScreenCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointOfView.AdaptToFocusPointHorizontally.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43115a = iArr;
        }
    }

    private static final /* synthetic */ PointOfView[] $values() {
        return new PointOfView[]{ScreenCenter, AdaptToFocusPointHorizontally};
    }

    static {
        PointOfView[] pointOfViewArr$values = $values();
        $VALUES = pointOfViewArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pointOfViewArr$values);
        INSTANCE = new Companion(null);
    }

    private PointOfView(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<PointOfView> getEntries() {
        return $ENTRIES;
    }

    public static PointOfView valueOf(String str) {
        return (PointOfView) Enum.valueOf(PointOfView.class, str);
    }

    public static PointOfView[] values() {
        return (PointOfView[]) $VALUES.clone();
    }

    @NotNull
    public final String toFusion() {
        int i11 = C14589b.f43115a[ordinal()];
        if (i11 == 1) {
            return "yandexMap_mapWindowConfig_pointOfView_screenCenter";
        }
        if (i11 == 2) {
            return "yandexMap_mapWindowConfig_pointOfView_adaptToFocusPointHorizontally";
        }
        throw new NoWhenBranchMatchedException();
    }
}
