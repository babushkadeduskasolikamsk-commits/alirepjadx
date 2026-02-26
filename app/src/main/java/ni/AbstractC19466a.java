package ni;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: ni.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19466a extends AbstractC17618a {

    /* renamed from: a */
    public Function0 f57075a;

    /* renamed from: b */
    public Function0 f57076b;

    @Override // p350k0.AbstractC17618a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, C19467b input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        this.f57075a = input.m62410d();
        this.f57076b = input.m62409c();
        return mo62403e().mo1228a(context, input.m62408b());
    }

    /* renamed from: e */
    public abstract AbstractC17618a mo62403e();

    /* renamed from: f */
    public abstract Function1 mo62404f();

    @Override // p350k0.AbstractC17618a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC17618a.a mo57479b(Context context, C19467b input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        AbstractC17618a.a aVarMo57479b = mo62403e().mo57479b(context, input.m62408b());
        if (aVarMo57479b != null) {
            return new AbstractC17618a.a(new C19467b(aVarMo57479b.m57480a(), input.m62410d(), input.m62409c(), mo62404f()));
        }
        return null;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C19467b mo1229c(int i11, Intent intent) {
        return new C19467b(mo62403e().mo1229c(i11, intent), this.f57075a, this.f57076b, mo62404f());
    }
}
