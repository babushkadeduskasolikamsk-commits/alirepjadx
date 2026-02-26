package a00;

import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import p315j$.util.Objects;
import y00.HandlerC23096i;

/* renamed from: a00.k */
/* loaded from: classes5.dex */
public final class HandlerC0025k extends HandlerC23096i {

    /* renamed from: b */
    public final Context f44b;

    /* renamed from: c */
    public final /* synthetic */ C0013d f45c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0025k(C0013d c0013d, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        Objects.requireNonNull(c0013d);
        this.f45c = c0013d;
        this.f44b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Resources.NotFoundException {
        int i11 = message.what;
        if (i11 != 1) {
            new StringBuilder(String.valueOf(i11).length() + 39);
            return;
        }
        C0013d c0013d = this.f45c;
        Context context = this.f44b;
        int iMo12i = c0013d.mo12i(context);
        if (c0013d.mo14m(iMo12i)) {
            c0013d.m18r(context, iMo12i);
        }
    }
}
