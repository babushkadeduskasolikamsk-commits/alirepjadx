package com.aliexpress.aer.login.p077ui.tools.p079ui.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.module.share.service.ShareConstants;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.accs.common.Constants;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p160dl.InterfaceC14065e;
import pe.C20168e;
import pe.C20171h;

@Parcelize
@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u001d\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u00020\u00058\u0016X\u0096D¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u0012\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "Ldl/e;", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/ConfirmCodeAnalytics;", "<init>", "()V", "", ShareConstants.SHARE_TITLE, "", "f", "(Ljava/lang/String;)V", "a", "e", "error", "d", "c", "b", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "getPageName$annotations", DictionaryKeys.V2_PAGENAME, "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class UserCredentialsChangeAnalyticsImpl implements InterfaceC14065e, ConfirmCodeAnalytics {

    @NotNull
    public static final Parcelable.Creator<UserCredentialsChangeAnalyticsImpl> CREATOR = new C6773a();

    /* renamed from: a, reason: from kotlin metadata */
    public final String pageName = "AccountAccess";

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.analytics.UserCredentialsChangeAnalyticsImpl$a */
    public static final class C6773a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserCredentialsChangeAnalyticsImpl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new UserCredentialsChangeAnalyticsImpl();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UserCredentialsChangeAnalyticsImpl[] newArray(int i11) {
            return new UserCredentialsChangeAnalyticsImpl[i11];
        }
    }

    /* renamed from: a */
    public void m25992a(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        AbstractC4737k.m19789b(new C20168e("confirm_changes", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "profile"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, title)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // p160dl.InterfaceC14064d
    /* renamed from: b */
    public void mo19578b() {
        AbstractC4737k.m19789b(new C20168e("back_from_modal", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "profile"), TuplesKt.m57998to("pageArea", "modal_window"), TuplesKt.m57998to("spm", "modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // p160dl.InterfaceC14064d
    /* renamed from: c */
    public void mo19579c() {
        AbstractC4737k.m19789b(new C20168e("close_modal", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "profile"), TuplesKt.m57998to("pageArea", "modal_window"), TuplesKt.m57998to("spm", "modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // p160dl.InterfaceC14065e
    /* renamed from: d */
    public void mo25993d(String error) {
        Pair pairM57998to = TuplesKt.m57998to("type", "profile");
        Pair pairM57998to2 = TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail);
        if (error == null) {
            error = "";
        }
        AbstractC4737k.m19789b(new C20168e("change_status", (C20171h) null, (Map) null, MapsKt.mutableMapOf(pairM57998to, pairM57998to2, TuplesKt.m57998to("reason", error)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p160dl.InterfaceC14065e
    /* renamed from: e */
    public void mo25994e() {
        AbstractC4737k.m19789b(new C20168e("change_status", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "profile"), TuplesKt.m57998to("status", "success")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: f */
    public void m25995f(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        AbstractC4737k.m19789b(new C20168e("input_line_click", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "profile"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, title)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics
    public String getPageName() {
        return this.pageName;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }
}
