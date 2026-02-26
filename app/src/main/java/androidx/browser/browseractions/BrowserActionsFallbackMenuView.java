package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.p125uc.webview.export.extension.UCCore;
import p663v0.AbstractC22315a;

@RestrictTo
@Deprecated
/* loaded from: classes3.dex */
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* renamed from: a */
    public final int f2528a;

    /* renamed from: b */
    public final int f2529b;

    public BrowserActionsFallbackMenuView(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2528a = getResources().getDimensionPixelOffset(AbstractC22315a.f66364b);
        this.f2529b = getResources().getDimensionPixelOffset(AbstractC22315a.f66363a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f2528a * 2), this.f2529b), UCCore.VERIFY_POLICY_QUICK), i12);
    }
}
