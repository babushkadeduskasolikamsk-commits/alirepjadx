package p649uj;

import android.view.KeyEvent;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uj.d */
/* loaded from: classes4.dex */
public abstract class AbstractC22252d {
    /* renamed from: b */
    public static final void m70893b(SlidingHintAerInput slidingHintAerInput, final Function1 action) {
        Intrinsics.checkNotNullParameter(slidingHintAerInput, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        slidingHintAerInput.getEditText().setImeOptions(2);
        slidingHintAerInput.m22610o(2, new Function2() { // from class: uj.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AbstractC22252d.m70894c(action, (TextView) obj, (KeyEvent) obj2));
            }
        });
    }

    /* renamed from: c */
    public static final boolean m70894c(Function1 function1, TextView textView, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(textView, "<unused var>");
        function1.invoke(keyEvent);
        return true;
    }
}
