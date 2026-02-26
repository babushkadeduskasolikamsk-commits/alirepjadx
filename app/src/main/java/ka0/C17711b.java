package ka0;

import android.os.Build;
import java.lang.Thread;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC18432j0;
import org.jetbrains.annotations.Nullable;

/* renamed from: ka0.b */
/* loaded from: classes6.dex */
public final class C17711b extends AbstractCoroutineContextElement implements InterfaceC18432j0 {

    @Nullable
    private volatile Object _preHandler;

    public C17711b() {
        super(InterfaceC18432j0.f53654l0);
        this._preHandler = this;
    }

    @Override // kotlinx.coroutines.InterfaceC18432j0
    /* renamed from: N */
    public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
        int i11 = Build.VERSION.SDK_INT;
        if (26 > i11 || i11 >= 28) {
            return;
        }
        Method methodM57672i0 = m57672i0();
        Object objInvoke = methodM57672i0 != null ? methodM57672i0.invoke(null, null) : null;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th2);
        }
    }

    /* renamed from: i0 */
    public final Method m57672i0() {
        Object obj = this._preHandler;
        if (obj != this) {
            return (Method) obj;
        }
        Method method = null;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (Modifier.isPublic(declaredMethod.getModifiers())) {
                if (Modifier.isStatic(declaredMethod.getModifiers())) {
                    method = declaredMethod;
                }
            }
        } catch (Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }
}
