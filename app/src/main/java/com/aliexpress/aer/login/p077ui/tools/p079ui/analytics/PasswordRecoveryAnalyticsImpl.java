package com.aliexpress.aer.login.p077ui.tools.p079ui.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p160dl.InterfaceC14064d;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

@Parcelize
@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0018\u001a\u00020\u00138\u0016X\u0096D¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u0012\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/analytics/PasswordRecoveryAnalyticsImpl;", "", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/ConfirmCodeAnalytics;", "<init>", "()V", "", "g", "c", "b", "f", "h", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "getPageName$annotations", DictionaryKeys.V2_PAGENAME, "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PasswordRecoveryAnalyticsImpl implements InterfaceC14064d, ConfirmCodeAnalytics {

    /* renamed from: a */
    public static final PasswordRecoveryAnalyticsImpl f21580a = new PasswordRecoveryAnalyticsImpl();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String pageName = "password_recovery";

    @NotNull
    public static final Parcelable.Creator<PasswordRecoveryAnalyticsImpl> CREATOR = new C6772a();

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.analytics.PasswordRecoveryAnalyticsImpl$a */
    public static final class C6772a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PasswordRecoveryAnalyticsImpl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return PasswordRecoveryAnalyticsImpl.f21580a;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PasswordRecoveryAnalyticsImpl[] newArray(int i11) {
            return new PasswordRecoveryAnalyticsImpl[i11];
        }
    }

    private PasswordRecoveryAnalyticsImpl() {
    }

    @Override // p160dl.InterfaceC14064d
    /* renamed from: b */
    public void mo19578b() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("AccountAccess_Back", "password_recovery", "back", MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "password_recovery"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "password")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
        AbstractC4737k.m19789b(new C20168e("back_from_modal", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "password"), TuplesKt.m57998to("pageArea", "password_recovery"), TuplesKt.m57998to("spm", "password_recovery.back")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // p160dl.InterfaceC14064d
    /* renamed from: c */
    public void mo19579c() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("AccountAccess_Close", "password_recovery", "close", MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "password_recovery"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "password")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
        AbstractC4737k.m19789b(new C20168e("close_modal", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "password"), TuplesKt.m57998to("pageArea", "password_recovery"), TuplesKt.m57998to("spm", "password_recovery.close")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: f */
    public void m25987f() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("InputLine", "forgot_password", "input_line", MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "forgot_password"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "input_line")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    /* renamed from: g */
    public void m25988g() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("Button", "forgot_password", "click", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "forgot_password"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "button")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics
    public String getPageName() {
        return pageName;
    }

    /* renamed from: h */
    public void m25989h() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("AccountAccess_Password", "password_recovery", "get_code", MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "password_recovery"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "password")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
        AbstractC4737k.m19789b(new C20168e("get_code", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "password"), TuplesKt.m57998to("pageArea", "password_recovery"), TuplesKt.m57998to("spm", "password_recovery.get_code")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
