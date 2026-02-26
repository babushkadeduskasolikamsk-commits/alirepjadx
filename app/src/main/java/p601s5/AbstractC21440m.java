package p601s5;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: s5.m */
/* loaded from: classes.dex */
public abstract class AbstractC21440m {

    /* renamed from: a */
    public static AtomicInteger f63476a = new AtomicInteger();

    /* renamed from: a */
    public static String m68851a(String str) {
        if (f63476a.get() == Integer.MAX_VALUE) {
            f63476a.set(0);
        }
        return !TextUtils.isEmpty(str) ? AbstractC21441n.m68856e(str, ".AWCN", String.valueOf(f63476a.incrementAndGet())) : AbstractC21441n.m68855d("AWCN", String.valueOf(f63476a.incrementAndGet()));
    }
}
