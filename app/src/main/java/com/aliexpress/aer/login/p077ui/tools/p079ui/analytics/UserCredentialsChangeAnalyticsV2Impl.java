package com.aliexpress.aer.login.p077ui.tools.p079ui.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.module.share.service.ShareConstants;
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
import p160dl.InterfaceC14061a;
import p160dl.InterfaceC14062b;
import p160dl.InterfaceC14063c;
import pe.C20168e;
import pe.C20171h;

@Parcelize
@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0006J\u001d\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u00020\u00078\u0016X\u0096D¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u0012\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsV2Impl;", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/ConfirmCodeAnalytics;", "Ldl/c;", "Ldl/b;", "Ldl/a;", "<init>", "()V", "", ShareConstants.SHARE_TITLE, "", "a", "(Ljava/lang/String;)V", "c", "b", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "getPageName$annotations", DictionaryKeys.V2_PAGENAME, "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class UserCredentialsChangeAnalyticsV2Impl implements ConfirmCodeAnalytics, InterfaceC14063c, InterfaceC14062b, InterfaceC14061a {

    @NotNull
    public static final Parcelable.Creator<UserCredentialsChangeAnalyticsV2Impl> CREATOR = new C6774a();

    /* renamed from: a, reason: from kotlin metadata */
    public final String pageName = "AccountAccess";

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.analytics.UserCredentialsChangeAnalyticsV2Impl$a */
    public static final class C6774a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserCredentialsChangeAnalyticsV2Impl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new UserCredentialsChangeAnalyticsV2Impl();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UserCredentialsChangeAnalyticsV2Impl[] newArray(int i11) {
            return new UserCredentialsChangeAnalyticsV2Impl[i11];
        }
    }

    @Override // p160dl.InterfaceC14063c, p160dl.InterfaceC14062b
    /* renamed from: a */
    public void mo25998a(String title) {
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

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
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
