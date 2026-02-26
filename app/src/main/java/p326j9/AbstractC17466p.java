package p326j9;

import android.content.Context;
import java.util.Random;

/* renamed from: j9.p */
/* loaded from: classes4.dex */
public abstract class AbstractC17466p {
    /* renamed from: a */
    public static String m57073a(Context context) {
        String strM57078c = AbstractC17467q.m57078c(context);
        return AbstractC17472v.m57098f(strM57078c) ? m57075c() : strM57078c;
    }

    /* renamed from: b */
    public static String m57074b(Context context) {
        String strM57080e = AbstractC17467q.m57080e(context);
        return AbstractC17472v.m57098f(strM57080e) ? m57075c() : strM57080e;
    }

    /* renamed from: c */
    public static final String m57075c() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bArrM57039a = AbstractC17459i.m57039a(iCurrentTimeMillis);
        byte[] bArrM57039a2 = AbstractC17459i.m57039a(iNanoTime);
        byte[] bArrM57039a3 = AbstractC17459i.m57039a(iNextInt);
        byte[] bArrM57039a4 = AbstractC17459i.m57039a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrM57039a, 0, bArr, 0, 4);
        System.arraycopy(bArrM57039a2, 0, bArr, 4, 4);
        System.arraycopy(bArrM57039a3, 0, bArr, 8, 4);
        System.arraycopy(bArrM57039a4, 0, bArr, 12, 4);
        return AbstractC17453c.m57021i(bArr);
    }
}
