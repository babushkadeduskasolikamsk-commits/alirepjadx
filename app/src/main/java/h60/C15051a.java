package h60;

import android.util.Log;
import com.p130vk.api.sdk.utils.log.Logger;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h60.a */
/* loaded from: classes3.dex */
public class C15051a implements Logger {

    /* renamed from: a */
    public Lazy f44569a;

    /* renamed from: b */
    public final String f44570b;

    /* renamed from: h60.a$a */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44571a;

        static {
            int[] iArr = new int[Logger.LogLevel.values().length];
            iArr[Logger.LogLevel.NONE.ordinal()] = 1;
            iArr[Logger.LogLevel.VERBOSE.ordinal()] = 2;
            iArr[Logger.LogLevel.DEBUG.ordinal()] = 3;
            iArr[Logger.LogLevel.WARNING.ordinal()] = 4;
            iArr[Logger.LogLevel.ERROR.ordinal()] = 5;
            f44571a = iArr;
        }
    }

    public C15051a(Lazy logLevel, String tag) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f44569a = logLevel;
        this.f44570b = tag;
    }

    @Override // com.p130vk.api.sdk.utils.log.Logger
    /* renamed from: a */
    public void mo47795a(Logger.LogLevel level, String str, Throwable th2) {
        Intrinsics.checkNotNullParameter(level, "level");
        if (m52597b(level)) {
            return;
        }
        int i11 = a.f44571a[level.ordinal()];
        if (i11 == 2) {
            m52598c();
            return;
        }
        if (i11 == 3) {
            m52598c();
        } else if (i11 == 4) {
            m52598c();
        } else {
            if (i11 != 5) {
                return;
            }
            Log.e(m52598c(), str, th2);
        }
    }

    /* renamed from: b */
    public final boolean m52597b(Logger.LogLevel logLevel) {
        return ((Logger.LogLevel) getLogLevel().getValue()).ordinal() > logLevel.ordinal();
    }

    /* renamed from: c */
    public String m52598c() {
        return this.f44570b;
    }

    @Override // com.p130vk.api.sdk.utils.log.Logger
    public Lazy getLogLevel() {
        return this.f44569a;
    }
}
