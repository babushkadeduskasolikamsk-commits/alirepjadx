package androidx.navigation;

import androidx.navigation.C2259n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: androidx.navigation.o */
/* loaded from: classes3.dex */
public final class C2260o {

    /* renamed from: b */
    public boolean f8231b;

    /* renamed from: c */
    public boolean f8232c;

    /* renamed from: e */
    public String f8234e;

    /* renamed from: f */
    public boolean f8235f;

    /* renamed from: g */
    public boolean f8236g;

    /* renamed from: a */
    public final C2259n.a f8230a = new C2259n.a();

    /* renamed from: d */
    public int f8233d = -1;

    /* renamed from: a */
    public final void m10842a(Function1 animBuilder) {
        Intrinsics.checkNotNullParameter(animBuilder, "animBuilder");
        C2228a c2228a = new C2228a();
        animBuilder.invoke(c2228a);
        this.f8230a.m10834b(c2228a.m10732a()).m10835c(c2228a.m10733b()).m10837e(c2228a.m10734c()).m10838f(c2228a.m10735d());
    }

    /* renamed from: b */
    public final C2259n m10843b() {
        C2259n.a aVar = this.f8230a;
        aVar.m10836d(this.f8231b);
        aVar.m10841j(this.f8232c);
        String str = this.f8234e;
        if (str != null) {
            aVar.m10840h(str, this.f8235f, this.f8236g);
        } else {
            aVar.m10839g(this.f8233d, this.f8235f, this.f8236g);
        }
        return aVar.m10833a();
    }

    /* renamed from: c */
    public final void m10844c(int i11, Function1 popUpToBuilder) {
        Intrinsics.checkNotNullParameter(popUpToBuilder, "popUpToBuilder");
        m10846e(i11);
        m10847f(null);
        C2266u c2266u = new C2266u();
        popUpToBuilder.invoke(c2266u);
        this.f8235f = c2266u.m10923a();
        this.f8236g = c2266u.m10924b();
    }

    /* renamed from: d */
    public final void m10845d(boolean z11) {
        this.f8231b = z11;
    }

    /* renamed from: e */
    public final void m10846e(int i11) {
        this.f8233d = i11;
        this.f8235f = false;
    }

    /* renamed from: f */
    public final void m10847f(String str) {
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.f8234e = str;
            this.f8235f = false;
        }
    }

    /* renamed from: g */
    public final void m10848g(boolean z11) {
        this.f8232c = z11;
    }
}
