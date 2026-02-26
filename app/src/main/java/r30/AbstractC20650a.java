package r30;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import q40.AbstractC20365b;
import q40.C20364a;

/* renamed from: r30.a */
/* loaded from: classes.dex */
public abstract class AbstractC20650a {

    /* renamed from: a */
    public static volatile FirebaseAnalytics f60809a;

    /* renamed from: b */
    public static final Object f60810b = new Object();

    /* renamed from: a */
    public static final FirebaseAnalytics m66089a(C20364a c20364a) {
        Intrinsics.checkNotNullParameter(c20364a, "<this>");
        if (f60809a == null) {
            synchronized (f60810b) {
                try {
                    if (f60809a == null) {
                        f60809a = FirebaseAnalytics.getInstance(AbstractC20365b.m65188a(C20364a.f59966a).m43498l());
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        FirebaseAnalytics firebaseAnalytics = f60809a;
        Intrinsics.checkNotNull(firebaseAnalytics);
        return firebaseAnalytics;
    }
}
