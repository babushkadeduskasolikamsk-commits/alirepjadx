package p693w0;

import android.app.PendingIntent;
import android.os.IBinder;
import p045c.InterfaceC3493a;

/* renamed from: w0.c */
/* loaded from: classes3.dex */
public class C22609c {

    /* renamed from: a */
    public final InterfaceC3493a f67229a;

    /* renamed from: b */
    public final PendingIntent f67230b;

    /* renamed from: c */
    public final AbstractC22607a f67231c;

    /* renamed from: w0.c$a */
    public class a extends AbstractC22607a {
        public a() {
        }
    }

    public C22609c(InterfaceC3493a interfaceC3493a, PendingIntent pendingIntent) {
        if (interfaceC3493a == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.f67229a = interfaceC3493a;
        this.f67230b = pendingIntent;
        this.f67231c = interfaceC3493a == null ? null : new a();
    }

    /* renamed from: a */
    public IBinder m72003a() {
        InterfaceC3493a interfaceC3493a = this.f67229a;
        if (interfaceC3493a == null) {
            return null;
        }
        return interfaceC3493a.asBinder();
    }

    /* renamed from: b */
    public final IBinder m72004b() {
        InterfaceC3493a interfaceC3493a = this.f67229a;
        if (interfaceC3493a != null) {
            return interfaceC3493a.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    /* renamed from: c */
    public PendingIntent m72005c() {
        return this.f67230b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C22609c)) {
            return false;
        }
        C22609c c22609c = (C22609c) obj;
        PendingIntent pendingIntentM72005c = c22609c.m72005c();
        PendingIntent pendingIntent = this.f67230b;
        if ((pendingIntent == null) != (pendingIntentM72005c == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentM72005c) : m72004b().equals(c22609c.m72004b());
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.f67230b;
        return pendingIntent != null ? pendingIntent.hashCode() : m72004b().hashCode();
    }
}
