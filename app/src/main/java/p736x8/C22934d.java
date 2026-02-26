package p736x8;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: x8.d */
/* loaded from: classes.dex */
public final class C22934d {

    /* renamed from: a */
    public final Handler f67900a;

    /* renamed from: b */
    public Handler f67901b;

    public C22934d(Handler clientHandler) {
        Intrinsics.checkNotNullParameter(clientHandler, "clientHandler");
        this.f67900a = clientHandler;
    }

    /* renamed from: d */
    public static /* synthetic */ void m72733d(C22934d c22934d, Function0 function0, Function0 function02, long j11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j11 = 0;
        }
        c22934d.m72736c(function0, function02, j11);
    }

    /* renamed from: e */
    public static final void m72734e(Function0 function0, final Function0 function02, C22934d c22934d) {
        function0.invoke();
        if (function02 != null) {
            c22934d.f67900a.post(new Runnable() { // from class: x8.c
                @Override // java.lang.Runnable
                public final void run() {
                    C22934d.m72735f(function02);
                }
            });
        }
    }

    /* renamed from: f */
    public static final void m72735f(Function0 function0) {
        function0.invoke();
    }

    /* renamed from: c */
    public final void m72736c(final Function0 backgroundPiece, final Function0 function0, long j11) {
        Intrinsics.checkNotNullParameter(backgroundPiece, "backgroundPiece");
        Handler handler = this.f67901b;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: x8.b
                @Override // java.lang.Runnable
                public final void run() {
                    C22934d.m72734e(backgroundPiece, function0, this);
                }
            }, j11);
        }
    }

    /* renamed from: g */
    public final void m72737g() {
        HandlerThread handlerThread = new HandlerThread("BackgroundExecutor");
        handlerThread.start();
        this.f67901b = new Handler(handlerThread.getLooper());
    }

    /* renamed from: h */
    public final void m72738h() {
        Looper looper;
        Handler handler = this.f67901b;
        if (handler == null || (looper = handler.getLooper()) == null) {
            return;
        }
        looper.quit();
    }
}
