package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.serialization.json.internal.l */
/* loaded from: classes3.dex */
public abstract class AbstractC18691l {

    /* renamed from: a */
    public final ArrayDeque f54229a = new ArrayDeque();

    /* renamed from: b */
    public int f54230b;

    /* renamed from: a */
    public final void m60163a(char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (this) {
            try {
                if (this.f54230b + array.length < AbstractC18687j.f54222a) {
                    this.f54230b += array.length;
                    this.f54229a.addLast(array);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final char[] m60164b(int i11) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f54229a.removeLastOrNull();
            if (cArr != null) {
                this.f54230b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i11] : cArr;
    }
}
