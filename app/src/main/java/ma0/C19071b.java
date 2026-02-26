package ma0;

import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.internal.AbstractC18411l;

/* renamed from: ma0.b */
/* loaded from: classes3.dex */
public final class C19071b extends AbstractC19074e {

    /* renamed from: h */
    public static final C19071b f55539h = new C19071b();

    public C19071b() {
        super(AbstractC19078i.f55551c, AbstractC19078i.f55552d, AbstractC19078i.f55553e, AbstractC19078i.f55549a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: t0 */
    public AbstractC18385i0 mo58329t0(int i11, String str) {
        AbstractC18411l.m59054a(i11);
        return i11 >= AbstractC19078i.f55551c ? AbstractC18411l.m59055b(this, str) : super.mo58329t0(i11, str);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        return "Dispatchers.Default";
    }
}
