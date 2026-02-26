package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p493pi.C20200b;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import p802z2.AbstractC23300b;
import sj.C21572q;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginUnified/fresh/AgreementBottomSheet;", "Lsj/q;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpi/b;", "Z0", "Lby/kirich1409/viewbindingdelegate/f;", "G5", "()Lpi/b;", "binding", "a1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAgreementBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AgreementBottomSheet.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/AgreementBottomSheet\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,38:1\n85#2,3:39\n70#2:42\n92#2:43\n70#2:44\n*S KotlinDebug\n*F\n+ 1 AgreementBottomSheet.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/AgreementBottomSheet\n*L\n15#1:39,3\n15#1:42\n15#1:43\n15#1:44\n*E\n"})
/* loaded from: classes4.dex */
public final class AgreementBottomSheet extends C21572q {

    /* renamed from: Z0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: b1 */
    public static final /* synthetic */ KProperty[] f20971b1 = {Reflection.property1(new PropertyReference1Impl(AgreementBottomSheet.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginAgreementBottomsheetBinding;", 0))};

    /* renamed from: a1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.fresh.AgreementBottomSheet$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AgreementBottomSheet m25088a(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            AgreementBottomSheet agreementBottomSheet = new AgreementBottomSheet();
            Bundle bundle = new Bundle();
            bundle.putString("arg_message", message);
            agreementBottomSheet.m9642z4(bundle);
            return agreementBottomSheet;
        }

        public Companion() {
        }
    }

    public AgreementBottomSheet() {
        super(Integer.valueOf(AbstractC23181c.f69004e), false, 2, null);
        final int i11 = AbstractC23180b.f68920d1;
        InterfaceC3469f interfaceC3469fM15365a = AbstractC3468e.m15365a(this, new Function1<DialogInterfaceOnCancelListenerC2066k, C20200b>() { // from class: com.aliexpress.aer.login.ui.loginUnified.fresh.AgreementBottomSheet$special$$inlined$viewBindingFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20200b invoke(@NotNull DialogInterfaceOnCancelListenerC2066k fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20200b.m64698a(AbstractC15050a.m52596b(fragment, i11));
            }
        });
        if (interfaceC3469fM15365a == null) {
            throw new NullPointerException("null cannot be cast to non-null type by.kirich1409.viewbindingdelegate.ViewBindingProperty<F, T>");
        }
        this.binding = interfaceC3469fM15365a;
    }

    /* renamed from: G5 */
    public final C20200b m25087G5() {
        return (C20200b) this.binding.getValue(this, f20971b1[0]);
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("arg_message")) == null) {
            return;
        }
        m25087G5().f59190f.setText(AbstractC23300b.m73718a(string, 63));
        m25087G5().f59190f.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
