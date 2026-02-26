package com.aliexpress.aer.core.utils.summer;

import android.os.Build;
import android.os.Bundle;
import com.alibaba.felin.core.popup.IcsListPopupWindow;
import com.aliexpress.framework.module.adapter.OverflowAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p563rq.AbstractC20862g;
import p564rr.AbstractC20866c;
import summer.android.SummerActivity;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H$¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/core/utils/summer/BaseSummerOverFlowActivity;", "Lsummer/android/SummerActivity;", "<init>", "()V", "", "h2", "Lcom/aliexpress/framework/module/adapter/OverflowAdapter$OverflowType;", "i2", "()Lcom/aliexpress/framework/module/adapter/OverflowAdapter$OverflowType;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/alibaba/felin/core/popup/IcsListPopupWindow;", "F", "Lcom/alibaba/felin/core/popup/IcsListPopupWindow;", "getOverflowPopupWindow", "()Lcom/alibaba/felin/core/popup/IcsListPopupWindow;", "setOverflowPopupWindow", "(Lcom/alibaba/felin/core/popup/IcsListPopupWindow;)V", "overflowPopupWindow", "Lcom/aliexpress/framework/module/adapter/OverflowAdapter;", "G", "Lcom/aliexpress/framework/module/adapter/OverflowAdapter;", "getOverflowAdapter", "()Lcom/aliexpress/framework/module/adapter/OverflowAdapter;", "setOverflowAdapter", "(Lcom/aliexpress/framework/module/adapter/OverflowAdapter;)V", "overflowAdapter", "core-utils_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseSummerOverFlowActivity extends SummerActivity {

    /* renamed from: F, reason: from kotlin metadata */
    public IcsListPopupWindow overflowPopupWindow;

    /* renamed from: G, reason: from kotlin metadata */
    public OverflowAdapter overflowAdapter;

    /* renamed from: h2 */
    private final void m21581h2() {
        IcsListPopupWindow icsListPopupWindow = new IcsListPopupWindow(this);
        this.overflowPopupWindow = icsListPopupWindow;
        if (Build.VERSION.SDK_INT < 23) {
            Intrinsics.checkNotNull(icsListPopupWindow);
            icsListPopupWindow.m18218r(AbstractC20862g.f61790b);
        }
        OverflowAdapter overflowAdapter = new OverflowAdapter(this, m21582i2(), null);
        this.overflowAdapter = overflowAdapter;
        AbstractC20866c.m66749f(this, this.overflowPopupWindow, overflowAdapter);
        IcsListPopupWindow icsListPopupWindow2 = this.overflowPopupWindow;
        Intrinsics.checkNotNull(icsListPopupWindow2);
        icsListPopupWindow2.m18216p(this.overflowAdapter);
    }

    /* renamed from: i2 */
    public abstract OverflowAdapter.OverflowType m21582i2();

    @Override // summer.android.SummerActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m21581h2();
    }
}
