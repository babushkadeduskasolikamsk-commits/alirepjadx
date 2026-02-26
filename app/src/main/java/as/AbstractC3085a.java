package as;

import android.app.Application;
import android.content.res.Resources;
import p563rq.AbstractC20861f;
import p607sp.AbstractC21585b;

/* renamed from: as.a */
/* loaded from: classes.dex */
public abstract class AbstractC3085a {
    /* renamed from: a */
    public static void m14448a(Application application) throws Resources.NotFoundException {
        String string;
        try {
            string = application.getResources().getString(AbstractC20861f.f61785w);
        } catch (Resources.NotFoundException unused) {
            string = "phone";
        }
        AbstractC21585b.c.m69245i(string);
    }

    /* renamed from: b */
    public static void m14449b(Application application, boolean z11) throws Resources.NotFoundException {
        if (z11) {
            m14448a(application);
        }
    }
}
