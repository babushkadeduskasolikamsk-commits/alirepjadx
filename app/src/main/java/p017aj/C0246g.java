package p017aj;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.android.agoo.common.AgooConstants;
import p365kj.AbstractC17785i;
import p624ti.AbstractC21876c;
import vi.C22512b;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001#BO\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, m57991d2 = {"Laj/g;", "Landroidx/fragment/app/k;", "Lkotlin/Function1;", "", "secondaryActionButtonClickListener", "primaryActionButtonClickListener", "closeClickListener", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "V4", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "K3", "()V", "v3", "", "dp", "h5", "(F)F", "J0", "Lkotlin/jvm/functions/Function1;", "K0", "L0", "Lvi/b;", "M0", "Lvi/b;", "_binding", "i5", "()Lvi/b;", "binding", "N0", "a", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPopoverFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopoverFragment.kt\ncom/aliexpress/aer/delivery/address/widget/PopoverFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,149:1\n262#2,2:150\n262#2,2:152\n262#2,2:154\n*S KotlinDebug\n*F\n+ 1 PopoverFragment.kt\ncom/aliexpress/aer/delivery/address/widget/PopoverFragment\n*L\n40#1:150,2\n45#1:152,2\n50#1:154,2\n*E\n"})
/* renamed from: aj.g */
/* loaded from: classes4.dex */
public final class C0246g extends DialogInterfaceOnCancelListenerC2066k {

    /* renamed from: N0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: J0, reason: from kotlin metadata */
    public final Function1 secondaryActionButtonClickListener;

    /* renamed from: K0, reason: from kotlin metadata */
    public final Function1 primaryActionButtonClickListener;

    /* renamed from: L0, reason: from kotlin metadata */
    public final Function1 closeClickListener;

    /* renamed from: M0, reason: from kotlin metadata */
    public C22512b _binding;

