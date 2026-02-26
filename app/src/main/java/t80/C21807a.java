package t80;

import android.content.Context;
import android.content.Intent;
import com.yandex.pay.C13781r;
import com.yandex.pay.internal.strategy.error.presentation.ErrorResultActivity;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import o80.AbstractC19602a;
import x80.AbstractC22945g;

/* renamed from: t80.a */
/* loaded from: classes4.dex */
public final class C21807a extends AbstractC19602a {
    @Override // o80.AbstractC19602a
    /* renamed from: a */
    public Intent mo62606a(Context context, C13781r yPayContractParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(yPayContractParams, "yPayContractParams");
        return new Intent(context, (Class<?>) ErrorResultActivity.class);
    }

    @Override // o80.AbstractC19602a
    /* renamed from: b */
    public AbstractC19579b mo62607b() {
        return new AbstractC22945g.d("com.yandex.pay");
    }
}
