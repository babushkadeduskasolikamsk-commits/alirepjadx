package com.aliexpress.module.settings.aboutApp;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.utils.AbstractC8182a;
import com.google.firebase.messaging.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p364kf.C17759a;
import p460og.C19661b;
import p546r7.AbstractC20679a;
import p682vp.C22568b;
import p826zs.C23439c;

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J)\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/module/settings/aboutApp/m;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "", Constants.ScionAnalytics.PARAM_LABEL, "value", "Landroid/content/ClipboardManager;", "clipboardManager", "Landroid/widget/TextView;", "O4", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/ClipboardManager;)Landroid/widget/TextView;", "Lzs/c;", "t0", "Lzs/c;", "binding", "Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "u0", "Lkotlin/Lazy;", "Q4", "()Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "loginInfo", "v0", "a", "module-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: com.aliexpress.module.settings.aboutApp.m */
/* loaded from: classes4.dex */
public final class C8068m extends Fragment {

    /* renamed from: t0, reason: from kotlin metadata */
    public C23439c binding;

    /* renamed from: u0, reason: from kotlin metadata */
    public final Lazy loginInfo = LazyKt.lazy(new Function0() { // from class: com.aliexpress.module.settings.aboutApp.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C8068m.m30300R4();
        }
    });

    /* renamed from: P4 */
    public static final void m30299P4(String str, String str2, ClipboardManager clipboardManager, C8068m c8068m, View view) {
        clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
        Toast.makeText(c8068m.m9619r4(), str + " in your clipboard now!", 0).show();
    }

    /* renamed from: R4 */
    public static final LoginInfo m30300R4() {
        return C7039f.f22165a.m26851j();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        Object systemService = fragmentActivityM9613p4.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        C23439c c23439c = this.binding;
        if (c23439c != null) {
            c23439c.f69864b.addView(m30301O4("Full Version", AbstractC8182a.m30839r(fragmentActivityM9613p4), clipboardManager));
            c23439c.f69864b.addView(m30301O4("verCode", String.valueOf(AbstractC8182a.m30838q(fragmentActivityM9613p4)), clipboardManager));
            c23439c.f69864b.addView(m30301O4("DeviceId", AbstractC20679a.m66169c(fragmentActivityM9613p4), clipboardManager));
            c23439c.f69864b.addView(m30301O4("Currency", C22568b.f67111a.mo71947b(), clipboardManager));
            c23439c.f69864b.addView(m30301O4("Lang", C4886a.m20334a(), clipboardManager));
            c23439c.f69864b.addView(m30301O4("System", "Android", clipboardManager));
            c23439c.f69864b.addView(m30301O4("System Version", Build.VERSION.RELEASE, clipboardManager));
            c23439c.f69864b.addView(m30301O4("Device Model", Build.MODEL, clipboardManager));
            LinearLayout linearLayout = c23439c.f69864b;
            LoginInfo loginInfoM30302Q4 = m30302Q4();
            TextView textViewM30301O4 = m30301O4("User Email", loginInfoM30302Q4 != null ? loginInfoM30302Q4.email : null, clipboardManager);
            textViewM30301O4.setPadding(0, 16, 0, 0);
            linearLayout.addView(textViewM30301O4);
            LinearLayout linearLayout2 = c23439c.f69864b;
            LoginInfo loginInfoM30302Q42 = m30302Q4();
            linearLayout2.addView(m30301O4("User ID", String.valueOf(loginInfoM30302Q42 != null ? Long.valueOf(loginInfoM30302Q42.memberSeq) : null), clipboardManager));
            LinearLayout linearLayout3 = c23439c.f69864b;
            String strMo64656b = C19661b.f57648a.m62785d().mo64656b();
            linearLayout3.addView(m30301O4("AerABID", strMo64656b != null ? StringsKt.substringBefore$default(strMo64656b, ".", (String) null, 2, (Object) null) : null, clipboardManager));
            LinearLayout linearLayout4 = c23439c.f69864b;
            TextView textViewM30301O42 = m30301O4("Network Layer v2", String.valueOf(C17759a.m57858o0()), clipboardManager);
            textViewM30301O42.setPadding(0, 16, 0, 0);
            linearLayout4.addView(textViewM30301O42);
        }
    }

    /* renamed from: O4 */
    public final TextView m30301O4(final String label, final String value, final ClipboardManager clipboardManager) {
        TextView textView = new TextView(m9594j2());
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        SpannableString spannableString = new SpannableString(label + ": " + value);
        spannableString.setSpan(new StyleSpan(1), 0, label.length() + 1, 33);
        textView.setText(spannableString);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.settings.aboutApp.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8068m.m30299P4(label, value, clipboardManager, this, view);
            }
        });
        return textView;
    }

    /* renamed from: Q4 */
    public final LoginInfo m30302Q4() {
        return (LoginInfo) this.loginInfo.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C23439c c23439cM74188c = C23439c.m74188c(inflater, container, false);
        this.binding = c23439cM74188c;
        if (c23439cM74188c != null) {
            return c23439cM74188c.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.binding = null;
    }
}
