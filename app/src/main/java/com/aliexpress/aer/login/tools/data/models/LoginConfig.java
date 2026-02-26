package com.aliexpress.aer.login.tools.data.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001\u001eBG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0017R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b\"\u0010!¨\u0006*"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/LoginConfig;", "Landroid/os/Parcelable;", "", "Lcom/aliexpress/aer/login/tools/mask/PhoneMask;", "countries", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "snsConfig", "globalSnsConfig", "", "accessRecoverySupportUrl", "popularEmailDomains", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getCountries", "()Ljava/util/List;", "b", "c", "getGlobalSnsConfig", "d", "Ljava/lang/String;", "getAccessRecoverySupportUrl", "e", "f", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LoginConfig implements Parcelable {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List countries;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List snsConfig;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List globalSnsConfig;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessRecoverySupportUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List popularEmailDomains;

    /* renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<LoginConfig> CREATOR = new C5755b();

    /* renamed from: g */
    public static final List f19765g = CollectionsKt.listOf((Object[]) new String[]{"gmail.com", "mail.ru", "yandex.ru", "bk.ru", "rambler.ru", "yahoo.com", "hotmail.com", "list.ru", "inbox.ru"});

    /* renamed from: com.aliexpress.aer.login.tools.data.models.LoginConfig$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final List m23210a() {
            return LoginConfig.f19765g;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.tools.data.models.LoginConfig$b */
    public static final class C5755b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LoginConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(PhoneMask.CREATOR.createFromParcel(parcel));
            }
            int i13 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i13);
            for (int i14 = 0; i14 != i13; i14++) {
                arrayList2.add(parcel.readParcelable(LoginConfig.class.getClassLoader()));
            }
            int i15 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList3.add(parcel.readParcelable(LoginConfig.class.getClassLoader()));
            }
            return new LoginConfig(arrayList, arrayList2, arrayList3, parcel.readString(), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LoginConfig[] newArray(int i11) {
            return new LoginConfig[i11];
        }
    }

    public LoginConfig(List countries, List snsConfig, List globalSnsConfig, String accessRecoverySupportUrl, List popularEmailDomains) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        Intrinsics.checkNotNullParameter(snsConfig, "snsConfig");
        Intrinsics.checkNotNullParameter(globalSnsConfig, "globalSnsConfig");
        Intrinsics.checkNotNullParameter(accessRecoverySupportUrl, "accessRecoverySupportUrl");
        Intrinsics.checkNotNullParameter(popularEmailDomains, "popularEmailDomains");
        this.countries = countries;
        this.snsConfig = snsConfig;
        this.globalSnsConfig = globalSnsConfig;
        this.accessRecoverySupportUrl = accessRecoverySupportUrl;
        this.popularEmailDomains = popularEmailDomains;
    }

    /* renamed from: b, reason: from getter */
    public final List getPopularEmailDomains() {
        return this.popularEmailDomains;
    }

    /* renamed from: c, reason: from getter */
    public final List getSnsConfig() {
        return this.snsConfig;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginConfig)) {
            return false;
        }
        LoginConfig loginConfig = (LoginConfig) other;
        return Intrinsics.areEqual(this.countries, loginConfig.countries) && Intrinsics.areEqual(this.snsConfig, loginConfig.snsConfig) && Intrinsics.areEqual(this.globalSnsConfig, loginConfig.globalSnsConfig) && Intrinsics.areEqual(this.accessRecoverySupportUrl, loginConfig.accessRecoverySupportUrl) && Intrinsics.areEqual(this.popularEmailDomains, loginConfig.popularEmailDomains);
    }

    public int hashCode() {
        return (((((((this.countries.hashCode() * 31) + this.snsConfig.hashCode()) * 31) + this.globalSnsConfig.hashCode()) * 31) + this.accessRecoverySupportUrl.hashCode()) * 31) + this.popularEmailDomains.hashCode();
    }

    public String toString() {
        return "LoginConfig(countries=" + this.countries + ", snsConfig=" + this.snsConfig + ", globalSnsConfig=" + this.globalSnsConfig + ", accessRecoverySupportUrl=" + this.accessRecoverySupportUrl + ", popularEmailDomains=" + this.popularEmailDomains + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List list = this.countries;
        dest.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PhoneMask) it.next()).writeToParcel(dest, flags);
        }
        List list2 = this.snsConfig;
        dest.writeInt(list2.size());
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable((Parcelable) it2.next(), flags);
        }
        List list3 = this.globalSnsConfig;
        dest.writeInt(list3.size());
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeParcelable((Parcelable) it3.next(), flags);
        }
        dest.writeString(this.accessRecoverySupportUrl);
        dest.writeStringList(this.popularEmailDomains);
    }
}
