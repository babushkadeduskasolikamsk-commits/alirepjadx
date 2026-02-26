package b00;

import android.os.Looper;
import android.os.Message;
import p315j$.util.Objects;
import y00.HandlerC23096i;

/* renamed from: b00.q0 */
/* loaded from: classes5.dex */
public final class HandlerC3195q0 extends HandlerC23096i {

    /* renamed from: b */
    public final /* synthetic */ C3203s0 f11526b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3195q0(C3203s0 c3203s0, Looper looper) {
        super(looper);
        Objects.requireNonNull(c3203s0);
        this.f11526b = c3203s0;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == 1) {
            this.f11526b.m14830u();
        } else if (i11 != 2) {
            new StringBuilder(String.valueOf(i11).length() + 20);
        } else {
            this.f11526b.m14829t();
        }
    }
}
