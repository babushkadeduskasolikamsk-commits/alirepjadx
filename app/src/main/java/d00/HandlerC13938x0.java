package d00;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.common.HandlerC9125l;
import p315j$.util.Objects;

/* renamed from: d00.x0 */
/* loaded from: classes.dex */
public final class HandlerC13938x0 extends HandlerC9125l {

    /* renamed from: b */
    public final /* synthetic */ AbstractC13880c f41364b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC13938x0(AbstractC13880c abstractC13880c, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC13880c);
        this.f41364b = abstractC13880c;
    }

    /* renamed from: a */
    public static final void m49378a(Message message) {
        AbstractC13940y0 abstractC13940y0 = (AbstractC13940y0) message.obj;
        if (abstractC13940y0 != null) {
            abstractC13940y0.m49383c();
        }
    }

    /* renamed from: b */
    public static final boolean m49379b(Message message) {
        int i11 = message.what;
        return i11 == 2 || i11 == 1 || i11 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AbstractC13880c abstractC13880c = this.f41364b;
        if (abstractC13880c.f41238D.get() != message.arg1) {
            if (m49379b(message)) {
                m49378a(message);
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 == 1 || i11 == 7 || ((i11 == 4 && !abstractC13880c.m49240x()) || message.what == 5)) && !abstractC13880c.m49220f()) {
            m49378a(message);
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            abstractC13880c.m49230l0(new ConnectionResult(message.arg2));
            if (abstractC13880c.m49219e0() && !abstractC13880c.m49232m0()) {
                abstractC13880c.m49216b0(3, null);
                return;
            }
            ConnectionResult connectionResultM49229k0 = abstractC13880c.m49229k0() != null ? abstractC13880c.m49229k0() : new ConnectionResult(8);
            abstractC13880c.f41254p.mo14664a(connectionResultM49229k0);
            abstractC13880c.m49205P(connectionResultM49229k0);
            return;
        }
        if (i12 == 5) {
            ConnectionResult connectionResultM49229k02 = abstractC13880c.m49229k0() != null ? abstractC13880c.m49229k0() : new ConnectionResult(8);
            abstractC13880c.f41254p.mo14664a(connectionResultM49229k02);
            abstractC13880c.m49205P(connectionResultM49229k02);
            return;
        }
        if (i12 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            abstractC13880c.f41254p.mo14664a(connectionResult);
            abstractC13880c.m49205P(connectionResult);
            return;
        }
        if (i12 == 6) {
            abstractC13880c.m49216b0(5, null);
            if (abstractC13880c.m49226i0() != null) {
                abstractC13880c.m49226i0().onConnectionSuspended(message.arg2);
            }
            abstractC13880c.mo34694Q(message.arg2);
            abstractC13880c.m49217c0(5, 1, null);
            return;
        }
        if (i12 == 2 && !abstractC13880c.m49215b()) {
            m49378a(message);
            return;
        }
        if (m49379b(message)) {
            ((AbstractC13940y0) message.obj).m49382b();
            return;
        }
        int i13 = message.what;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 34);
        sb2.append("Don't know how to handle message: ");
        sb2.append(i13);
        Log.wtf("GmsClient", sb2.toString(), new Exception());
    }
}
