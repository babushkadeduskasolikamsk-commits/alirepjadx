package t50;

import java.util.ArrayList;
import java.util.List;

/* renamed from: t50.d */
/* loaded from: classes5.dex */
public final class C21771d {

    /* renamed from: a */
    public final C21768a f64207a;

    /* renamed from: b */
    public final List f64208b;

    public C21771d(C21768a c21768a) {
        this.f64207a = c21768a;
        ArrayList arrayList = new ArrayList();
        this.f64208b = arrayList;
        arrayList.add(new C21769b(c21768a, new int[]{1}));
    }

    /* renamed from: a */
    public final C21769b m69624a(int i11) {
        if (i11 >= this.f64208b.size()) {
            List list = this.f64208b;
            C21769b c21769bM69618i = (C21769b) list.get(list.size() - 1);
            for (int size = this.f64208b.size(); size <= i11; size++) {
                C21768a c21768a = this.f64207a;
                c21769bM69618i = c21769bM69618i.m69618i(new C21769b(c21768a, new int[]{1, c21768a.m69602c((size - 1) + c21768a.m69603d())}));
                this.f64208b.add(c21769bM69618i);
            }
        }
        return (C21769b) this.f64208b.get(i11);
    }

    /* renamed from: b */
    public void m69625b(int[] iArr, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i11;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        C21769b c21769bM69624a = m69624a(i11);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM69614e = new C21769b(this.f64207a, iArr2).m69619j(i11, 1).m69611b(c21769bM69624a)[1].m69614e();
        int length2 = i11 - iArrM69614e.length;
        for (int i12 = 0; i12 < length2; i12++) {
            iArr[length + i12] = 0;
        }
        System.arraycopy(iArrM69614e, 0, iArr, length + length2, iArrM69614e.length);
    }
}
