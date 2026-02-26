package p035b7;

import com.aliexpress.service.utils.AbstractC8190i;

/* renamed from: b7.b */
/* loaded from: classes3.dex */
public class C3311b extends AbstractC3320k {

    /* renamed from: b */
    public static String f11749b = "DegradableNetEngine";

    /* renamed from: c */
    public static C3311b f11750c;

    /* renamed from: c */
    public static C3311b m14990c() {
        if (f11750c == null) {
            synchronized (C3311b.class) {
                try {
                    if (f11750c == null) {
                        f11750c = new C3311b();
                    }
                } finally {
                }
            }
        }
        return f11750c;
    }

    @Override // p035b7.AbstractC3320k
    /* renamed from: a */
    public C3316g mo14991a(C3314e c3314e) throws InterruptedException {
        C3316g c3316gM15042c;
        if (AbstractC3313d.m14994b().m15767i()) {
            C3316g c3316gMo14991a = C3322m.m15046c().mo14991a(c3314e);
            if (c3316gMo14991a.m15025c()) {
                return c3316gMo14991a;
            }
            AbstractC8190i.m30865c(f11749b, "TNetEngine request error:degrade to Http --" + c3316gMo14991a, new Object[0]);
            int i11 = c3316gMo14991a.f11772e;
            if (c3316gMo14991a.m15023a()) {
                i11 = c3316gMo14991a.f11771d;
            }
            c3316gM15042c = C3319j.m15041f().m15042c(c3314e, "error--" + i11);
        } else {
            c3316gM15042c = C3319j.m15041f().m15042c(c3314e, "");
        }
        c3316gM15042c.f11768a |= 4;
        return c3316gM15042c;
    }
}
