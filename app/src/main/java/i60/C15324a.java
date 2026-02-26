package i60;

import android.os.SystemClock;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i60.a */
/* loaded from: classes5.dex */
public final class C15324a implements InterfaceC15325b {

    /* renamed from: a */
    public static final C15324a f45330a = new C15324a();

    /* renamed from: b */
    public static final ArrayDeque f45331b = new ArrayDeque();

    @Override // i60.InterfaceC15325b
    /* renamed from: a */
    public synchronized void mo53308a(int i11, long j11) {
        m53309b(i11);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayDeque arrayDeque = f45331b;
        arrayDeque.addLast(Long.valueOf(jElapsedRealtime));
        Long firstTimestamp = (Long) arrayDeque.removeFirst();
        Intrinsics.checkNotNullExpressionValue(firstTimestamp, "firstTimestamp");
        long jLongValue = j11 - (jElapsedRealtime - firstTimestamp.longValue());
        if (jLongValue > 0) {
            Thread.sleep(jLongValue);
        }
    }

    /* renamed from: b */
    public final synchronized void m53309b(int i11) {
        try {
            ArrayDeque arrayDeque = f45331b;
            if (i11 == arrayDeque.size()) {
                return;
            }
            int i12 = 0;
            if (i11 > arrayDeque.size()) {
                int size = i11 - arrayDeque.size();
                while (i12 < size) {
                    i12++;
                    f45331b.addFirst(0L);
                }
            } else {
                int size2 = arrayDeque.size() - i11;
                while (i12 < size2) {
                    i12++;
                    f45331b.removeFirst();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
