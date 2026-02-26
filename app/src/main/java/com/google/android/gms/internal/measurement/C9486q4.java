package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.q4 */
/* loaded from: classes5.dex */
public final class C9486q4 {

    /* renamed from: a */
    public final C9486q4 f29273a;

    /* renamed from: b */
    public final C9629z f29274b;

    /* renamed from: c */
    public final Map f29275c = new HashMap();

    /* renamed from: d */
    public final Map f29276d = new HashMap();

    public C9486q4(C9486q4 c9486q4, C9629z c9629z) {
        this.f29273a = c9486q4;
        this.f29274b = c9629z;
    }

    /* renamed from: a */
    public final InterfaceC9498r m35420a(InterfaceC9498r interfaceC9498r) {
        return this.f29274b.m36230b(this, interfaceC9498r);
    }

    /* renamed from: b */
    public final InterfaceC9498r m35421b(C9295f c9295f) {
        InterfaceC9498r interfaceC9498rM36230b = InterfaceC9498r.f29284U;
        Iterator itM34923q = c9295f.m34923q();
        while (itM34923q.hasNext()) {
            interfaceC9498rM36230b = this.f29274b.m36230b(this, c9295f.m34926t(((Integer) itM34923q.next()).intValue()));
            if (interfaceC9498rM36230b instanceof C9329h) {
                break;
            }
        }
        return interfaceC9498rM36230b;
    }

    /* renamed from: c */
    public final C9486q4 m35422c() {
        return new C9486q4(this, this.f29274b);
    }

    /* renamed from: d */
    public final boolean m35423d(String str) {
        if (this.f29275c.containsKey(str)) {
            return true;
        }
        C9486q4 c9486q4 = this.f29273a;
        if (c9486q4 != null) {
            return c9486q4.m35423d(str);
        }
        return false;
    }

    /* renamed from: e */
    public final void m35424e(String str, InterfaceC9498r interfaceC9498r) {
        C9486q4 c9486q4;
        Map map = this.f29275c;
        if (!map.containsKey(str) && (c9486q4 = this.f29273a) != null && c9486q4.m35423d(str)) {
            c9486q4.m35424e(str, interfaceC9498r);
        } else {
            if (this.f29276d.containsKey(str)) {
                return;
            }
            if (interfaceC9498r == null) {
                map.remove(str);
            } else {
                map.put(str, interfaceC9498r);
            }
        }
    }

    /* renamed from: f */
    public final void m35425f(String str, InterfaceC9498r interfaceC9498r) {
        if (this.f29276d.containsKey(str)) {
            return;
        }
        if (interfaceC9498r == null) {
            this.f29275c.remove(str);
        } else {
            this.f29275c.put(str, interfaceC9498r);
        }
    }

    /* renamed from: g */
    public final void m35426g(String str, InterfaceC9498r interfaceC9498r) {
        m35425f(str, interfaceC9498r);
        this.f29276d.put(str, Boolean.TRUE);
    }

    /* renamed from: h */
    public final InterfaceC9498r m35427h(String str) {
        Map map = this.f29275c;
        if (map.containsKey(str)) {
            return (InterfaceC9498r) map.get(str);
        }
        C9486q4 c9486q4 = this.f29273a;
        if (c9486q4 != null) {
            return c9486q4.m35427h(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }
}
