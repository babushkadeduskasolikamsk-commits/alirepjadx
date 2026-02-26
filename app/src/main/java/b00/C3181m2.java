package b00;

import android.app.Dialog;
import p315j$.util.Objects;

/* renamed from: b00.m2 */
/* loaded from: classes5.dex */
public final class C3181m2 extends AbstractC3172k1 {

    /* renamed from: a */
    public final /* synthetic */ Dialog f11470a;

    /* renamed from: b */
    public final /* synthetic */ RunnableC3185n2 f11471b;

    public C3181m2(RunnableC3185n2 runnableC3185n2, Dialog dialog) {
        this.f11470a = dialog;
        Objects.requireNonNull(runnableC3185n2);
        this.f11471b = runnableC3185n2;
    }

    @Override // b00.AbstractC3172k1
    /* renamed from: a */
    public final void mo14742a() {
        this.f11471b.f11500b.m14812r();
        Dialog dialog = this.f11470a;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
