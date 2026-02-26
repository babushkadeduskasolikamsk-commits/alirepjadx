package ka0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* renamed from: ka0.h */
/* loaded from: classes3.dex */
public abstract class AbstractC17717h {

    /* renamed from: a */
    public static final AbstractC17716g f52570a;

    @Nullable
    private static volatile Choreographer choreographer;

    static {
        Object objM74317constructorimpl;
        byte b11 = 0;
        byte b12 = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(new C17715f(m57684a(Looper.getMainLooper(), true), b12 == true ? 1 : 0, 2, b11 == true ? 1 : 0));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        f52570a = (AbstractC17716g) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
    }

    /* renamed from: a */
    public static final Handler m57684a(Looper looper, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!z11) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }

    /* renamed from: b */
    public static final AbstractC17716g m57685b(Handler handler, String str) {
        return new C17715f(handler, str);
    }

    /* renamed from: c */
    public static /* synthetic */ AbstractC17716g m57686c(Handler handler, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return m57685b(handler, str);
    }
}
