package ru.mail.libverify.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bg0.C3395p;
import com.adjust.sdk.Constants;
import com.alibaba.wireless.security.SecExceptionCode;
import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import nf0.C19459b;
import pf0.AbstractC20178c;
import pf0.C20181f;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.api.common.Status;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.api.d0 */
/* loaded from: classes6.dex */
public final class C21056d0 implements Gsonable {

    /* renamed from: a */
    public transient VerificationApi.VerificationState f62471a;

    /* renamed from: b */
    public transient int f62472b;

    /* renamed from: c */
    public transient long f62473c;

    @Nullable
    String[] callFragmentTemplate;

    @NonNull
    final Set<String> callInNumbers;

    /* renamed from: d */
    public transient AbstractC20178c f62474d;
    private final Map<String, String> defaultSmsCodeTemplates;

    /* renamed from: e */
    public transient AbstractC20178c f62475e;

    /* renamed from: id */
    final String f62476id;

    @NonNull
    final ArrayList<C19459b> mobileIdRoutes;

    @Nullable
    private C21151o prevVerifyApiResponse;

    @NonNull
    final Set<String> rawSmsTexts;
    VerificationApi.FailReason reason;

    @Nullable
    String smsCode;
    VerificationApi.VerificationSource smsCodeSource;

    @Nullable
    final String srcApplication;
    final long startTimeStamp;
    VerificationApi.VerificationState state;
    final String userId;

    @Nullable
    final String userProvidedPhoneNumber;
    final String verificationService;
    private boolean verifiedOnce;

    @Nullable
    private C21151o verifyApiResponse;
    private C20181f verifyRouteCommand;

    @Nullable
    final C3395p verifySessionSettings;

    @Nullable
    Long waitForRoutesTimestamp;

    private C21056d0() {
        this.f62472b = 1;
        this.f62473c = 0L;
        this.prevVerifyApiResponse = null;
        this.rawSmsTexts = new HashSet();
        this.smsCodeSource = VerificationApi.VerificationSource.UNKNOWN;
        this.state = VerificationApi.VerificationState.INITIAL;
        this.reason = VerificationApi.FailReason.OK;
        this.srcApplication = null;
        this.verificationService = null;
        this.defaultSmsCodeTemplates = null;
        this.userProvidedPhoneNumber = null;
        this.userId = null;
        this.f62476id = null;
        this.startTimeStamp = 0L;
        this.f62473c = 0L;
        this.verifySessionSettings = null;
        this.verifyRouteCommand = null;
        this.f62474d = null;
        this.f62475e = null;
        this.mobileIdRoutes = new ArrayList<>();
        this.callInNumbers = new HashSet();
    }

