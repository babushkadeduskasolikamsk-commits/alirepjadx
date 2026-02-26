package mp;

import id0.C15375a;
import java.lang.Thread;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mp.a */
/* loaded from: classes.dex */
public abstract class AbstractC19201a {

    /* renamed from: mp.a$a */
    public static final class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a */
        public final Thread.UncaughtExceptionHandler f56004a = Thread.getDefaultUncaughtExceptionHandler();

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread t11, Throwable e11) {
            Intrinsics.checkNotNullParameter(t11, "t");
            Intrinsics.checkNotNullParameter(e11, "e");
            String name = e11.getClass().getName();
            Throwable cause = e11.getCause();
            String name2 = cause != null ? cause.getClass().getName() : null;
            if (name2 == null) {
                name2 = "";
            }
            if (Intrinsics.areEqual("android.net.ConnectivityManager$TooManyRequestsException", name) || Intrinsics.areEqual("android.net.ConnectivityManager$TooManyRequestsException", name2)) {
                C15375a.f45434a.m53416a(name2);
                return;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f56004a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(t11, e11);
            }
        }
    }

    /* renamed from: a */
    public static final void m61507a() {
        Thread.setDefaultUncaughtExceptionHandler(new a());
    }
}