    /* renamed from: aj.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ C0246g m793b(Companion companion, String str, String str2, String str3, String str4, String str5, int i11, Function1 function1, Function1 function12, Function1 function13, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                str2 = null;
            }
            if ((i12 & 4) != 0) {
                str3 = null;
            }
            if ((i12 & 8) != 0) {
                str4 = null;
            }
            if ((i12 & 32) != 0) {
                i11 = 0;
            }
            if ((i12 & 64) != 0) {
                function1 = null;
            }
            if ((i12 & 128) != 0) {
                function12 = null;
            }
            if ((i12 & 256) != 0) {
                function13 = null;
            }
            return companion.m794a(str, str2, str3, str4, str5, i11, function1, function12, function13);
        }

        /* renamed from: a */
        public final C0246g m794a(String title, String str, String str2, String str3, String primaryActionButtonTitle, int i11, Function1 function1, Function1 function12, Function1 function13) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(primaryActionButtonTitle, "primaryActionButtonTitle");
            C0246g c0246g = new C0246g(function1, function12, function13);
            Bundle bundle = new Bundle();
            bundle.putString(ShareConstants.SHARE_TITLE, title);
            bundle.putString("subtitle", str);
            bundle.putString(AgooConstants.MESSAGE_BODY, str2);
            bundle.putString("secondary_action_button_title", str3);
            bundle.putString("primary_action_button_title", primaryActionButtonTitle);
            bundle.putInt("primary_action_button_title_icon", i11);
            c0246g.m9642z4(bundle);
            return c0246g;
        }

        public Companion() {
        }
    }

    public C0246g() {
        this(null, null, null, 7, null);
    }

    /* renamed from: j5 */
    public static final void m785j5(C0246g c0246g, View view) {
        Function1 function1 = c0246g.secondaryActionButtonClickListener;
        if (function1 != null) {
            function1.invoke(c0246g);
        }
    }

    /* renamed from: k5 */
    public static final void m786k5(C0246g c0246g, View view) {
        c0246g.mo9955P4();
        Function1 function1 = c0246g.closeClickListener;
        if (function1 != null) {
            function1.invoke(c0246g);
        }
    }

    /* renamed from: l5 */
    public static final void m787l5(C0246g c0246g, View view) {
        Function1 function1 = c0246g.primaryActionButtonClickListener;
        if (function1 != null) {
            function1.invoke(c0246g);
        } else {
            c0246g.mo9955P4();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        Window window = m9964Z4().getWindow();
        Intrinsics.checkNotNull(window);
        window.setBackgroundDrawableResource(AbstractC21876c.f64972d);
        window.addFlags(2);
        window.setDimAmount(0.55f);
        window.setLayout(m9520G2().getDisplayMetrics().widthPixels - (((int) m789h5(12.0f)) * 2), -2);
        window.setGravity(17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle savedInstanceState) {
        String string;
        this._binding = C22512b.m71828c(m9613p4().getLayoutInflater());
        TextView textView = m790i5().f66872i;
        Bundle bundleM9588h2 = m9588h2();
        textView.setText(bundleM9588h2 != null ? bundleM9588h2.getString(ShareConstants.SHARE_TITLE) : null);
        Bundle bundleM9588h22 = m9588h2();
        String string2 = bundleM9588h22 != null ? bundleM9588h22.getString("subtitle") : null;
        TextView subtitleTextView = m790i5().f66871h;
        Intrinsics.checkNotNullExpressionValue(subtitleTextView, "subtitleTextView");
        subtitleTextView.setVisibility(!(string2 == null || StringsKt.isBlank(string2)) ? 0 : 8);
        m790i5().f66871h.setText(string2);
        Bundle bundleM9588h23 = m9588h2();
        String string3 = bundleM9588h23 != null ? bundleM9588h23.getString(AgooConstants.MESSAGE_BODY) : null;
        TextView bodyTextView = m790i5().f66866c;
        Intrinsics.checkNotNullExpressionValue(bodyTextView, "bodyTextView");
        bodyTextView.setVisibility(!(string3 == null || StringsKt.isBlank(string3)) ? 0 : 8);
        m790i5().f66866c.setText(string3);
        Bundle bundleM9588h24 = m9588h2();
        String string4 = bundleM9588h24 != null ? bundleM9588h24.getString("secondary_action_button_title") : null;
        TextView secondaryActionButton = m790i5().f66870g;
        Intrinsics.checkNotNullExpressionValue(secondaryActionButton, "secondaryActionButton");
        secondaryActionButton.setVisibility(string4 == null || StringsKt.isBlank(string4) ? 8 : 0);
        m790i5().f66870g.setText(string4);
        m790i5().f66870g.setOnClickListener(new View.OnClickListener() { // from class: aj.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0246g.m785j5(this.f598a, view);
            }
        });
        m790i5().f66867d.setOnClickListener(new View.OnClickListener() { // from class: aj.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0246g.m786k5(this.f599a, view);
            }
        });
        Bundle bundleM9588h25 = m9588h2();
        Integer numValueOf = bundleM9588h25 != null ? Integer.valueOf(bundleM9588h25.getInt("primary_action_button_title_icon")) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            Bundle bundleM9588h26 = m9588h2();
            string = bundleM9588h26 != null ? bundleM9588h26.getString("primary_action_button_title") : null;
        } else {
            Bundle bundleM9588h27 = m9588h2();
            SpannableString spannableString = new SpannableString("   " + (bundleM9588h27 != null ? bundleM9588h27.getString("primary_action_button_title") : null));
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            Intrinsics.checkNotNull(numValueOf);
            spannableString.setSpan(new C0240a(contextM9619r4, numValueOf.intValue()), 0, 1, 33);
            string = spannableString;
        }
        m790i5().f66865b.setText(string);
        m790i5().f66865b.setOnClickListener(new View.OnClickListener() { // from class: aj.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0246g.m787l5(this.f600a, view);
            }
        });
        DialogInterfaceC0516c.a aVar = new DialogInterfaceC0516c.a(m9613p4());
        aVar.m1535u(m790i5().getRoot());
        DialogInterfaceC0516c dialogInterfaceC0516cM1515a = aVar.m1515a();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC0516cM1515a, "create(...)");
        return dialogInterfaceC0516cM1515a;
    }

    /* renamed from: h5 */
    public final float m789h5(float dp2) {
        return TypedValue.applyDimension(1, dp2, m9520G2().getDisplayMetrics());
    }

    /* renamed from: i5 */
    public final C22512b m790i5() {
        C22512b c22512b = this._binding;
        Intrinsics.checkNotNull(c22512b);
        return c22512b;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        m9966b5(0, AbstractC17785i.f53014o);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this._binding = null;
    }

    public /* synthetic */ C0246g(Function1 function1, Function1 function12, Function1 function13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : function1, (i11 & 2) != 0 ? null : function12, (i11 & 4) != 0 ? null : function13);
    }

    public C0246g(Function1 function1, Function1 function12, Function1 function13) {
        this.secondaryActionButtonClickListener = function1;
        this.primaryActionButtonClickListener = function12;
        this.closeClickListener = function13;
    }
}
