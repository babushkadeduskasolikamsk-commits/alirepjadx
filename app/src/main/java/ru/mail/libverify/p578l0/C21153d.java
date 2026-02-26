package ru.mail.libverify.p578l0;

import hh0.AbstractC15131a;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;

/* renamed from: ru.mail.libverify.l0.d */
/* loaded from: classes6.dex */
public final class C21153d {

    /* renamed from: a */
    public final AtomicReference f62871a = new AtomicReference(b.UNKNOWN);

    /* renamed from: ru.mail.libverify.l0.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62872a;

        static {
            int[] iArr = new int[b.values().length];
            f62872a = iArr;
            try {
                iArr[b.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62872a[b.HAS_INSTALLATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62872a[b.INITIALIZING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62872a[b.NO_INSTALLATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62872a[b.RESETTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.l0.d$b */
    public enum b {
        UNKNOWN,
        NO_INSTALLATION,
        INITIALIZING,
        RESETTING,
        HAS_INSTALLATION
    }

    /* renamed from: a */
    public final void m68031a(b bVar) {
        this.f62871a.set(bVar);
    }

    /* renamed from: b */
    public final boolean m68032b(File file) {
        b bVar = (b) this.f62871a.get();
        AbstractC15131a.m52863l("InstallationHelper", "state %s", this.f62871a);
        int i11 = a.f62872a[bVar.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return true;
            }
            if (i11 == 4 || i11 == 5) {
                return false;
            }
            throw new IllegalStateException("Undefined state");
        }
        try {
            if (file.exists()) {
                AbstractC3269r.m14909a(this.f62871a, b.UNKNOWN, b.HAS_INSTALLATION);
                return true;
            }
            AbstractC3269r.m14909a(this.f62871a, b.UNKNOWN, b.NO_INSTALLATION);
            return false;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("InstallationHelper", "failed to check installation file", th2);
            return false;
        }
    }
}
