package p252h;

import android.text.TextUtils;
import p142d0.AbstractC13873f;
import p142d0.C13871d;
import p317j0.InterfaceC17370c;

/* renamed from: h.c */
/* loaded from: classes3.dex */
public abstract class AbstractC14983c {

    /* renamed from: a */
    public static boolean f44287a = false;

    /* renamed from: b */
    public static String f44288b;

    /* renamed from: h.c$a */
    public static class a extends AbstractC13873f {
        @Override // p142d0.AbstractC13873f
        /* renamed from: a */
        public void mo49184a(InterfaceC17370c interfaceC17370c, String str) {
            if (AbstractC14983c.f44287a && !TextUtils.isEmpty(AbstractC14983c.f44288b) && AbstractC14982b.m52392a(interfaceC17370c)) {
                interfaceC17370c.evaluateJavascript(AbstractC14983c.f44288b);
            }
        }
    }

    static {
        C13871d.m49175c().m49177b(new a(), C13871d.f41222g);
    }

    /* renamed from: c */
    public static void m52395c() {
        f44287a = false;
        f44288b = null;
    }

    /* renamed from: d */
    public static void m52396d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f44287a = true;
        f44288b = str;
    }
}
