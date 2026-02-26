package o80;

import android.content.Context;
import android.content.Intent;
import com.yandex.pay.C13781r;
import com.yandex.pay.YPayResult;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;

/* renamed from: o80.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19602a {

    /* renamed from: a */
    public static final a f57520a = new a(null);

    /* renamed from: o80.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final YPayResult m62608a(int i11, Intent intent, Function1 processPersonalizationTokenCallback) {
            Intrinsics.checkNotNullParameter(processPersonalizationTokenCallback, "processPersonalizationTokenCallback");
            return i11 != 0 ? i11 != 1 ? new YPayResult.Failure("invalid result code", null) : m62609b(intent, processPersonalizationTokenCallback) : YPayResult.Cancelled.f40139a;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.yandex.pay.YPayResult m62609b(android.content.Intent r3, kotlin.jvm.functions.Function1 r4) {
            /*
                r2 = this;
                r0 = 0
                if (r3 == 0) goto L12
                java.lang.String r1 = "user_token"
                android.os.Parcelable r1 = r3.getParcelableExtra(r1)     // Catch: java.lang.Throwable -> L33
                com.yandex.pay.core.models.ShortPersonalizationToken r1 = (com.yandex.pay.core.models.ShortPersonalizationToken) r1     // Catch: java.lang.Throwable -> L33
                if (r1 == 0) goto L12
                java.lang.String r1 = r1.getValue()     // Catch: java.lang.Throwable -> L33
                goto L13
            L12:
                r1 = r0
            L13:
                if (r1 == 0) goto L1c
                com.yandex.pay.core.models.ShortPersonalizationToken r1 = com.yandex.pay.core.models.ShortPersonalizationToken.m47979a(r1)     // Catch: java.lang.Throwable -> L33
                r4.invoke(r1)     // Catch: java.lang.Throwable -> L33
            L1c:
                if (r3 == 0) goto L27
                java.lang.String r4 = "result_key"
                android.os.Parcelable r3 = r3.getParcelableExtra(r4)     // Catch: java.lang.Throwable -> L33
                com.yandex.pay.YPayResult r3 = (com.yandex.pay.YPayResult) r3     // Catch: java.lang.Throwable -> L33
                goto L28
            L27:
                r3 = r0
            L28:
                if (r3 == 0) goto L2b
                return r3
            L2b:
                java.lang.String r3 = "Required value was null."
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L33
                r4.<init>(r3)     // Catch: java.lang.Throwable -> L33
                throw r4     // Catch: java.lang.Throwable -> L33
            L33:
                com.yandex.pay.YPayResult$Failure r3 = new com.yandex.pay.YPayResult$Failure
                java.lang.String r4 = "invalid intent parsing"
                r3.<init>(r4, r0)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: o80.AbstractC19602a.a.m62609b(android.content.Intent, kotlin.jvm.functions.Function1):com.yandex.pay.YPayResult");
        }

        public a() {
        }
    }

    /* renamed from: a */
    public abstract Intent mo62606a(Context context, C13781r c13781r);

    /* renamed from: b */
    public abstract AbstractC19579b mo62607b();
}
