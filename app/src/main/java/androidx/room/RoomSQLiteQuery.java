package androidx.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3596f;
import p050c4.InterfaceC3597g;

/* loaded from: classes.dex */
public final class RoomSQLiteQuery implements InterfaceC3597g, InterfaceC3596f {

    /* renamed from: i */
    public static final C2637a f9657i = new C2637a(null);

    /* renamed from: j */
    public static final TreeMap f9658j = new TreeMap();

    /* renamed from: a */
    public final int f9659a;

    /* renamed from: b */
    public volatile String f9660b;

    /* renamed from: c */
    public final long[] f9661c;

    /* renamed from: d */
    public final double[] f9662d;

    /* renamed from: e */
    public final String[] f9663e;

    /* renamed from: f */
    public final byte[][] f9664f;

    /* renamed from: g */
    public final int[] f9665g;

    /* renamed from: h */
    public int f9666h;

    @Metadata(m57990d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m57991d2 = {"Landroidx/room/RoomSQLiteQuery$Binding;", "", "room-runtime_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    /* loaded from: classes3.dex */
    public @interface Binding {
    }

    /* renamed from: androidx.room.RoomSQLiteQuery$a */
    public static final class C2637a {
        public /* synthetic */ C2637a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final RoomSQLiteQuery m12690a(String query, int i11) {
            Intrinsics.checkNotNullParameter(query, "query");
            TreeMap treeMap = RoomSQLiteQuery.f9658j;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i11));
                if (entryCeilingEntry == null) {
                    Unit unit = Unit.INSTANCE;
                    RoomSQLiteQuery roomSQLiteQuery = new RoomSQLiteQuery(i11, null);
                    roomSQLiteQuery.m12686g(query, i11);
                    return roomSQLiteQuery;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                RoomSQLiteQuery roomSQLiteQuery2 = (RoomSQLiteQuery) entryCeilingEntry.getValue();
                roomSQLiteQuery2.m12686g(query, i11);
                Intrinsics.checkNotNull(roomSQLiteQuery2);
                return roomSQLiteQuery2;
            }
        }

        /* renamed from: b */
        public final void m12691b() {
            TreeMap treeMap = RoomSQLiteQuery.f9658j;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                int i11 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i11;
            }
        }

        public C2637a() {
        }
    }

    public /* synthetic */ RoomSQLiteQuery(int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11);
    }

    /* renamed from: c */
    public static final RoomSQLiteQuery m12679c(String str, int i11) {
        return f9657i.m12690a(str, i11);
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: H */
    public void mo12680H(int i11, double d11) {
        this.f9665g[i11] = 3;
        this.f9662d[i11] = d11;
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: S0 */
    public void mo12681S0(int i11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f9665g[i11] = 4;
        this.f9663e[i11] = value;
    }

    @Override // p050c4.InterfaceC3597g
    /* renamed from: a */
    public void mo12682a(InterfaceC3596f statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int iM12685e = m12685e();
        if (1 > iM12685e) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.f9665g[i11];
            if (i12 == 1) {
                statement.mo12689u(i11);
            } else if (i12 == 2) {
                statement.mo12684d(i11, this.f9661c[i11]);
            } else if (i12 == 3) {
                statement.mo12680H(i11, this.f9662d[i11]);
            } else if (i12 == 4) {
                String str = this.f9663e[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo12681S0(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.f9664f[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo12688l1(i11, bArr);
            }
            if (i11 == iM12685e) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // p050c4.InterfaceC3597g
    /* renamed from: b */
    public String mo12683b() {
        String str = this.f9660b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: d */
    public void mo12684d(int i11, long j11) {
        this.f9665g[i11] = 2;
        this.f9661c[i11] = j11;
    }

    /* renamed from: e */
    public int m12685e() {
        return this.f9666h;
    }

    /* renamed from: g */
    public final void m12686g(String query, int i11) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f9660b = query;
        this.f9666h = i11;
    }

    /* renamed from: h */
    public final void m12687h() {
        TreeMap treeMap = f9658j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f9659a), this);
            f9657i.m12691b();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: l1 */
    public void mo12688l1(int i11, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f9665g[i11] = 5;
        this.f9664f[i11] = value;
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: u */
    public void mo12689u(int i11) {
        this.f9665g[i11] = 1;
    }

    public RoomSQLiteQuery(int i11) {
        this.f9659a = i11;
        int i12 = i11 + 1;
        this.f9665g = new int[i12];
        this.f9661c = new long[i12];
        this.f9662d = new double[i12];
        this.f9663e = new String[i12];
        this.f9664f = new byte[i12][];
    }
}
