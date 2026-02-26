package com.yandex.authsdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.yandex.authsdk.internal.AbstractC13388a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000  2\u00020\u0001:\u0001\u0014B\u001b\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0014\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u001f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001b¨\u0006!"}, m57991d2 = {"Lcom/yandex/authsdk/YandexAuthOptions;", "Landroid/os/Parcelable;", "Landroid/content/Context;", "context", "", "loggingEnabled", "<init>", "(Landroid/content/Context;Z)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "clientId", "b", "Z", "c", "()Z", "isLoggingEnabled", "oauthHost", "d", "isTesting", "CREATOR", "lib_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class YandexAuthOptions implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String clientId;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isLoggingEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    public final String oauthHost;

    /* renamed from: com.yandex.authsdk.YandexAuthOptions$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public YandexAuthOptions createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new YandexAuthOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public YandexAuthOptions[] newArray(int i11) {
            return new YandexAuthOptions[i11];
        }

        public Companion() {
        }
    }

    public YandexAuthOptions(Context context, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            ApplicationInfo applicationInfoM47821a = AbstractC13388a.m47821a(packageManager, packageName, 128L);
            String string = applicationInfoM47821a.metaData.getString("com.yandex.auth.CLIENT_ID");
            if (string == null) {
                throw new IllegalStateException("Application should provide client id in gradle.properties");
            }
            this.clientId = string;
            this.isLoggingEnabled = z11;
            String string2 = applicationInfoM47821a.metaData.getString("com.yandex.auth.OAUTH_HOST");
            Intrinsics.checkNotNull(string2);
            this.oauthHost = string2;
        } catch (PackageManager.NameNotFoundException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: a, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: b, reason: from getter */
    public final String getOauthHost() {
        return this.oauthHost;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsLoggingEnabled() {
        return this.isLoggingEnabled;
    }

    /* renamed from: d */
    public final boolean m47805d() {
        return !TextUtils.equals(this.oauthHost, "oauth.yandex.ru");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.clientId);
        dest.writeByte(this.isLoggingEnabled ? (byte) 1 : (byte) 0);
        dest.writeString(this.oauthHost);
    }

    public /* synthetic */ YandexAuthOptions(Context context, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? false : z11);
    }

    public YandexAuthOptions(Parcel in2) {
        Intrinsics.checkNotNullParameter(in2, "in");
        String string = in2.readString();
        Intrinsics.checkNotNull(string);
        this.clientId = string;
        this.isLoggingEnabled = in2.readByte() != 0;
        String string2 = in2.readString();
        Intrinsics.checkNotNull(string2);
        this.oauthHost = string2;
    }
}
