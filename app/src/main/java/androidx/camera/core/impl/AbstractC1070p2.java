package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.C1047k;

/* renamed from: androidx.camera.core.impl.p2 */
/* loaded from: classes3.dex */
public abstract class AbstractC1070p2 {

    /* renamed from: a */
    public static final Range f3804a = new Range(0, 0);

    /* renamed from: androidx.camera.core.impl.p2$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC1070p2 mo4152a();

        /* renamed from: b */
        public abstract a mo4153b(DynamicRange dynamicRange);

        /* renamed from: c */
        public abstract a mo4154c(Range range);

        /* renamed from: d */
        public abstract a mo4155d(Config config);

        /* renamed from: e */
        public abstract a mo4156e(Size size);

        /* renamed from: f */
        public abstract a mo4157f(boolean z11);
    }

    /* renamed from: a */
    public static a m4234a(Size size) {
        return new C1047k.b().mo4156e(size).mo4154c(f3804a).mo4153b(DynamicRange.f3305d).mo4157f(false);
    }

    /* renamed from: b */
    public abstract DynamicRange mo4146b();

    /* renamed from: c */
    public abstract Range mo4147c();

    /* renamed from: d */
    public abstract Config mo4148d();

    /* renamed from: e */
    public abstract Size mo4149e();

    /* renamed from: f */
    public abstract boolean mo4150f();

    /* renamed from: g */
    public abstract a mo4151g();
}
