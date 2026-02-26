package kotlinx.datetime.internal.format.parser;

import kotlinx.datetime.internal.format.parser.InterfaceC18637g;
import oa0.AbstractC19622h;

/* renamed from: kotlinx.datetime.internal.format.parser.f */
/* loaded from: classes6.dex */
public abstract class AbstractC18636f {
    /* renamed from: d */
    public static final int m59900d(CharSequence charSequence, int i11, int i12) {
        int iM62646a = 0;
        while (i11 < i12) {
            iM62646a = (iM62646a * 10) + AbstractC19622h.m62646a(charSequence.charAt(i11));
            i11++;
        }
        return iM62646a;
    }

    /* renamed from: e */
    public static final Integer m59901e(CharSequence charSequence, int i11, int i12) {
        int iM62646a = 0;
        while (i11 < i12) {
            iM62646a = (iM62646a * 10) + AbstractC19622h.m62646a(charSequence.charAt(i11));
            if (iM62646a < 0) {
                return null;
            }
            i11++;
        }
        return Integer.valueOf(iM62646a);
    }

    /* renamed from: f */
    public static final InterfaceC18637g m59902f(InterfaceC18631a interfaceC18631a, Object obj, Object obj2) {
        Object objMo59844c = interfaceC18631a.mo59844c(obj, obj2);
        if (objMo59844c == null) {
            return null;
        }
        return new InterfaceC18637g.a(objMo59844c);
    }
}
