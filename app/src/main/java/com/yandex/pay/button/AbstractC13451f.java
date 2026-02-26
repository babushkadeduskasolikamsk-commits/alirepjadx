package com.yandex.pay.button;

import com.yandex.pay.PaymentMethodType;
import com.yandex.pay.wigets.button.YPayButtonState;
import com.yandex.pay.wigets.button.models.ContentWidthLevel;
import com.yandex.pay.wigets.button.properties.YPayButtonColorScheme;
import e90.AbstractC14194a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import o70.AbstractC19585b;
import z80.AbstractC23373f;

/* renamed from: com.yandex.pay.button.f */
/* loaded from: classes4.dex */
public abstract class AbstractC13451f {

    /* renamed from: com.yandex.pay.button.f$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40159a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f40160b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f40161c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f40162d;

        static {
            int[] iArr = new int[YPayButtonColorScheme.values().length];
            try {
                iArr[YPayButtonColorScheme.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[YPayButtonColorScheme.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[YPayButtonColorScheme.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40159a = iArr;
            int[] iArr2 = new int[ContentWidthLevel.values().length];
            try {
                iArr2[ContentWidthLevel.MIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ContentWidthLevel.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ContentWidthLevel.MAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f40160b = iArr2;
            int[] iArr3 = new int[YPayButtonState.ContentState.values().length];
            try {
                iArr3[YPayButtonState.ContentState.CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[YPayButtonState.ContentState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[YPayButtonState.ContentState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f40161c = iArr3;
            int[] iArr4 = new int[PaymentMethodType.values().length];
            try {
                iArr4[PaymentMethodType.CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[PaymentMethodType.SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            f40162d = iArr4;
        }
    }

    /* renamed from: a */
    public static final Integer m47963a(ContentWidthLevel contentWidthLevel) {
        Intrinsics.checkNotNullParameter(contentWidthLevel, "<this>");
        int i11 = a.f40160b[contentWidthLevel.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2) {
            return Integer.valueOf(AbstractC23373f.f69627e);
        }
        if (i11 == 3) {
            return Integer.valueOf(AbstractC19585b.f57498f);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public static final Integer m47964b(ContentWidthLevel contentWidthLevel) {
        Intrinsics.checkNotNullParameter(contentWidthLevel, "<this>");
        int i11 = a.f40160b[contentWidthLevel.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2) {
            return Integer.valueOf(AbstractC19585b.f57505m);
        }
        if (i11 == 3) {
            return Integer.valueOf(AbstractC19585b.f57504l);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public static final Integer m47965c(ContentWidthLevel contentWidthLevel) {
        Intrinsics.checkNotNullParameter(contentWidthLevel, "<this>");
        int i11 = a.f40160b[contentWidthLevel.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2) {
            return Integer.valueOf(AbstractC23373f.f69623a);
        }
        if (i11 == 3) {
            return Integer.valueOf(AbstractC23373f.f69623a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d */
    public static final Integer m47966d(ContentWidthLevel contentWidthLevel) {
        Intrinsics.checkNotNullParameter(contentWidthLevel, "<this>");
        int i11 = a.f40160b[contentWidthLevel.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2) {
            return Integer.valueOf(AbstractC19585b.f57505m);
        }
        if (i11 == 3) {
            return Integer.valueOf(AbstractC19585b.f57504l);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: e */
    public static final Integer m47967e(ContentWidthLevel contentWidthLevel) {
        Intrinsics.checkNotNullParameter(contentWidthLevel, "<this>");
        int i11 = a.f40160b[contentWidthLevel.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2) {
            return Integer.valueOf(AbstractC23373f.f69626d);
        }
        if (i11 == 3) {
            return Integer.valueOf(AbstractC23373f.f69626d);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: f */
    public static final Integer m47968f(ContentWidthLevel contentWidthLevel) {
        Intrinsics.checkNotNullParameter(contentWidthLevel, "<this>");
        int i11 = a.f40160b[contentWidthLevel.ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2) {
            return Integer.valueOf(AbstractC19585b.f57505m);
        }
        if (i11 == 3) {
            return Integer.valueOf(AbstractC19585b.f57504l);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: g */
    public static final String m47969g(String toYPayButtonCashBack) {
        Intrinsics.checkNotNullParameter(toYPayButtonCashBack, "$this$toYPayButtonCashBack");
        return AbstractC14194a.m50206a(toYPayButtonCashBack);
    }
}
