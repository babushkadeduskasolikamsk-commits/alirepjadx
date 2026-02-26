package com.yandex.pay.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u000eJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001a"}, m57991d2 = {"Lcom/yandex/pay/core/models/ShortPersonalizationToken;", "Landroid/os/Parcelable;", "", "value", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "h", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "c", "(Ljava/lang/String;)I", "f", "e", "", "other", "", "d", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "core-models_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@JvmInline
/* loaded from: classes4.dex */
public final class ShortPersonalizationToken implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ShortPersonalizationToken> CREATOR = new C13484a();

    /* renamed from: a, reason: from kotlin metadata */
    public final String value;

    /* renamed from: com.yandex.pay.core.models.ShortPersonalizationToken$a */
    public static final class C13484a implements Parcelable.Creator {
        /* renamed from: a */
        public final String m47987a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return ShortPersonalizationToken.m47980b(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ShortPersonalizationToken[] newArray(int i11) {
            return new ShortPersonalizationToken[i11];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            return ShortPersonalizationToken.m47979a(m47987a(parcel));
        }
    }

    public /* synthetic */ ShortPersonalizationToken(String str) {
        this.value = str;
    }

    /* renamed from: a */
    public static final /* synthetic */ ShortPersonalizationToken m47979a(String str) {
        return new ShortPersonalizationToken(str);
    }

    /* renamed from: b */
    public static String m47980b(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    /* renamed from: c */
    public static final int m47981c(String str) {
        return 0;
    }

    /* renamed from: d */
    public static boolean m47982d(String str, Object obj) {
        return (obj instanceof ShortPersonalizationToken) && Intrinsics.areEqual(str, ((ShortPersonalizationToken) obj).getValue());
    }

    /* renamed from: e */
    public static int m47983e(String str) {
        return str.hashCode();
    }

    /* renamed from: f */
    public static String m47984f(String str) {
        return "ShortPersonalizationToken(value=" + str + ")";
    }

    /* renamed from: h */
    public static final void m47985h(String str, Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return m47981c(this.value);
    }

    public boolean equals(Object obj) {
        return m47982d(this.value, obj);
    }

    /* renamed from: g, reason: from getter */
    public final /* synthetic */ String getValue() {
        return this.value;
    }

    public int hashCode() {
        return m47983e(this.value);
    }

    public String toString() {
        return m47984f(this.value);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        m47985h(this.value, dest, i11);
    }
}
