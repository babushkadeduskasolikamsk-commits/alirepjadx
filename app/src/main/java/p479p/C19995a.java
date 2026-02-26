package p479p;

import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;

/* renamed from: p.a */
/* loaded from: classes3.dex */
public class C19995a implements InterfaceC13869b {

    /* renamed from: c */
    public static C19995a f58712c;

    /* renamed from: a */
    public Map f58713a = new HashMap();

    /* renamed from: b */
    public Map f58714b = new HashMap();

    public C19995a() {
        C13871d.m49175c().m49176a(f58712c);
    }

    /* renamed from: b */
    public static synchronized C19995a m64256b() {
        try {
            if (f58712c == null) {
                f58712c = new C19995a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f58712c;
    }

    /* renamed from: a */
    public synchronized void m64257a(InterfaceC17370c interfaceC17370c, String str) {
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVJsPatch", "start execute jspatch, url: " + str);
            }
            m64258c(this.f58714b, interfaceC17370c, str);
            m64258c(this.f58713a, interfaceC17370c, str);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public final boolean m64258c(Map map, InterfaceC17370c interfaceC17370c, String str) {
        if (map == null || map.isEmpty() || interfaceC17370c == null || TextUtils.isEmpty(str)) {
            AbstractC14671l.m51719a("WVJsPatch", "no jspatch need execute");
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            AbstractC0272a.m854a(entry.getValue());
            AbstractC14671l.m51739u("WVJsPatch", "config is null");
        }
        return false;
    }

    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
        if (i11 == 1002) {
            m64257a(c13868a.f41215a, c13868a.f41216b);
        }
        return new C13870c(false);
    }
}
