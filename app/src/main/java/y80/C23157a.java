package y80;

import android.app.Activity;
import com.yandex.pay.InternalSessionDependencies;
import com.yandex.pay.base.core.models.config.BaseConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y80.a */
/* loaded from: classes4.dex */
public final class C23157a {

    /* renamed from: a */
    public final Activity f68701a;

    public C23157a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f68701a = activity;
    }

    /* renamed from: a */
    public final InternalSessionDependencies m73397a() {
        InternalSessionDependencies internalSessionDependencies = (InternalSessionDependencies) this.f68701a.getIntent().getParcelableExtra("bolt_internal_dependencies_extra_key");
        if (internalSessionDependencies != null) {
            return internalSessionDependencies;
        }
        throw new IllegalStateException("no data provided");
    }

    /* renamed from: b */
    public final BaseConfig m73398b() {
        BaseConfig baseConfig = (BaseConfig) this.f68701a.getIntent().getParcelableExtra("config_extra_key");
        if (baseConfig != null) {
            return baseConfig;
        }
        throw new IllegalStateException("no data provided");
    }
}
