package com.google.android.gms.measurement.internal;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.qc */
/* loaded from: classes5.dex */
public final class C10630qc extends AbstractC10647rd {

    /* renamed from: d */
    public final Map f32084d;

    /* renamed from: e */
    public final C10448f6 f32085e;

    /* renamed from: f */
    public final C10448f6 f32086f;

    /* renamed from: g */
    public final C10448f6 f32087g;

    /* renamed from: h */
    public final C10448f6 f32088h;

    /* renamed from: i */
    public final C10448f6 f32089i;

    /* renamed from: j */
    public final C10448f6 f32090j;

    public C10630qc(C10472ge c10472ge) {
        super(c10472ge);
        this.f32084d = new HashMap();
        C10496i6 c10496i6M36905x = this.f31753a.m36905x();
        Objects.requireNonNull(c10496i6M36905x);
        this.f32085e = new C10448f6(c10496i6M36905x, "last_delete_stale", 0L);
        C10496i6 c10496i6M36905x2 = this.f31753a.m36905x();
        Objects.requireNonNull(c10496i6M36905x2);
        this.f32086f = new C10448f6(c10496i6M36905x2, "last_delete_stale_batch", 0L);
        C10496i6 c10496i6M36905x3 = this.f31753a.m36905x();
        Objects.requireNonNull(c10496i6M36905x3);
        this.f32087g = new C10448f6(c10496i6M36905x3, "backoff", 0L);
        C10496i6 c10496i6M36905x4 = this.f31753a.m36905x();
        Objects.requireNonNull(c10496i6M36905x4);
        this.f32088h = new C10448f6(c10496i6M36905x4, "last_upload", 0L);
        C10496i6 c10496i6M36905x5 = this.f31753a.m36905x();
        Objects.requireNonNull(c10496i6M36905x5);
        this.f32089i = new C10448f6(c10496i6M36905x5, "last_upload_attempt", 0L);
        C10496i6 c10496i6M36905x6 = this.f31753a.m36905x();
        Objects.requireNonNull(c10496i6M36905x6);
        this.f32090j = new C10448f6(c10496i6M36905x6, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10647rd
    /* renamed from: l */
    public final boolean mo36860l() {
        return false;
    }

    /* renamed from: m */
    public final Pair m37465m(String str, C10546l8 c10546l8) {
        return c10546l8.m37203o(zzjj.AD_STORAGE) ? m37466n(str) : new Pair("", Boolean.FALSE);
    }

    /* renamed from: n */
    public final Pair m37466n(String str) throws Throwable {
        C10614pc c10614pc;
        AdvertisingIdClient.Info advertisingIdInfo;
        mo36698h();
        C10433e7 c10433e7 = this.f31753a;
        long jElapsedRealtime = c10433e7.mo36891e().elapsedRealtime();
        C10614pc c10614pc2 = (C10614pc) this.f32084d.get(str);
        if (c10614pc2 != null && jElapsedRealtime < c10614pc2.f32047c) {
            return new Pair(c10614pc2.f32045a, Boolean.valueOf(c10614pc2.f32046b));
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        long jM37138D = c10433e7.m36904w().m37138D(str, AbstractC10734x4.f32375b) + jElapsedRealtime;
        try {
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(c10433e7.mo36890d());
            } catch (PackageManager.NameNotFoundException unused) {
                advertisingIdInfo = null;
                if (c10614pc2 != null && jElapsedRealtime < c10614pc2.f32047c + this.f31753a.m36904w().m37138D(str, AbstractC10734x4.f32378c)) {
                    return new Pair(c10614pc2.f32045a, Boolean.valueOf(c10614pc2.f32046b));
                }
            }
        } catch (Exception e11) {
            this.f31753a.mo36887a().m37587v().m37557b("Unable to get advertising id", e11);
            c10614pc = new C10614pc("", false, jM37138D);
        }
        if (advertisingIdInfo == null) {
            return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String id2 = advertisingIdInfo.getId();
        c10614pc = id2 != null ? new C10614pc(id2, advertisingIdInfo.isLimitAdTrackingEnabled(), jM37138D) : new C10614pc("", advertisingIdInfo.isLimitAdTrackingEnabled(), jM37138D);
        this.f32084d.put(str, c10614pc);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(c10614pc.f32045a, Boolean.valueOf(c10614pc.f32046b));
    }

    /* renamed from: o */
    public final String m37467o(String str, boolean z11) throws NoSuchAlgorithmException {
        mo36698h();
        String str2 = z11 ? (String) m37466n(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestM37392C = C10616pe.m37392C();
        if (messageDigestM37392C == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestM37392C.digest(str2.getBytes())));
    }
}
