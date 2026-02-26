package il;

import android.view.KeyEvent;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: il.c */
/* loaded from: classes4.dex */
public abstract class AbstractC15419c {
    /* renamed from: b */
    public static final void m53528b(FreshInput freshInput, final Function1 action) {
        Intrinsics.checkNotNullParameter(freshInput, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        freshInput.getEditText().setImeOptions(2);
        freshInput.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: il.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return AbstractC15419c.m53529c(action, textView, i11, keyEvent);
            }
        });
    }

    /* renamed from: c */
    public static final boolean m53529c(Function1 function1, TextView textView, int i11, KeyEvent keyEvent) {
        if (i11 != 2) {
            return false;
        }
        function1.invoke(keyEvent);
        return true;
    }
}
