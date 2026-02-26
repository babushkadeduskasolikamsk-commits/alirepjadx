package p469oq;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p317j0.InterfaceC17370c;

/* renamed from: oq.b */
/* loaded from: classes.dex */
public final class C19844b {

    /* renamed from: a */
    public static final C19844b f58580a = new C19844b();

    /* renamed from: b */
    public static final ReentrantReadWriteLock f58581b = new ReentrantReadWriteLock();

    /* renamed from: c */
    public static final List f58582c = new ArrayList();

    /* renamed from: a */
    public static final Object m64069a(InterfaceC19843a processor, int i11) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(processor, "processor");
        ReentrantReadWriteLock reentrantReadWriteLock = f58581b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i12 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i13 = 0; i13 < readHoldCount; i13++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (i11 == -1) {
                objValueOf = Boolean.valueOf(f58582c.add(processor));
            } else {
                f58582c.add(i11, processor);
                objValueOf = Unit.INSTANCE;
            }
            while (i12 < readHoldCount) {
                lock.lock();
                i12++;
            }
            writeLock.unlock();
            return objValueOf;
        } catch (Throwable th2) {
            while (i12 < readHoldCount) {
                lock.lock();
                i12++;
            }
            writeLock.unlock();
            throw th2;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Object m64070b(InterfaceC19843a interfaceC19843a, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        return m64069a(interfaceC19843a, i11);
    }

    /* renamed from: c */
    public static final String m64071c(Context context, InterfaceC17370c interfaceC17370c, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        ReentrantReadWriteLock.ReadLock lock = f58581b.readLock();
        lock.lock();
        try {
            Iterator it = f58582c.iterator();
            while (it.hasNext()) {
                String strMo29178a = ((InterfaceC19843a) it.next()).mo29178a(context, interfaceC17370c, url);
                if (strMo29178a != null) {
                    return strMo29178a;
                }
            }
            return url;
        } finally {
            lock.unlock();
        }
    }
}
