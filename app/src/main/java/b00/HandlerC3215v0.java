package b00;

import android.os.Looper;
import android.os.Message;
import p315j$.util.Objects;
import y00.HandlerC23096i;

/* renamed from: b00.v0 */
/* loaded from: classes5.dex */
public final class HandlerC3215v0 extends HandlerC23096i {

    /* renamed from: b */
    public final /* synthetic */ C3219w0 f11575b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3215v0(C3219w0 c3219w0, Looper looper) {
        super(looper);
        Objects.requireNonNull(c3219w0);
        this.f11575b = c3219w0;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == 1) {
            ((AbstractC3211u0) message.obj).m14844b(this.f11575b);
        } else {
            if (i11 == 2) {
                throw ((RuntimeException) message.obj);
            }
            new StringBuilder(String.valueOf(i11).length() + 20);
        }
    }
}
