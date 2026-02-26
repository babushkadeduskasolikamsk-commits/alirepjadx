package y80;

import android.app.Activity;
import com.yandex.pay.PaymentSessionKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y80.b */
/* loaded from: classes4.dex */
public final class C23158b {

    /* renamed from: a */
    public final Activity f68702a;

    public C23158b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f68702a = activity;
    }

    /* renamed from: a */
    public final PaymentSessionKey m73399a() {
        PaymentSessionKey paymentSessionKey = (PaymentSessionKey) this.f68702a.getIntent().getParcelableExtra("session_key_extra_key");
        if (paymentSessionKey != null) {
            return paymentSessionKey;
        }
        throw new IllegalStateException("no data provided");
    }
}
