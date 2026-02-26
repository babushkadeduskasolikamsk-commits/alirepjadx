package com.aliexpress.module.logout;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.view.C2169q0;
import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import p645ue.AbstractC22210a;
import p656ur.AbstractC22275a;
import p656ur.AbstractC22276b;
import pe.C20168e;
import pe.C20171h;
import ru.mail.libverify.api.AbstractC21064g;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/module/logout/f;", "Landroidx/fragment/app/k;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "V4", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", ShareConstants.SHARE_TITLE, "", "j5", "(Ljava/lang/String;)V", "i5", "k5", "module-account_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: com.aliexpress.module.logout.f */
/* loaded from: classes4.dex */
public class C7978f extends DialogInterfaceOnCancelListenerC2066k {
    /* renamed from: g5 */
    public static final void m30077g5(C7978f c7978f, LogoutViewModel logoutViewModel, DialogInterface dialogInterface, int i11) {
        AbstractC21064g.m67485j(c7978f.m9613p4().getApplication());
        logoutViewModel.m30074S();
        c7978f.m30081k5();
    }

    /* renamed from: h5 */
    public static final void m30078h5(C7978f c7978f, DialogInterface dialogInterface, int i11) {
        c7978f.m30079i5();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle savedInstanceState) {
        final LogoutViewModel logoutViewModel = (LogoutViewModel) new C2169q0(this, new C7980h(C5753d.m23202d())).m10405a(LogoutViewModel.class);
        DialogInterfaceC0516c dialogInterfaceC0516cM1515a = new DialogInterfaceC0516c.a(m9613p4(), AbstractC22276b.f66118a).m1533s(AbstractC22275a.f66115b).m1523i(AbstractC22275a.f66117d).m1530p(AbstractC22275a.f66116c, new DialogInterface.OnClickListener() { // from class: com.aliexpress.module.logout.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C7978f.m30077g5(this.f24636a, logoutViewModel, dialogInterface, i11);
            }
        }).m1525k(AbstractC22275a.f66114a, new DialogInterface.OnClickListener() { // from class: com.aliexpress.module.logout.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C7978f.m30078h5(this.f24638a, dialogInterface, i11);
            }
        }).m1515a();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC0516cM1515a, "create(...)");
        return dialogInterfaceC0516cM1515a;
    }

    /* renamed from: i5 */
    public final void m30079i5() {
        m30080j5("no");
    }

    /* renamed from: j5 */
    public final void m30080j5(String title) {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("Logout", AgooConstants.MESSAGE_POPUP, "logout", MapsKt.mapOf(TuplesKt.m57998to("ae_object_type", "logout"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to(ShareConstants.SHARE_TITLE, title)))));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
        AbstractC4737k.m19789b(new C20168e("logout_click", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, title), TuplesKt.m57998to("spm", AgooConstants.MESSAGE_POPUP)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: k5 */
    public final void m30081k5() {
        m30080j5("yes");
    }
}
