package kotlinx.coroutines.internal;

import java.util.Collection;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.InterfaceC18432j0;

/* renamed from: kotlinx.coroutines.internal.f */
/* loaded from: classes6.dex */
public abstract class AbstractC18399f {

    /* renamed from: a */
    public static final Collection f53603a = SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(InterfaceC18432j0.class, InterfaceC18432j0.class.getClassLoader()).iterator()));

    /* renamed from: a */
    public static final Collection m59008a() {
        return f53603a;
    }

    /* renamed from: b */
    public static final void m59009b(Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }
}
