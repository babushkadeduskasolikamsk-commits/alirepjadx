package anet.channel.strategy;

import com.taobao.orange.OConstant;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: anet.channel.strategy.g */
/* loaded from: classes3.dex */
public class C3051g {

    /* renamed from: a */
    public final ConcurrentHashMap f11119a = new ConcurrentHashMap();

    /* renamed from: b */
    public boolean f11120b = true;

    /* renamed from: anet.channel.strategy.g$a */
    public static class a {

        /* renamed from: a */
        public static C3051g f11121a = new C3051g();
    }

    /* renamed from: a */
    public static C3051g m14335a() {
        return a.f11121a;
    }

    /* renamed from: b */
    public String m14336b(String str) {
        if (!this.f11120b) {
            return null;
        }
        String str2 = (String) this.f11119a.get(str);
        if (str2 != null) {
            return str2;
        }
        this.f11119a.put(str, "https");
        return "https";
    }

    /* renamed from: c */
    public void m14337c(String str) {
        this.f11119a.put(str, OConstant.HTTP);
    }

    /* renamed from: d */
    public void m14338d(boolean z11) {
        this.f11120b = z11;
    }
}
