package p832zz;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzt;
import i10.C15270j;

/* renamed from: zz.x */
/* loaded from: classes.dex */
public abstract class AbstractC23486x {

    /* renamed from: a */
    public final int f69950a;

    /* renamed from: b */
    public final C15270j f69951b = new C15270j();

    /* renamed from: c */
    public final int f69952c;

    /* renamed from: d */
    public final Bundle f69953d;

    public AbstractC23486x(int i11, int i12, Bundle bundle) {
        this.f69950a = i11;
        this.f69952c = i12;
        this.f69953d = bundle;
    }

    /* renamed from: a */
    public abstract void mo74252a(Bundle bundle);

    /* renamed from: b */
    public abstract boolean mo74253b();

    /* renamed from: c */
    public final void m74254c(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            zztVar.toString();
        }
        this.f69951b.m53168b(zztVar);
    }

    /* renamed from: d */
    public final void m74255d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            String.valueOf(obj);
        }
        this.f69951b.m53169c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f69952c + " id=" + this.f69950a + " oneWay=" + mo74253b() + "}";
    }
}
