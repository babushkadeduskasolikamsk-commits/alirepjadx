package lc0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19729s;
import okio.InterfaceC19785g;

/* renamed from: lc0.a */
/* loaded from: classes6.dex */
public final class C18911a {

    /* renamed from: c */
    public static final a f55223c = new a(null);

    /* renamed from: a */
    public long f55224a;

    /* renamed from: b */
    public final InterfaceC19785g f55225b;

    /* renamed from: lc0.a$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C18911a(InterfaceC19785g source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f55225b = source;
        this.f55224a = 262144;
    }

    /* renamed from: a */
    public final C19729s m60786a() {
        C19729s.a aVar = new C19729s.a();
        while (true) {
            String strM60787b = m60787b();
            if (strM60787b.length() == 0) {
                return aVar.m63276g();
            }
            aVar.m63273d(strM60787b);
        }
    }

    /* renamed from: b */
    public final String m60787b() {
        String strMo63803X = this.f55225b.mo63803X(this.f55224a);
        this.f55224a -= strMo63803X.length();
        return strMo63803X;
    }
}
