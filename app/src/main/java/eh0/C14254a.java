package eh0;

import android.os.Build;

/* renamed from: eh0.a */
/* loaded from: classes6.dex */
public final class C14254a {

    /* renamed from: a */
    public int f42088a;

    /* renamed from: a */
    public final int m50326a() {
        return this.f42088a;
    }

    /* renamed from: b */
    public final C14254a m50327b() {
        this.f42088a |= 268435456;
        return this;
    }

    /* renamed from: c */
    public final C14254a m50328c() {
        this.f42088a |= Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
        return this;
    }

    /* renamed from: d */
    public final C14254a m50329d() {
        this.f42088a |= 134217728;
        return this;
    }
}
