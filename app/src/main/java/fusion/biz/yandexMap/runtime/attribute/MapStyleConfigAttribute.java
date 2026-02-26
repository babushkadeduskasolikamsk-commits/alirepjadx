package fusion.biz.yandexMap.runtime.attribute;

import androidx.paging.AbstractC2394o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class MapStyleConfigAttribute {

    /* renamed from: d */
    public static final C14582a f43093d = new C14582a(null);

    /* renamed from: a */
    public final boolean f43094a;

    /* renamed from: b */
    public final MapType f43095b;

    /* renamed from: c */
    public final boolean f43096c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lfusion/biz/yandexMap/runtime/attribute/MapStyleConfigAttribute$MapType;", "", "<init>", "(Ljava/lang/String;I)V", "", "toFusion", "()Ljava/lang/String;", "Companion", "a", "NONE", "MAP", "VECTOR_MAP", "yandex-map-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class MapType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MapType[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final MapType NONE = new MapType("NONE", 0);
        public static final MapType MAP = new MapType("MAP", 1);
        public static final MapType VECTOR_MAP = new MapType("VECTOR_MAP", 2);

        /* renamed from: fusion.biz.yandexMap.runtime.attribute.MapStyleConfigAttribute$MapType$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final MapType m51234a(Object obj) {
                return Intrinsics.areEqual(obj, "yandexMap_mapStyleConfig_mapType_none") ? MapType.NONE : Intrinsics.areEqual(obj, "yandexMap_mapStyleConfig_mapType_map") ? MapType.MAP : Intrinsics.areEqual(obj, "yandexMap_mapStyleConfig_mapType_vectorMap") ? MapType.VECTOR_MAP : MapType.MAP;
            }

            public Companion() {
            }
        }

        /* renamed from: fusion.biz.yandexMap.runtime.attribute.MapStyleConfigAttribute$MapType$b */
        public /* synthetic */ class C14581b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f43097a;

            static {
                int[] iArr = new int[MapType.values().length];
                try {
                    iArr[MapType.NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MapType.MAP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MapType.VECTOR_MAP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f43097a = iArr;
            }
        }

        private static final /* synthetic */ MapType[] $values() {
            return new MapType[]{NONE, MAP, VECTOR_MAP};
        }

        static {
            MapType[] mapTypeArr$values = $values();
            $VALUES = mapTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(mapTypeArr$values);
            INSTANCE = new Companion(null);
        }

        private MapType(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<MapType> getEntries() {
            return $ENTRIES;
        }

        public static MapType valueOf(String str) {
            return (MapType) Enum.valueOf(MapType.class, str);
        }

        public static MapType[] values() {
            return (MapType[]) $VALUES.clone();
        }

        @NotNull
        public final String toFusion() {
            int i11 = C14581b.f43097a[ordinal()];
            if (i11 == 1) {
                return "yandexMap_mapStyleConfig_mapType_none";
            }
            if (i11 == 2) {
                return "yandexMap_mapStyleConfig_mapType_map";
            }
            if (i11 == 3) {
                return "yandexMap_mapStyleConfig_mapType_vectorMap";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: fusion.biz.yandexMap.runtime.attribute.MapStyleConfigAttribute$a */
    public static final class C14582a {
        public /* synthetic */ C14582a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MapStyleConfigAttribute m51235a(Object obj) {
            Map mapEmptyMap = obj instanceof Map ? (Map) obj : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object obj2 = mapEmptyMap.get("yandexMap_mapStyleConfig_isNightModeEnabled");
            boolean zM60508c = obj2 != null ? AbstractC18807q.m60508c(obj2) : false;
            MapType mapTypeM51234a = MapType.INSTANCE.m51234a(mapEmptyMap.get("yandexMap_mapStyleConfig_mapType"));
            Object obj3 = mapEmptyMap.get("yandexMap_mapStyleConfig_is2DMode");
            return new MapStyleConfigAttribute(zM60508c, mapTypeM51234a, obj3 != null ? AbstractC18807q.m60508c(obj3) : false);
        }

        public C14582a() {
        }
    }

    public MapStyleConfigAttribute(boolean z11, MapType mapType, boolean z12) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.f43094a = z11;
        this.f43095b = mapType;
        this.f43096c = z12;
    }

    /* renamed from: a */
    public final MapType m51231a() {
        return this.f43095b;
    }

    /* renamed from: b */
    public final boolean m51232b() {
        return this.f43096c;
    }

    /* renamed from: c */
    public final boolean m51233c() {
        return this.f43094a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapStyleConfigAttribute)) {
            return false;
        }
        MapStyleConfigAttribute mapStyleConfigAttribute = (MapStyleConfigAttribute) obj;
        return this.f43094a == mapStyleConfigAttribute.f43094a && this.f43095b == mapStyleConfigAttribute.f43095b && this.f43096c == mapStyleConfigAttribute.f43096c;
    }

    public int hashCode() {
        return (((AbstractC2394o.m11299a(this.f43094a) * 31) + this.f43095b.hashCode()) * 31) + AbstractC2394o.m11299a(this.f43096c);
    }

    public String toString() {
        return "MapStyleConfigAttribute(isNightModeEnabled=" + this.f43094a + ", mapType=" + this.f43095b + ", is2DMode=" + this.f43096c + ")";
    }
}
