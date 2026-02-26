package ch0;

import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import ru.mail.libverify.api.VerificationApi;

/* renamed from: ch0.c */
/* loaded from: classes6.dex */
public final class C3694c implements VerificationApi.InterfaceC21040l {

    /* renamed from: a */
    public final String f12594a;

    /* renamed from: b */
    public final long f12595b;

    /* renamed from: c */
    public volatile long f12596c;

    /* renamed from: d */
    public volatile String f12597d;

    /* renamed from: e */
    public volatile boolean f12598e;

    /* renamed from: f */
    public volatile boolean f12599f;

    /* renamed from: g */
    public final C3692a f12600g = new C3692a();

    /* renamed from: h */
    public final TreeMap f12601h = new TreeMap();

    public C3694c(String str, long j11) {
        this.f12594a = str;
        this.f12595b = j11;
    }

    /* renamed from: a */
    public final ArrayList m15967a() {
        ArrayList arrayList = new ArrayList(this.f12600g.m15959a());
        for (int iM15959a = this.f12600g.m15959a() - 1; iM15959a >= 0; iM15959a--) {
            C3695d c3695d = (C3695d) this.f12600g.m15962d(iM15959a);
            if (!c3695d.m15983c()) {
                break;
            }
            arrayList.add(c3695d);
        }
        AbstractC15131a.m52863l("SmsDialogItem", "all %d sms:\n%s", Integer.valueOf(this.f12600g.m15959a()), arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public final ArrayList m15968b(int i11) {
        ArrayList arrayList = new ArrayList(i11);
        if (this.f12600g.m15959a() != 0) {
            int iM15959a = this.f12600g.m15959a() - 1;
            for (int i12 = 0; i12 < i11 && iM15959a >= 0; i12++) {
                C3695d c3695d = (C3695d) this.f12600g.m15962d(iM15959a);
                if (!c3695d.m15983c()) {
                    break;
                }
                arrayList.add(c3695d);
                iM15959a--;
            }
        }
        AbstractC15131a.m52863l("SmsDialogItem", "first %d sms:\n%s", Integer.valueOf(i11), arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public final List m15969c(long j11, int i11) {
        C3695d c3695d = (C3695d) this.f12601h.get(Long.valueOf(j11));
        return c3695d == null ? Collections.EMPTY_LIST : m15970e(c3695d, i11);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long jMo15973h = ((VerificationApi.InterfaceC21040l) obj).mo15973h();
        long j11 = this.f12596c;
        if (jMo15973h < j11) {
            return -1;
        }
        return jMo15973h == j11 ? 0 : 1;
    }

    /* renamed from: e */
    public final List m15970e(C3695d c3695d, int i11) {
        if (!c3695d.m15983c()) {
            return Collections.EMPTY_LIST;
        }
        int iM15961c = this.f12600g.m15961c(c3695d);
        if (iM15961c < 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = iM15961c - 1; arrayList.size() < i11 && i12 >= 0; i12--) {
            C3695d c3695d2 = (C3695d) this.f12600g.m15962d(i12);
            if (!c3695d2.m15983c()) {
                break;
            }
            arrayList.add(c3695d2);
        }
        AbstractC15131a.m52863l("SmsDialogItem", "%d sms starting from %d:\n%s", Integer.valueOf(i11), Long.valueOf(this.f12595b), arrayList);
        return arrayList;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21040l
    /* renamed from: f */
    public final boolean mo15971f() {
        return this.f12598e;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21040l
    /* renamed from: g */
    public final String mo15972g() {
        return this.f12597d;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21040l
    public final String getFrom() {
        return this.f12594a;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21040l
    public final long getId() {
        return this.f12595b;
    }

    @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21040l
    /* renamed from: h */
    public final long mo15973h() {
        return this.f12596c;
    }

    /* renamed from: i */
    public final VerificationApi.InterfaceC21042n m15974i(long j11) {
        return (VerificationApi.InterfaceC21042n) this.f12601h.get(Long.valueOf(j11));
    }

    /* renamed from: j */
    public final VerificationApi.InterfaceC21042n m15975j(boolean z11) {
        if (this.f12600g.m15959a() == 0) {
            return null;
        }
        C3695d c3695d = (C3695d) this.f12600g.m15962d(r0.m15959a() - 1);
        if (c3695d.m15983c() || !z11) {
            return c3695d;
        }
        return null;
    }

    /* renamed from: k */
    public final void m15976k(C3695d c3695d) {
        C3695d c3695d2 = (C3695d) this.f12601h.put(Long.valueOf(c3695d.getId()), c3695d);
        if (c3695d2 != null) {
            this.f12600g.m15964f(c3695d2);
            this.f12600g.m15963e(c3695d);
        } else {
            int iM15963e = this.f12600g.m15963e(c3695d);
            this.f12599f = false;
            AbstractC15131a.m52863l("SmsDialogItem", "%s added into %s at index %d", c3695d, this.f12594a, Integer.valueOf(iM15963e));
        }
    }

    /* renamed from: l */
    public final void m15977l(String str) {
        this.f12597d = str;
    }

    /* renamed from: m */
    public final void m15978m(long j11) {
        C3695d c3695d = (C3695d) this.f12601h.remove(Long.valueOf(j11));
        if (c3695d != null) {
            this.f12600g.m15964f(c3695d);
        }
    }

    /* renamed from: n */
    public final void m15979n(boolean z11) {
        this.f12598e = z11;
    }

    /* renamed from: o */
    public final boolean m15980o() {
        return this.f12599f;
    }

    /* renamed from: p */
    public final void m15981p() {
        this.f12599f = true;
    }

    /* renamed from: q */
    public final void m15982q(long j11) {
        this.f12596c = j11;
    }
}
