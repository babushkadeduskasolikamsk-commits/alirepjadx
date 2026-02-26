package com.aliexpress.aer.login.tools.mask;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0018¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/mask/PhoneMask;", "Landroid/os/Parcelable;", "", "phoneCodeWithoutPlus", "phoneMask", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "phone", "", "d", "(Ljava/lang/String;)Z", "e", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "f", "Ljava/lang/String;", "b", "c", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPhoneMask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneMask.kt\ncom/aliexpress/aer/login/tools/mask/PhoneMask\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,65:1\n488#2,11:66\n*S KotlinDebug\n*F\n+ 1 PhoneMask.kt\ncom/aliexpress/aer/login/tools/mask/PhoneMask\n*L\n52#1:66,11\n*E\n"})
/* loaded from: classes4.dex */
public final /* data */ class PhoneMask implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PhoneMask> CREATOR = new C5779a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String phoneCodeWithoutPlus;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String phoneMask;

    /* renamed from: com.aliexpress.aer.login.tools.mask.PhoneMask$a */
    public static final class C5779a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PhoneMask createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhoneMask(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PhoneMask[] newArray(int i11) {
            return new PhoneMask[i11];
        }
    }

    public PhoneMask(String phoneCodeWithoutPlus, String phoneMask) {
        Intrinsics.checkNotNullParameter(phoneCodeWithoutPlus, "phoneCodeWithoutPlus");
        Intrinsics.checkNotNullParameter(phoneMask, "phoneMask");
        this.phoneCodeWithoutPlus = phoneCodeWithoutPlus;
        this.phoneMask = phoneMask;
    }

    /* renamed from: a */
    public final String m23298a(String phone) throws IOException {
        Intrinsics.checkNotNullParameter(phone, "phone");
        String strM23303f = m23303f(this.phoneMask);
        StringBuilder sb2 = new StringBuilder(strM23303f);
        String strM23276c = AbstractC5775f.m23276c(phone);
        int i11 = 0;
        if (StringsKt.startsWith$default(strM23276c, this.phoneCodeWithoutPlus, false, 2, (Object) null) && m23302e(phone)) {
            strM23276c = StringsKt.substringAfter$default(strM23276c, this.phoneCodeWithoutPlus, (String) null, 2, (Object) null);
        }
        if (strM23276c.length() == 0) {
            return StringsKt.substringBefore$default(this.phoneMask, ' ', (String) null, 2, (Object) null);
        }
        int length = strM23303f.length();
        int i12 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            if (i12 > StringsKt.getLastIndex(strM23276c)) {
                sb2.setLength(i11);
                break;
            }
            if (strM23303f.charAt(i11) == '0') {
                sb2.setCharAt(i11, strM23276c.charAt(i12));
                i12++;
            }
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: b, reason: from getter */
    public final String getPhoneCodeWithoutPlus() {
        return this.phoneCodeWithoutPlus;
    }

    /* renamed from: c, reason: from getter */
    public final String getPhoneMask() {
        return this.phoneMask;
    }

    /* renamed from: d */
    public final boolean m23301d(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        return StringsKt.isBlank(StringsKt.substringAfter(phone, this.phoneCodeWithoutPlus, ""));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public final boolean m23302e(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        return AbstractC5775f.m23276c(this.phoneMask).length() == AbstractC5775f.m23276c(phone).length();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneMask)) {
            return false;
        }
        PhoneMask phoneMask = (PhoneMask) other;
        return Intrinsics.areEqual(this.phoneCodeWithoutPlus, phoneMask.phoneCodeWithoutPlus) && Intrinsics.areEqual(this.phoneMask, phoneMask.phoneMask);
    }

    /* renamed from: f */
    public final String m23303f(String str) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '[' && cCharAt != ']') {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    public int hashCode() {
        return (this.phoneCodeWithoutPlus.hashCode() * 31) + this.phoneMask.hashCode();
    }

    public String toString() {
        return "PhoneMask(phoneCodeWithoutPlus=" + this.phoneCodeWithoutPlus + ", phoneMask=" + this.phoneMask + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.phoneCodeWithoutPlus);
        dest.writeString(this.phoneMask);
    }
}
