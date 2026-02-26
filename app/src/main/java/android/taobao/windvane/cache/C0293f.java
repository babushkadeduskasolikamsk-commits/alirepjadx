package android.taobao.windvane.cache;

import android.support.v4.media.AbstractC0272a;
import java.util.HashMap;
import p235g0.AbstractC14673n;

/* renamed from: android.taobao.windvane.cache.f */
/* loaded from: classes3.dex */
public class C0293f {

    /* renamed from: b */
    public static C0293f f732b;

    /* renamed from: a */
    public HashMap f733a = null;

    /* renamed from: a */
    public static synchronized C0293f m930a() {
        try {
            if (f732b == null) {
                f732b = new C0293f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f732b;
    }

    /* renamed from: b */
    public AbstractC0294g m931b(String str) {
        if (this.f733a != null && str != null) {
            AbstractC0272a.m854a(this.f733a.get(AbstractC14673n.m51745a(AbstractC14673n.m51754j(str))));
        }
        return null;
    }
}
