package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Ak */
/* loaded from: classes6.dex */
public final class C15505Ak {

    /* renamed from: a */
    public final C16455nc f45893a;

    /* renamed from: b */
    public final C16430mc f45894b;

    public C15505Ak(C16408lf c16408lf, String str) {
        this(new C16455nc(str, c16408lf), new C16430mc(str, c16408lf));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final synchronized boolean m53647a(C16530qc c16530qc, String str, String str2) {
        try {
            int size = c16530qc.size();
            int i11 = this.f45893a.f48240c.f45985a;
            if (size < i11 || (i11 == c16530qc.size() && c16530qc.containsKey(str))) {
                this.f45894b.getClass();
                int length = c16530qc.f48393a;
                if (str2 != null) {
                    length += str2.length();
                }
                if (c16530qc.containsKey(str)) {
                    String str3 = (String) c16530qc.get(str);
                    if (str3 != null) {
                        length -= str3.length();
                    }
                } else {
                    length += str.length();
                }
                if (length <= 4500) {
                    c16530qc.put(str, str2);
                    return true;
                }
                C16430mc c16430mc = this.f45894b;
                if (c16430mc.f48156b.f46585b) {
                    c16430mc.f48156b.m54081a(5, "The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", c16430mc.f48155a, 4500, str);
                }
            } else {
                C16455nc c16455nc = this.f45893a;
                if (c16455nc.f48241d.f46585b) {
                    c16455nc.f48241d.m54081a(5, "The %s has reached the limit of %d items. Item with key %s will be ignored", c16455nc.f48242e, Integer.valueOf(c16455nc.f48240c.f45985a), str);
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final boolean m53648b(C16530qc c16530qc, String str, String str2) {
        if (c16530qc == null) {
            return false;
        }
        String strMo53957a = this.f45893a.f48238a.mo53957a(str);
        String strMo53957a2 = this.f45893a.f48239b.mo53957a(str2);
        if (!c16530qc.containsKey(strMo53957a)) {
            if (strMo53957a2 != null) {
                return m53647a(c16530qc, strMo53957a, strMo53957a2);
            }
            return false;
        }
        String str3 = (String) c16530qc.get(strMo53957a);
        if (strMo53957a2 == null || !strMo53957a2.equals(str3)) {
            return m53647a(c16530qc, strMo53957a, strMo53957a2);
        }
        return false;
    }

    public C15505Ak(C16455nc c16455nc, C16430mc c16430mc) {
        this.f45893a = c16455nc;
        this.f45894b = c16430mc;
    }
}
