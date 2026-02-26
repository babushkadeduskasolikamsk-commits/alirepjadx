package p191el;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: el.a */
/* loaded from: classes4.dex */
public final class C14268a {

    /* renamed from: a */
    public static final C14268a f42108a = new C14268a();

    /* renamed from: b */
    public static final Map f42109b = new LinkedHashMap();

    /* renamed from: a */
    public final long m50351a(String credential, VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Long l11 = (Long) f42109b.get(m50353c(credential, channel));
        if (l11 != null) {
            return l11.longValue() - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: b */
    public final long m50352b(String credential, VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Long l11 = (Long) f42109b.get(m50353c(credential, channel));
        if (l11 != null) {
            return l11.longValue();
        }
        return 0L;
    }

    /* renamed from: c */
    public final String m50353c(String str, VerificationChannel verificationChannel) {
        return str + "@@@" + verificationChannel.name();
    }

    /* renamed from: d */
    public final boolean m50354d(String credential, VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        Intrinsics.checkNotNullParameter(channel, "channel");
        return System.currentTimeMillis() < m50352b(credential, channel);
    }

    /* renamed from: e */
    public final void m50355e(String credential, VerificationChannel channel, int i11) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        Intrinsics.checkNotNullParameter(channel, "channel");
        f42109b.put(m50353c(credential, channel), Long.valueOf(System.currentTimeMillis() + (i11 * 1000)));
    }
}
