package p315j$.time.format;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: j$.time.format.d */
/* loaded from: classes2.dex */
public final class C16956d implements InterfaceC16957e {

    /* renamed from: a */
    public final InterfaceC16957e[] f49529a;

    /* renamed from: b */
    public final boolean f49530b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C16956d(List list, boolean z11) {
        ArrayList arrayList = (ArrayList) list;
        this((InterfaceC16957e[]) arrayList.toArray(new InterfaceC16957e[arrayList.size()]), z11);
    }

    public C16956d(InterfaceC16957e[] interfaceC16957eArr, boolean z11) {
        this.f49529a = interfaceC16957eArr;
        this.f49530b = z11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        return true;
     */
    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo56170h(p315j$.time.format.C16976x r8, java.lang.StringBuilder r9) {
        /*
            r7 = this;
            int r0 = r9.length()
            r1 = 1
            boolean r2 = r7.f49530b
            if (r2 == 0) goto Le
            int r3 = r8.f49590c
            int r3 = r3 + r1
            r8.f49590c = r3
        Le:
            j$.time.format.e[] r3 = r7.f49529a     // Catch: java.lang.Throwable -> L27
            int r4 = r3.length     // Catch: java.lang.Throwable -> L27
            r5 = 0
        L12:
            if (r5 >= r4) goto L2c
            r6 = r3[r5]     // Catch: java.lang.Throwable -> L27
            boolean r6 = r6.mo56170h(r8, r9)     // Catch: java.lang.Throwable -> L27
            if (r6 != 0) goto L29
            r9.setLength(r0)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L2f
        L21:
            int r9 = r8.f49590c
            int r9 = r9 - r1
            r8.f49590c = r9
            return r1
        L27:
            r9 = move-exception
            goto L30
        L29:
            int r5 = r5 + 1
            goto L12
        L2c:
            if (r2 == 0) goto L2f
            goto L21
        L2f:
            return r1
        L30:
            if (r2 == 0) goto L37
            int r0 = r8.f49590c
            int r0 = r0 - r1
            r8.f49590c = r0
        L37:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.format.C16956d.mo56170h(j$.time.format.x, java.lang.StringBuilder):boolean");
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        boolean z11 = this.f49530b;
        InterfaceC16957e[] interfaceC16957eArr = this.f49529a;
        int i12 = 0;
        if (z11) {
            ArrayList arrayList = c16974v.f49582d;
            C16949C c16949cM56194c = c16974v.m56194c();
            c16949cM56194c.getClass();
            C16949C c16949c = new C16949C();
            ((HashMap) c16949c.f49490a).putAll(c16949cM56194c.f49490a);
            c16949c.f49491b = c16949cM56194c.f49491b;
            c16949c.f49492c = c16949cM56194c.f49492c;
            c16949c.f49493d = c16949cM56194c.f49493d;
            arrayList.add(c16949c);
            int length = interfaceC16957eArr.length;
            int iMo56171i = i11;
            while (i12 < length) {
                iMo56171i = interfaceC16957eArr[i12].mo56171i(c16974v, charSequence, iMo56171i);
                if (iMo56171i < 0) {
                    c16974v.f49582d.remove(r8.size() - 1);
                    return i11;
                }
                i12++;
            }
            c16974v.f49582d.remove(r8.size() - 2);
            return iMo56171i;
        }
        int length2 = interfaceC16957eArr.length;
        while (i12 < length2) {
            i11 = interfaceC16957eArr[i12].mo56171i(c16974v, charSequence, i11);
            if (i11 < 0) {
                return i11;
            }
            i12++;
        }
        return i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        InterfaceC16957e[] interfaceC16957eArr = this.f49529a;
        if (interfaceC16957eArr != null) {
            boolean z11 = this.f49530b;
            sb2.append(z11 ? "[" : "(");
            for (InterfaceC16957e interfaceC16957e : interfaceC16957eArr) {
                sb2.append(interfaceC16957e);
            }
            sb2.append(z11 ? "]" : ")");
        }
        return sb2.toString();
    }
}
