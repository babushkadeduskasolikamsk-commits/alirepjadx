package p050c4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: c4.a */
/* loaded from: classes.dex */
public final class C3591a implements InterfaceC3597g {

    /* renamed from: c */
    public static final a f12352c = new a(null);

    /* renamed from: a */
    public final String f12353a;

    /* renamed from: b */
    public final Object[] f12354b;

    /* renamed from: c4.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m15683a(InterfaceC3596f interfaceC3596f, int i11, Object obj) {
            if (obj == null) {
                interfaceC3596f.mo12689u(i11);
                return;
            }
            if (obj instanceof byte[]) {
                interfaceC3596f.mo12688l1(i11, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                interfaceC3596f.mo12680H(i11, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                interfaceC3596f.mo12680H(i11, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                interfaceC3596f.mo12684d(i11, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                interfaceC3596f.mo12684d(i11, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                interfaceC3596f.mo12684d(i11, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                interfaceC3596f.mo12684d(i11, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                interfaceC3596f.mo12681S0(i11, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                interfaceC3596f.mo12684d(i11, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i11 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        /* renamed from: b */
        public final void m15684b(InterfaceC3596f statement, Object[] objArr) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i11 = 0;
            while (i11 < length) {
                Object obj = objArr[i11];
                i11++;
                m15683a(statement, i11, obj);
            }
        }

        public a() {
        }
    }

    public C3591a(String query, Object[] objArr) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f12353a = query;
        this.f12354b = objArr;
    }

    @Override // p050c4.InterfaceC3597g
    /* renamed from: a */
    public void mo12682a(InterfaceC3596f statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        f12352c.m15684b(statement, this.f12354b);
    }

    @Override // p050c4.InterfaceC3597g
    /* renamed from: b */
    public String mo12683b() {
        return this.f12353a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3591a(String query) {
        this(query, null);
        Intrinsics.checkNotNullParameter(query, "query");
    }
}
