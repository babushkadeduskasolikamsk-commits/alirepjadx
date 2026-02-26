package x80;

import com.yandex.pay.YPayResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import x80.AbstractC22943e;

/* renamed from: x80.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22939a {
    /* renamed from: a */
    public static final AbstractC19579b m72756a(YPayResult yPayResult) {
        Intrinsics.checkNotNullParameter(yPayResult, "<this>");
        if (yPayResult instanceof YPayResult.Success) {
            return AbstractC22943e.d.f67923e;
        }
        if (yPayResult instanceof YPayResult.Cancelled) {
            return AbstractC22943e.a.f67921e;
        }
        if (yPayResult instanceof YPayResult.Failure) {
            return AbstractC22943e.c.f67922e;
        }
        throw new NoWhenBranchMatchedException();
    }
}
