package p047c1;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.core.impl.C1034g2;

/* renamed from: c1.o */
/* loaded from: classes3.dex */
public class C3515o {

    /* renamed from: a */
    public final boolean f12186a;

    /* renamed from: b */
    public boolean f12187b = false;

    public C3515o(C1034g2 c1034g2) {
        this.f12186a = c1034g2.m4100b(AutoFlashUnderExposedQuirk.class) != null;
    }

    /* renamed from: a */
    public void m15486a() {
        this.f12187b = false;
    }

    /* renamed from: b */
    public void m15487b() {
        this.f12187b = true;
    }

    /* renamed from: c */
    public boolean m15488c(int i11) {
        return this.f12187b && i11 == 0 && this.f12186a;
    }
}
