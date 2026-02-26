package ye0;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: ye0.d */
/* loaded from: classes3.dex */
public final class C23205d {

    /* renamed from: d */
    public static final a f69151d = new a(null);

    /* renamed from: a */
    public final String f69152a;

    /* renamed from: b */
    public final String f69153b;

    /* renamed from: c */
    public final String f69154c;

    /* renamed from: ye0.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C23205d m73539a(String route, char c11) {
            Intrinsics.checkNotNullParameter(route, "route");
            List listSplit$default = StringsKt.split$default((CharSequence) route, new char[]{c11}, false, 0, 6, (Object) null);
            int size = listSplit$default.size();
            if (size == 2) {
                return new C23205d((String) listSplit$default.get(0), (String) listSplit$default.get(1), null, 4, null);
            }
            if (size != 3) {
                return null;
            }
            return new C23205d((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2));
        }

        public a() {
        }
    }

    public C23205d(String api, String version, String str) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(version, "version");
        this.f69152a = api;
        this.f69153b = version;
        this.f69154c = str;
    }

    /* renamed from: a */
    public final String m73536a() {
        return this.f69152a;
    }

    /* renamed from: b */
    public final String m73537b() {
        return this.f69154c;
    }

    /* renamed from: c */
    public final String m73538c() {
        return this.f69153b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23205d)) {
            return false;
        }
        C23205d c23205d = (C23205d) obj;
        return Intrinsics.areEqual(this.f69152a, c23205d.f69152a) && Intrinsics.areEqual(this.f69153b, c23205d.f69153b) && Intrinsics.areEqual(this.f69154c, c23205d.f69154c);
    }

    public int hashCode() {
        int iHashCode = ((this.f69152a.hashCode() * 31) + this.f69153b.hashCode()) * 31;
        String str = this.f69154c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RouteInfo(api=" + this.f69152a + ", version=" + this.f69153b + ", host=" + this.f69154c + ")";
    }

    public /* synthetic */ C23205d(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : str3);
    }
}
