package o80;

import android.content.Context;
import com.yandex.pay.C13781r;
import com.yandex.pay.PaymentData;
import com.yandex.pay.data.redirection.models.RedirectionStrategy;
import f80.C14454a;
import f80.C14455b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p80.C20105b;
import r80.C20691b;
import t80.C21807a;
import v80.C22437b;

/* renamed from: o80.d */
/* loaded from: classes4.dex */
public final class C19605d {

    /* renamed from: a */
    public final Context f57524a;

    /* renamed from: b */
    public final C14455b f57525b;

    /* renamed from: o80.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57526a;

        static {
            int[] iArr = new int[RedirectionStrategy.values().length];
            try {
                iArr[RedirectionStrategy.NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RedirectionStrategy.f40967AM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RedirectionStrategy.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57526a = iArr;
        }
    }

    public C19605d(Context context, C14455b c14455b) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f57524a = context;
        this.f57525b = c14455b;
    }

    /* renamed from: d */
    public static final C22437b m62612d(C19605d this$0, C14455b config) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(config, "$config");
        return new C22437b(this$0.f57524a, config.m50892c());
    }

    /* renamed from: e */
    public static final C22437b m62613e(Lazy lazy) {
        return (C22437b) lazy.getValue();
    }

    /* renamed from: f */
    public static final C20105b m62614f(C19605d this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return new C20105b(this$0.f57524a);
    }

    /* renamed from: g */
    public static final C20105b m62615g(Lazy lazy) {
        return (C20105b) lazy.getValue();
    }

    /* renamed from: c */
    public final AbstractC19602a m62616c(C13781r input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (!(input.m49001a() instanceof PaymentData.PaymentUrlFlowData)) {
            return new C21807a();
        }
        final C14455b c14455b = this.f57525b;
        if (c14455b != null) {
            Lazy lazy = LazyKt.lazy(new Function0() { // from class: o80.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C19605d.m62612d(this.f57521a, c14455b);
                }
            });
            Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: o80.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C19605d.m62614f(this.f57523a);
                }
            });
            int i11 = 0;
            for (Object obj : c14455b.m50891b()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                C14454a c14454a = (C14454a) obj;
                int i13 = a.f57526a[c14454a.m50889e().ordinal()];
                if (i13 == 1) {
                    AbstractC19602a abstractC19602aM71617b = m62613e(lazy).m71617b(i11, c14454a);
                    if (abstractC19602aM71617b != null) {
                        return abstractC19602aM71617b;
                    }
                } else if (i13 == 2) {
                    AbstractC19602a abstractC19602aM64475b = m62615g(lazy2).m64475b(i11, c14454a);
                    if (abstractC19602aM64475b != null) {
                        return abstractC19602aM64475b;
                    }
                } else if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i11 = i12;
            }
        }
        C14455b c14455b2 = this.f57525b;
        if (c14455b2 != null ? Intrinsics.areEqual(c14455b2.m50890a(), Boolean.FALSE) : false) {
            return new C21807a();
        }
        AbstractC19602a abstractC19602aM66192e = new C20691b(this.f57524a).m66192e();
        return abstractC19602aM66192e == null ? new C21807a() : abstractC19602aM66192e;
    }
}
