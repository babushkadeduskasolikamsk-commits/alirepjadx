package w80;

import android.content.Intent;
import c70.C3623b;
import com.yandex.pay.InternalSessionDependencies;
import com.yandex.pay.PaymentData;
import com.yandex.pay.PaymentSessionKey;
import com.yandex.pay.base.core.models.config.BaseConfig;
import f70.C14451a;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w80.a */
/* loaded from: classes4.dex */
public final class C22709a {

    /* renamed from: a */
    public final PaymentSessionKey f67475a;

    /* renamed from: b */
    public final BaseConfig f67476b;

    /* renamed from: c */
    public final C14451a f67477c;

    public C22709a(PaymentSessionKey sessionKey, BaseConfig config, C14451a sessionId) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f67475a = sessionKey;
        this.f67476b = config;
        this.f67477c = sessionId;
    }

    /* renamed from: a */
    public final Intent m72309a(PaymentData paymentData, Set requiredFeatureFlags) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(requiredFeatureFlags, "requiredFeatureFlags");
        Intent intent = new Intent();
        intent.setFlags(intent.getFlags() | 603979776);
        intent.putExtra("session_key_extra_key", this.f67475a);
        intent.putExtra("config_extra_key", this.f67476b);
        intent.putExtra("bolt_internal_dependencies_extra_key", new InternalSessionDependencies(this.f67477c.m50879a()));
        intent.putExtra("payment_data_extra_key", paymentData);
        intent.putExtra("required_feature_flags", C3623b.f12445b.m15774b(requiredFeatureFlags));
        return intent;
    }
}