    /* renamed from: a */
    public final String m67462a(String str) {
        Map<String, String> map = this.defaultSmsCodeTemplates;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final void m67463b(C20181f c20181f) {
        this.verifyRouteCommand = c20181f;
    }

    /* renamed from: c */
    public final void m67464c(VerificationApi.VerificationState verificationState, VerificationApi.FailReason failReason, long j11) {
        if (this.f62471a != verificationState) {
            this.f62472b = 0;
            this.f62473c = 0L;
        } else if (this.state == VerificationApi.VerificationState.SUSPENDED) {
            int i11 = this.f62472b;
            if (i11 == 0) {
                this.f62473c = j11;
            }
            this.f62472b = i11 + 1;
        }
        VerificationApi.VerificationState verificationState2 = this.state;
        this.f62471a = verificationState2;
        this.state = verificationState;
        this.reason = failReason;
        AbstractC15131a.m52863l("SessionData", "Change session = %s state %s->%s (count %d) reason %s", this.f62476id, verificationState2, verificationState, Integer.valueOf(this.f62472b), failReason);
    }

    /* renamed from: d */
    public final void m67465d(C21151o c21151o) {
        if (c21151o == null) {
            C21151o c21151o2 = this.verifyApiResponse;
            if (c21151o2 != null) {
                this.prevVerifyApiResponse = c21151o2;
            }
        } else {
            this.prevVerifyApiResponse = null;
        }
        if (!this.verifiedOnce && c21151o != null) {
            C3395p c3395p = this.verifySessionSettings;
            boolean z11 = true;
            if (c3395p == null || c3395p.m15229i()) {
                this.verifiedOnce = true;
            } else {
                if (c21151o.mo49643j() != Status.OK && c21151o.mo49643j() != Status.VERIFIED) {
                    z11 = false;
                }
                this.verifiedOnce = z11;
            }
        }
        this.verifyApiResponse = c21151o;
    }

    /* renamed from: e */
    public final boolean m67466e() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTimeStamp;
        AbstractC15131a.m52863l("SessionData", "Trace time from start = %d, state = %s, hasResponse = %s", Long.valueOf(jCurrentTimeMillis), this.state, Boolean.valueOf(this.verifyApiResponse != null));
        if (jCurrentTimeMillis < 0) {
            return false;
        }
        if (this.state == VerificationApi.VerificationState.SUSPENDED) {
            if (this.verifyApiResponse == null && jCurrentTimeMillis > m67469h()) {
                return false;
            }
            if (this.verifyApiResponse != null && jCurrentTimeMillis > 3600000) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final boolean m67467f(long j11) {
        if (this.state == VerificationApi.VerificationState.SUSPENDED) {
            long j12 = this.f62473c;
            if (j12 != 0 && j11 - j12 > 3600000) {
                AbstractC15131a.m52861j("SessionData", "Attempt request time expired");
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m67468g() {
        VerificationApi.VerificationState verificationState = this.state;
        if (verificationState != VerificationApi.VerificationState.FINAL && verificationState != VerificationApi.VerificationState.SUCCEEDED) {
            return verificationState == VerificationApi.VerificationState.FAILED;
        }
        C21151o c21151o = this.verifyApiResponse;
        return (c21151o == null || TextUtils.isEmpty(c21151o.m68010C())) ? false : true;
    }

    /* renamed from: h */
    public final int m67469h() {
        if (this.verifiedOnce) {
            return Constants.THIRTY_MINUTES;
        }
        return 45000;
    }

    /* renamed from: i */
    public final C21151o m67470i() {
        return this.prevVerifyApiResponse;
    }

    /* renamed from: j */
    public final C21151o m67471j() {
        return this.verifyApiResponse;
    }

    /* renamed from: k */
    public final long m67472k() {
        if (this.state == VerificationApi.VerificationState.SUSPENDED) {
            return Math.min(this.f62472b * 1000, SecExceptionCode.SEC_ERROR_ORANGE);
        }
        return 0L;
    }

    /* renamed from: l */
    public final C20181f m67473l() {
        C20181f c20181f = this.verifyRouteCommand;
        return c20181f == null ? C20181f.m64648a() : c20181f;
    }

    /* renamed from: m */
    public final boolean m67474m() {
        return this.verifiedOnce;
    }

    public C21056d0(String str, C20181f c20181f, @Nullable String str2, String str3, String str4, Map<String, String> map, @Nullable String str5, @Nullable C3395p c3395p) {
        this.f62472b = 1;
        this.f62473c = 0L;
        this.prevVerifyApiResponse = null;
        this.rawSmsTexts = new HashSet();
        this.smsCodeSource = VerificationApi.VerificationSource.UNKNOWN;
        this.state = VerificationApi.VerificationState.INITIAL;
        this.reason = VerificationApi.FailReason.OK;
        this.verificationService = str;
        this.userProvidedPhoneNumber = str2;
        this.srcApplication = str5;
        this.userId = str3;
        this.f62476id = str4;
        this.startTimeStamp = System.currentTimeMillis();
        this.defaultSmsCodeTemplates = map;
        this.verifyRouteCommand = c20181f;
        this.verifySessionSettings = c3395p;
        this.mobileIdRoutes = new ArrayList<>();
        this.callInNumbers = new HashSet();
    }
}
