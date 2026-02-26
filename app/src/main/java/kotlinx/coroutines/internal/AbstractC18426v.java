package kotlinx.coroutines.internal;

import kotlin.ExceptionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC18436k0;

/* renamed from: kotlinx.coroutines.internal.v */
/* loaded from: classes6.dex */
public abstract class AbstractC18426v {
    /* renamed from: a */
    public static final void m59102a(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        UndeliveredElementException undeliveredElementExceptionM59103b = m59103b(function1, obj, null);
        if (undeliveredElementExceptionM59103b != null) {
            AbstractC18436k0.m59122a(coroutineContext, undeliveredElementExceptionM59103b);
        }
    }

    /* renamed from: b */
    public static final UndeliveredElementException m59103b(Function1 function1, Object obj, UndeliveredElementException undeliveredElementException) {
        try {
            function1.invoke(obj);
            return undeliveredElementException;
        } catch (Throwable th2) {
            if (undeliveredElementException != null && undeliveredElementException.getCause() != th2) {
                ExceptionsKt.addSuppressed(undeliveredElementException, th2);
                return undeliveredElementException;
            }
            return new UndeliveredElementException("Exception in undelivered element handler for " + obj, th2);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ UndeliveredElementException m59104c(Function1 function1, Object obj, UndeliveredElementException undeliveredElementException, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            undeliveredElementException = null;
        }
        return m59103b(function1, obj, undeliveredElementException);
    }
}
