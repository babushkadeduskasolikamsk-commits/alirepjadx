package p394ll;

import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.login.utils.OnBoardingQueue;
import kotlin.jvm.internal.Intrinsics;
import s30.C21415i;

/* renamed from: ll.c */
/* loaded from: classes4.dex */
public abstract class AbstractC18945c {
    /* renamed from: a */
    public static final void m60850a() {
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new OnBoardingQueue("FinishOnBoardingQueue"), null, 2, null);
    }

    /* renamed from: b */
    public static final void m60851b() {
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new OnBoardingQueue("StartOnBoardingQueue"), null, 2, null);
    }
}
