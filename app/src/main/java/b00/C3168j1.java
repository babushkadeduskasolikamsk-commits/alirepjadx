package b00;

import android.os.Looper;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.internal.AbstractC8917a;

/* renamed from: b00.j1 */
/* loaded from: classes.dex */
public final class C3168j1 extends AbstractC3230z {

    /* renamed from: c */
    public final AbstractC8909c f11453c;

    public C3168j1(AbstractC8909c abstractC8909c) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f11453c = abstractC8909c;
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: g */
    public final AbstractC8917a mo14732g(AbstractC8917a abstractC8917a) {
        return this.f11453c.m34047p(abstractC8917a);
    }

    @Override // com.google.android.gms.common.api.AbstractC8910d
    /* renamed from: i */
    public final Looper mo14733i() {
        return this.f11453c.m34052u();
    }
}
