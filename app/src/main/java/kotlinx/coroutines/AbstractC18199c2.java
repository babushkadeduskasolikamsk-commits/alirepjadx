package kotlinx.coroutines;

import kotlinx.coroutines.internal.AbstractC18411l;

/* renamed from: kotlinx.coroutines.c2 */
/* loaded from: classes3.dex */
public abstract class AbstractC18199c2 extends AbstractC18385i0 {
    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: t0 */
    public AbstractC18385i0 mo58329t0(int i11, String str) {
        AbstractC18411l.m59054a(i11);
        return AbstractC18411l.m59055b(this, str);
    }

    /* renamed from: w0 */
    public abstract AbstractC18199c2 mo57683w0();

    /* renamed from: x0 */
    public final String m58330x0() {
        AbstractC18199c2 abstractC18199c2Mo57683w0;
        AbstractC18199c2 abstractC18199c2M59438c = C18527z0.m59438c();
        if (this == abstractC18199c2M59438c) {
            return "Dispatchers.Main";
        }
        try {
            abstractC18199c2Mo57683w0 = abstractC18199c2M59438c.mo57683w0();
        } catch (UnsupportedOperationException unused) {
            abstractC18199c2Mo57683w0 = null;
        }
        if (this == abstractC18199c2Mo57683w0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
