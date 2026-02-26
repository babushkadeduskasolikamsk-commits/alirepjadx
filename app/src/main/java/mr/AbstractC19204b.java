package mr;

import android.content.Context;
import android.os.Build;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import p224fq.C14534b;
import p546r7.AbstractC20679a;
import p607sp.AbstractC21585b;

/* renamed from: mr.b */
/* loaded from: classes.dex */
public abstract class AbstractC19204b {
    /* renamed from: a */
    public static C14534b m61510a() {
        Context contextM30717b = AbstractC8160a.m30717b();
        C14534b c14534b = new C14534b();
        if (contextM30717b != null) {
            try {
                c14534b.f42927a = AbstractC20679a.m66169c(contextM30717b);
                c14534b.f42931e = AbstractC21585b.b.m69236b();
                c14534b.f42928b = AbstractC8182a.m30827f();
                c14534b.f42929c = String.valueOf(Build.VERSION.SDK_INT);
                try {
                    C7039f c7039f = C7039f.f22165a;
                    if (c7039f.mo26839a()) {
                        c14534b.f42930d = c7039f.m26850i().adminSeq;
                    }
                } catch (Throwable th2) {
                    AbstractC8190i.m30866d("TrackUserInfo", th2, new Object[0]);
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("TrackUserInfo", e11, new Object[0]);
            }
        }
        return c14534b;
    }
}
