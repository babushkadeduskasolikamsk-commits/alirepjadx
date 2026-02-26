package p209f6;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: f6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14446a {

    /* renamed from: a */
    public static AtomicInteger f42752a = new AtomicInteger(0);

    /* renamed from: a */
    public static String m50866a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(16);
        if (str != null) {
            sb2.append(str);
            sb2.append('.');
        }
        if (str2 != null) {
            sb2.append(str2);
            sb2.append(f42752a.incrementAndGet() & Integer.MAX_VALUE);
        }
        return sb2.toString();
    }
}
