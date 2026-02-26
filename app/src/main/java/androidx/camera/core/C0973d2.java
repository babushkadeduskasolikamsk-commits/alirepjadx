package androidx.camera.core;

import android.support.v4.media.AbstractC0272a;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.core.d2 */
/* loaded from: classes3.dex */
public final class C0973d2 {

    /* renamed from: a */
    public final ViewPort f3471a;

    /* renamed from: b */
    public final List f3472b;

    /* renamed from: c */
    public final List f3473c;

    /* renamed from: androidx.camera.core.d2$a */
    public static final class a {

        /* renamed from: d */
        public static final List f3474d = Arrays.asList(1, 2, 4, 3, 7);

        /* renamed from: a */
        public ViewPort f3475a;

        /* renamed from: b */
        public final List f3476b = new ArrayList();

        /* renamed from: c */
        public final List f3477c = new ArrayList();

        /* renamed from: a */
        public a m3838a(CameraEffect cameraEffect) {
            this.f3477c.add(cameraEffect);
            return this;
        }

        /* renamed from: b */
        public a m3839b(UseCase useCase) {
            this.f3476b.add(useCase);
            return this;
        }

        /* renamed from: c */
        public C0973d2 m3840c() {
            AbstractC1614i.m7163b(!this.f3476b.isEmpty(), "UseCase must not be empty.");
            m3841d();
            return new C0973d2(this.f3475a, this.f3476b, this.f3477c);
        }

        /* renamed from: d */
        public final void m3841d() {
            Iterator it = this.f3477c.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                throw null;
            }
        }

        /* renamed from: e */
        public a m3842e(ViewPort viewPort) {
            this.f3475a = viewPort;
            return this;
        }
    }

    public C0973d2(ViewPort viewPort, List list, List list2) {
        this.f3471a = viewPort;
        this.f3472b = list;
        this.f3473c = list2;
    }

    /* renamed from: a */
    public List m3835a() {
        return this.f3473c;
    }

    /* renamed from: b */
    public List m3836b() {
        return this.f3472b;
    }

    /* renamed from: c */
    public ViewPort m3837c() {
        return this.f3471a;
    }
}
