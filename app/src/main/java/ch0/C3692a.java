package ch0;

import java.util.ArrayList;

/* renamed from: ch0.a */
/* loaded from: classes6.dex */
public final class C3692a {

    /* renamed from: a */
    public final ArrayList f12584a = new ArrayList();

    /* renamed from: ch0.a$a */
    public interface a {
        /* renamed from: a */
        long mo15965a();

        /* renamed from: b */
        long mo15966b();
    }

    /* renamed from: a */
    public final int m15959a() {
        return this.f12584a.size();
    }

    /* renamed from: b */
    public final int m15960b(long j11) {
        int size = this.f12584a.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            long jMo15966b = ((a) this.f12584a.get(i12)).mo15966b();
            if (jMo15966b < j11) {
                i11 = i12 + 1;
            } else {
                if (jMo15966b <= j11) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return ~i11;
    }

    /* renamed from: c */
    public final int m15961c(C3695d c3695d) {
        int iM15960b = m15960b(c3695d.mo15966b());
        if (iM15960b < 0) {
            return iM15960b;
        }
        for (int i11 = iM15960b; i11 < this.f12584a.size(); i11++) {
            a aVar = (a) this.f12584a.get(i11);
            if (aVar.mo15966b() != c3695d.mo15966b()) {
                break;
            }
            if (aVar.mo15965a() == c3695d.mo15965a()) {
                return i11;
            }
        }
        for (int i12 = iM15960b - 1; i12 >= 0; i12--) {
            a aVar2 = (a) this.f12584a.get(i12);
            if (aVar2.mo15966b() != c3695d.mo15966b()) {
                return -1;
            }
            if (aVar2.mo15965a() == c3695d.mo15965a()) {
                return i12;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public final a m15962d(int i11) {
        return (a) this.f12584a.get(i11);
    }

    /* renamed from: e */
    public final int m15963e(C3695d c3695d) {
        int iM15960b = m15960b(c3695d.mo15966b());
        if (iM15960b >= 0) {
            this.f12584a.add(iM15960b, c3695d);
            return iM15960b;
        }
        int i11 = ~iM15960b;
        if (i11 == this.f12584a.size()) {
            this.f12584a.add(c3695d);
            return i11;
        }
        this.f12584a.add(i11, c3695d);
        return i11;
    }

    /* renamed from: f */
    public final void m15964f(C3695d c3695d) {
        int iM15961c = m15961c(c3695d);
        if (iM15961c >= 0) {
            this.f12584a.remove(iM15961c);
        }
    }

    public final String toString() {
        return "LongSortedArray{items=" + this.f12584a + '}';
    }
}
