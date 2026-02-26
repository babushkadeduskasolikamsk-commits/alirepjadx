package androidx.view.contextaware;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.contextaware.b */
/* loaded from: classes.dex */
public final class C0437b {

    /* renamed from: a */
    public final Set f1195a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public volatile Context f1196b;

    /* renamed from: a */
    public final void m1203a(InterfaceC0439d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Context context = this.f1196b;
        if (context != null) {
            listener.mo1207a(context);
        }
        this.f1195a.add(listener);
    }

    /* renamed from: b */
    public final void m1204b() {
        this.f1196b = null;
    }

    /* renamed from: c */
    public final void m1205c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1196b = context;
        Iterator it = this.f1195a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0439d) it.next()).mo1207a(context);
        }
    }

    /* renamed from: d */
    public final void m1206d(InterfaceC0439d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f1195a.remove(listener);
    }
}
