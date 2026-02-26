package b00;

import com.google.android.gms.common.api.AbstractC8912f;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import p315j$.util.Objects;

/* renamed from: b00.w2 */
/* loaded from: classes5.dex */
public final class C3221w2 implements AbstractC8912f.a {

    /* renamed from: a */
    public final /* synthetic */ BasePendingResult f11608a;

    /* renamed from: b */
    public final /* synthetic */ C3222x f11609b;

    public C3221w2(C3222x c3222x, BasePendingResult basePendingResult) {
        this.f11608a = basePendingResult;
        Objects.requireNonNull(c3222x);
        this.f11609b = c3222x;
    }

    @Override // com.google.android.gms.common.api.AbstractC8912f.a
    /* renamed from: a */
    public final void mo14876a(Status status) {
        this.f11609b.m14882f().remove(this.f11608a);
    }
}
