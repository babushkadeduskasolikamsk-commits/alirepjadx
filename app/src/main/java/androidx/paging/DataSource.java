package androidx.paging;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class DataSource {

    /* renamed from: a */
    public static final C2281b f8314a = new C2281b(null);

    @Metadata(m57989bv = {1, 0, 3}, m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Landroidx/paging/DataSource$KeyType;", "", "(Ljava/lang/String;I)V", "POSITIONAL", "PAGE_KEYED", "ITEM_KEYED", "paging-common"}, m57992k = 1, m57993mv = {1, 4, 2})
    public enum KeyType {
        POSITIONAL,
        PAGE_KEYED,
        ITEM_KEYED
    }

    /* renamed from: androidx.paging.DataSource$a */
    public static final class C2280a {

        /* renamed from: b */
        public static final a f8315b = new a(null);

        /* renamed from: a */
        public final List f8316a;

        /* renamed from: androidx.paging.DataSource$a$a */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: a */
        public abstract int m10973a();

        /* renamed from: b */
        public abstract int m10974b();

        /* renamed from: c */
        public abstract Object m10975c();

        /* renamed from: d */
        public abstract Object m10976d();
    }

    /* renamed from: androidx.paging.DataSource$b */
    public static final class C2281b {
        public C2281b() {
        }

        public /* synthetic */ C2281b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: androidx.paging.DataSource$c */
    public static abstract class AbstractC2282c {
    }

    /* renamed from: androidx.paging.DataSource$d */
    public interface InterfaceC2283d {
    }

    /* renamed from: androidx.paging.DataSource$e */
    public static final class C2284e {

        /* renamed from: a */
        public final LoadType f8317a;

        /* renamed from: b */
        public final Object f8318b;

        /* renamed from: c */
        public final int f8319c;

        /* renamed from: d */
        public final boolean f8320d;

        /* renamed from: e */
        public final int f8321e;

        public C2284e(LoadType type, Object obj, int i11, boolean z11, int i12) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.f8317a = type;
            this.f8318b = obj;
            this.f8319c = i11;
            this.f8320d = z11;
            this.f8321e = i12;
            if (type != LoadType.REFRESH && obj == null) {
                throw new IllegalArgumentException("Key must be non-null for prepend/append");
            }
        }
    }
}
