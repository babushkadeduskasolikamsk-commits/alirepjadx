package androidx.camera.view;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.camera.view.C1366d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.camera.view.d */
/* loaded from: classes3.dex */
public final class C1366d {

    /* renamed from: b */
    public final OrientationEventListener f4720b;

    /* renamed from: a */
    public final Object f4719a = new Object();

    /* renamed from: c */
    public final Map f4721c = new HashMap();

    /* renamed from: d */
    public boolean f4722d = false;

    /* renamed from: androidx.camera.view.d$a */
    public class a extends OrientationEventListener {

        /* renamed from: a */
        public int f4723a;

        public a(Context context) {
            super(context);
            this.f4723a = -1;
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            int iM5398b;
            ArrayList arrayList;
            if (i11 == -1 || this.f4723a == (iM5398b = C1366d.m5398b(i11))) {
                return;
            }
            this.f4723a = iM5398b;
            synchronized (C1366d.this.f4719a) {
                arrayList = new ArrayList(C1366d.this.f4721c.values());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((c) it.next()).m5404c(iM5398b);
            }
        }
    }

    /* renamed from: androidx.camera.view.d$b */
    public interface b {
        /* renamed from: a */
        void mo5401a(int i11);
    }

    /* renamed from: androidx.camera.view.d$c */
    public static class c {

        /* renamed from: a */
        public final b f4725a;

        /* renamed from: b */
        public final Executor f4726b;

        /* renamed from: c */
        public final AtomicBoolean f4727c = new AtomicBoolean(true);

        public c(b bVar, Executor executor) {
            this.f4725a = bVar;
            this.f4726b = executor;
        }

        /* renamed from: a */
        public static /* synthetic */ void m5402a(c cVar, int i11) {
            if (cVar.f4727c.get()) {
                cVar.f4725a.mo5401a(i11);
            }
        }

        /* renamed from: b */
        public void m5403b() {
            this.f4727c.set(false);
        }

        /* renamed from: c */
        public void m5404c(final int i11) {
            this.f4726b.execute(new Runnable() { // from class: b2.z
                @Override // java.lang.Runnable
                public final void run() {
                    C1366d.c.m5402a(this.f11690a, i11);
                }
            });
        }
    }

    public C1366d(Context context) {
        this.f4720b = new a(context);
    }

    /* renamed from: b */
    public static int m5398b(int i11) {
        if (i11 >= 315 || i11 < 45) {
            return 0;
        }
        if (i11 >= 225) {
            return 1;
        }
        return i11 >= 135 ? 2 : 3;
    }

    /* renamed from: a */
    public boolean m5399a(Executor executor, b bVar) {
        synchronized (this.f4719a) {
            try {
                if (!this.f4720b.canDetectOrientation() && !this.f4722d) {
                    return false;
                }
                this.f4721c.put(bVar, new c(bVar, executor));
                this.f4720b.enable();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m5400c(b bVar) {
        synchronized (this.f4719a) {
            try {
                c cVar = (c) this.f4721c.get(bVar);
                if (cVar != null) {
                    cVar.m5403b();
                    this.f4721c.remove(bVar);
                }
                if (this.f4721c.isEmpty()) {
                    this.f4720b.disable();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
