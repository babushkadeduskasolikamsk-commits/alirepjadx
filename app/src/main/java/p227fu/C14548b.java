package p227fu;

import android.media.AudioRecord;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: fu.b */
/* loaded from: classes4.dex */
public final class C14548b {

    /* renamed from: l */
    public static final a f42937l = new a(null);

    /* renamed from: c */
    public AudioRecord f42940c;

    /* renamed from: e */
    public volatile long f42942e;

    /* renamed from: f */
    public volatile long f42943f;

    /* renamed from: h */
    public int f42945h;

    /* renamed from: i */
    public Thread f42946i;

    /* renamed from: k */
    public double f42948k;

    /* renamed from: a */
    public final String f42938a = "NoiseRecorder";

    /* renamed from: b */
    public final int f42939b = AudioRecord.getMinBufferSize(44100, 16, 2);

    /* renamed from: d */
    public volatile AtomicLong f42941d = new AtomicLong(0);

    /* renamed from: g */
    public final short[] f42944g = new short[441];

    /* renamed from: j */
    public final Object f42947j = new Object();

    /* renamed from: fu.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: f */
    public static final Unit m51103f(C14548b c14548b) {
        while (System.currentTimeMillis() - c14548b.f42941d.get() < 5000) {
            try {
                c14548b.m51105c();
            } catch (Throwable th2) {
                c14548b.m51108g();
                throw th2;
            }
        }
        c14548b.m51108g();
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final double m51104b() {
        double d11;
        AudioRecord audioRecord = this.f42940c;
        if (audioRecord == null || audioRecord.getRecordingState() != 3) {
            m51107e();
            return this.f42948k;
        }
        this.f42941d.set(System.currentTimeMillis());
        synchronized (this.f42947j) {
            d11 = this.f42942e / this.f42943f;
            this.f42942e = 0L;
            this.f42943f = 0L;
            Unit unit = Unit.INSTANCE;
        }
        double dLog10 = 20 * Math.log10((d11 / 51805.5336d) / 2.0E-5d);
        if (dLog10 <= 0.0d) {
            return this.f42948k;
        }
        this.f42948k = dLog10;
        return dLog10;
    }

    /* renamed from: c */
    public final void m51105c() {
        int i11;
        AudioRecord audioRecord = this.f42940c;
        if (audioRecord != null) {
            short[] sArr = this.f42944g;
            i11 = audioRecord.read(sArr, 0, sArr.length);
        } else {
            i11 = 0;
        }
        if (i11 == -3 || i11 == -2) {
            return;
        }
        if (this.f42945h == 0 && i11 == 0) {
            return;
        }
        this.f42945h = i11;
        long jAbs = 0;
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f42944g[i12] > 0) {
                jAbs += Math.abs((int) r6);
                j11++;
            }
        }
        synchronized (this.f42947j) {
            this.f42942e += jAbs;
            this.f42943f += j11;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: d */
    public final void m51106d() {
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioRecord audioRecord = this.f42940c;
            if (audioRecord != null) {
                audioRecord.release();
            }
            this.f42940c = null;
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* renamed from: e */
    public final void m51107e() {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioRecord audioRecord = this.f42940c;
            if (audioRecord == null || audioRecord.getState() != 1) {
                AudioRecord audioRecord2 = new AudioRecord(1, 44100, 16, 2, this.f42939b);
                audioRecord2.startRecording();
                this.f42940c = audioRecord2;
            } else {
                AudioRecord audioRecord3 = this.f42940c;
                if (audioRecord3 != null) {
                    audioRecord3.startRecording();
                }
            }
            this.f42941d.set(System.currentTimeMillis());
            Thread thread = this.f42946i;
            if (thread == null || !thread.isAlive()) {
                this.f42946i = ThreadsKt.thread$default(true, false, null, null, 0, new Function0() { // from class: fu.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C14548b.m51103f(this.f42936a);
                    }
                }, 30, null);
            }
            objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            m51108g();
        }
    }

    /* renamed from: g */
    public final void m51108g() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioRecord audioRecord = this.f42940c;
            if (audioRecord != null) {
                audioRecord.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m74317constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
