package anet.channel.detect;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3018e;
import anet.channel.statist.MtuDetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.util.ALog;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.android.netutil.PingEntry;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import p009a5.AbstractC0115a;
import p544r5.AbstractC20664b;

/* renamed from: anet.channel.detect.b */
/* loaded from: classes.dex */
public class C3016b {

    /* renamed from: a */
    public static HashMap f10960a = new HashMap();

    /* renamed from: anet.channel.detect.b$a */
    public class a implements NetworkStatusHelper.InterfaceC3036b {

        /* renamed from: anet.channel.detect.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class RunnableC23518a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ NetworkStatusHelper.NetworkStatus f10962a;

            public RunnableC23518a(NetworkStatusHelper.NetworkStatus networkStatus) {
                this.f10962a = networkStatus;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    NetworkStatusHelper.NetworkStatus networkStatus = this.f10962a;
                    if (networkStatus != NetworkStatusHelper.NetworkStatus.NO && networkStatus != NetworkStatusHelper.NetworkStatus.NONE) {
                        C3016b.this.m14172b(NetworkStatusHelper.m14284i(networkStatus));
                    }
                } catch (Throwable th2) {
                    ALog.m14358d("anet.MTUDetector", "MTU detecet fail.", null, th2, new Object[0]);
                }
            }
        }

        public a() {
        }

        @Override // anet.channel.status.NetworkStatusHelper.InterfaceC3036b
        /* renamed from: d */
        public void mo14090d(NetworkStatusHelper.NetworkStatus networkStatus) {
            AbstractC20664b.m66108d(new RunnableC23518a(networkStatus));
        }
    }

    /* renamed from: b */
    public final void m14172b(String str) throws ExecutionException, InterruptedException, SpdyErrorException, UnsatisfiedLinkError {
        PingResponse pingResponse;
        if (!AbstractC3009b.m14110k()) {
            ALog.m14359e("anet.MTUDetector", "network detect closed.", null, new Object[0]);
            return;
        }
        ALog.m14360f("anet.MTUDetector", "mtuDetectTask start", null, new Object[0]);
        SpdyAgent.getInstance(AbstractC3018e.m14179c(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l11 = (Long) f10960a.get(str);
        if (l11 == null || jCurrentTimeMillis >= l11.longValue()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(AbstractC3018e.m14179c());
            long j11 = defaultSharedPreferences.getLong("sp_mtu_" + str, 0L);
            if (jCurrentTimeMillis < j11) {
                f10960a.put(str, Long.valueOf(j11));
                ALog.m14360f("anet.MTUDetector", "mtuDetectTask in period of validity", null, new Object[0]);
                return;
            }
            List listMo14325f = AbstractC3052h.m14339a().mo14325f("guide-acs.m.taobao.com");
            String ip2 = (listMo14325f == null || listMo14325f.isEmpty()) ? null : ((InterfaceC3046b) listMo14325f.get(0)).getIp();
            if (TextUtils.isEmpty(ip2)) {
                return;
            }
            Future<PingResponse> futureLaunch = new PingTask(ip2, 1000, 3, 0, 0).launch();
            Future<PingResponse> futureLaunch2 = new PingTask(ip2, 1000, 3, 1172, 0).launch();
            Future<PingResponse> futureLaunch3 = new PingTask(ip2, 1000, 3, 1272, 0).launch();
            Future<PingResponse> futureLaunch4 = new PingTask(ip2, 1000, 3, 1372, 0).launch();
            Future<PingResponse> futureLaunch5 = new PingTask(ip2, 1000, 3, 1432, 0).launch();
            try {
                pingResponse = futureLaunch.get();
            } catch (Exception unused) {
                pingResponse = null;
            }
            if (pingResponse == null) {
                return;
            }
            if (pingResponse.getSuccessCnt() < 2) {
                ALog.m14359e("anet.MTUDetector", "MTU detect preTask error", null, "errCode", Integer.valueOf(pingResponse.getErrcode()), "successCount", Integer.valueOf(pingResponse.getSuccessCnt()));
                return;
            }
            m14174d(1200, futureLaunch2);
            m14174d(SecExceptionCode.SEC_ERROR_MALDETECT, futureLaunch3);
            m14174d(SecExceptionCode.SEC_ERROR_SECURITYBODY, futureLaunch4);
            m14174d(1460, futureLaunch5);
            long j12 = jCurrentTimeMillis + 432000000;
            f10960a.put(str, Long.valueOf(j12));
            defaultSharedPreferences.edit().putLong("sp_mtu_" + str, j12).apply();
        }
    }

    /* renamed from: c */
    public void m14173c() {
        NetworkStatusHelper.m14276a(new a());
    }

    /* renamed from: d */
    public final void m14174d(int i11, Future future) {
        PingResponse pingResponse;
        try {
            pingResponse = (PingResponse) future.get();
        } catch (Exception unused) {
            pingResponse = null;
        }
        if (pingResponse == null) {
            return;
        }
        int successCnt = pingResponse.getSuccessCnt();
        int i12 = 3 - successCnt;
        StringBuilder sb2 = new StringBuilder();
        PingEntry[] results = pingResponse.getResults();
        int length = results.length;
        for (int i13 = 0; i13 < length; i13++) {
            sb2.append(results[i13].rtt);
            if (i13 != length - 1) {
                sb2.append(",");
            }
        }
        ALog.m14360f("anet.MTUDetector", "MTU detect result", null, "mtu", Integer.valueOf(i11), "successCount", Integer.valueOf(successCnt), "timeoutCount", Integer.valueOf(i12));
        MtuDetectStat mtuDetectStat = new MtuDetectStat();
        mtuDetectStat.mtu = i11;
        mtuDetectStat.pingSuccessCount = successCnt;
        mtuDetectStat.pingTimeoutCount = i12;
        mtuDetectStat.rtt = sb2.toString();
        mtuDetectStat.errCode = pingResponse.getErrcode();
        AbstractC0115a.m388b().mo392c(mtuDetectStat);
    }
}
