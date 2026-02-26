package nb0;

import dc0.AbstractC14009a;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: nb0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC19420c {
    /* renamed from: a */
    public static long m62239a() {
        return m62240b() + (System.currentTimeMillis() / 1000);
    }

    /* renamed from: b */
    public static long m62240b() {
        String strM49576b = AbstractC14009a.m49576b();
        if (!AbstractC23171c.m73458e(strM49576b)) {
            AbstractC14009a.m49583i("t_offset", "0");
            return 0L;
        }
        try {
            return Long.parseLong(strM49576b);
        } catch (NumberFormatException unused) {
            TBSdkLog.m61546d("mtopsdk.SDKUtils", "[getTimeOffset]parse t_offset failed");
            return 0L;
        }
    }
}
