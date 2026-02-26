package p696w3;

import android.os.Build;
import android.os.ext.SdkExtensions;
import kotlin.time.DurationKt;

/* renamed from: w3.a */
/* loaded from: classes3.dex */
public final class C22629a {

    /* renamed from: a */
    public static final C22629a f67263a = new C22629a();

    /* renamed from: w3.a$a */
    public static final class a {

        /* renamed from: a */
        public static final a f67264a = new a();

        /* renamed from: a */
        public final int m72053a() {
            return SdkExtensions.getExtensionVersion(31);
        }
    }

    /* renamed from: w3.a$b */
    public static final class b {

        /* renamed from: a */
        public static final b f67265a = new b();

        /* renamed from: a */
        public final int m72054a() {
            return SdkExtensions.getExtensionVersion(DurationKt.NANOS_IN_MILLIS);
        }
    }

    /* renamed from: a */
    public final int m72051a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.f67265a.m72054a();
        }
        return 0;
    }

    /* renamed from: b */
    public final int m72052b() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 31 || i11 == 32) {
            return a.f67264a.m72053a();
        }
        return 0;
    }
}
