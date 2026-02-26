package ib0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import mtopsdk.common.util.TBSdkLog;
import nb0.C19421d;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;

/* renamed from: ib0.c */
/* loaded from: classes6.dex */
public abstract class AbstractC15352c {

    /* renamed from: a */
    public static ConcurrentHashMap f45421a = new ConcurrentHashMap();

    /* renamed from: a */
    public static boolean m53402a(String str, long j11) {
        C15353d c15353d;
        boolean z11 = false;
        if (!AbstractC23171c.m73456c(str) && (c15353d = (C15353d) f45421a.get(str)) != null) {
            if (Math.abs(j11 - c15353d.f45423b) < c15353d.f45424c) {
                z11 = true;
            } else {
                f45421a.remove(str);
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                    TBSdkLog.m61559q("mtopsdk.ApiLockHelper", "[iSApiLocked]remove apiKey=" + str);
                }
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[iSApiLocked] isLocked=");
                sb2.append(z11);
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append(", currentTime=");
                sb3.append(j11);
                sb3.append(", lockEntity=");
                sb3.append(c15353d.toString());
                sb2.append((Object) sb3);
                TBSdkLog.m61559q("mtopsdk.ApiLockHelper", sb2.toString());
            }
        }
        return z11;
    }

    /* renamed from: b */
    public static void m53403b(String str, long j11, long j12) {
        String str2;
        long j13;
        if (AbstractC23171c.m73456c(str)) {
            return;
        }
        C15353d c15353d = (C15353d) f45421a.get(str);
        long jM62263n = j12 > 0 ? j12 / 1000 : C19421d.m62241o().m62263n(str);
        if (jM62263n <= 0) {
            jM62263n = C19421d.m62241o().m62259j();
            if (jM62263n <= 0) {
                jM62263n = 10;
            }
        }
        long j14 = jM62263n;
        if (c15353d == null) {
            str2 = str;
            j13 = j11;
            c15353d = new C15353d(str2, j13, j14);
        } else {
            str2 = str;
            j13 = j11;
            c15353d.f45423b = j13;
            c15353d.f45424c = j14;
        }
        f45421a.put(str2, c15353d);
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[lock]");
            StringBuilder sb3 = new StringBuilder(32);
            sb3.append(", currentTime=");
            sb3.append(j13);
            sb3.append(", lockEntity=");
            sb3.append(c15353d.toString());
            sb2.append((Object) sb3);
            TBSdkLog.m61559q("mtopsdk.ApiLockHelper", sb2.toString());
        }
    }
}
