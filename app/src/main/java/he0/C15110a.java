package he0;

import fe0.InterfaceC14474a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.data.models.WidgetType;

/* renamed from: he0.a */
/* loaded from: classes3.dex */
public final class C15110a implements InterfaceC14474a {

    /* renamed from: e */
    public static final a f44711e = new a(null);

    /* renamed from: f */
    public static final C15110a f44712f = new C15110a(null, null);

    /* renamed from: a */
    public final String f44713a;

    /* renamed from: b */
    public final Throwable f44714b;

    /* renamed from: c */
    public final String f44715c;

    /* renamed from: d */
    public final String f44716d;

    /* renamed from: he0.a$a */
    /* loaded from: classes6.dex */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C15110a m52807a() {
            return C15110a.f44712f;
        }

        public a() {
        }
    }

    public C15110a(String str, Throwable th2) {
        this.f44713a = str;
        this.f44714b = th2;
        this.f44715c = "no-uuid";
        this.f44716d = "error";
    }

    @Override // fe0.InterfaceC14474a
    /* renamed from: a */
    public WidgetType mo50956a() {
        return WidgetType.ERROR;
    }

    @Override // fe0.InterfaceC14474a
    /* renamed from: b */
    public String mo50957b() {
        return this.f44715c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15110a)) {
            return false;
        }
        C15110a c15110a = (C15110a) obj;
        return Intrinsics.areEqual(this.f44713a, c15110a.f44713a) && Intrinsics.areEqual(this.f44714b, c15110a.f44714b);
    }

    @Override // fe0.InterfaceC14474a
    public String getName() {
        return this.f44716d;
    }

    public int hashCode() {
        String str = this.f44713a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Throwable th2 = this.f44714b;
        return iHashCode + (th2 != null ? th2.hashCode() : 0);
    }

    public String toString() {
        return "ErrorWidget(error=" + this.f44713a + ", exception=" + this.f44714b + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C15110a(Throwable ex2) {
        Intrinsics.checkNotNullParameter(ex2, "ex");
        String message = ex2.getMessage();
        this(message == null ? "no error message provided" : message, ex2);
    }
}
