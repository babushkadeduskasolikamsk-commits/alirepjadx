package s20;

import java.util.concurrent.ThreadFactory;

/* renamed from: s20.d */
/* loaded from: classes.dex */
public final class ThreadFactoryC21388d implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "SplitCompatBackgroundThread");
    }
}
