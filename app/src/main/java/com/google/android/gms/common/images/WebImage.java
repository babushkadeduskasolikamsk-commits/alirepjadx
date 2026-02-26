package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Locale;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class WebImage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WebImage> CREATOR = new C8927c();

    /* renamed from: a */
    public final int f28224a;

    /* renamed from: b */
    public final Uri f28225b;

    /* renamed from: c */
    public final int f28226c;

    /* renamed from: d */
    public final int f28227d;

    public WebImage(int i11, Uri uri, int i12, int i13) {
        this.f28224a = i11;
        this.f28225b = uri;
        this.f28226c = i12;
        this.f28227d = i13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (AbstractC13904k.m49313a(this.f28225b, webImage.f28225b) && this.f28226c == webImage.f28226c && this.f28227d == webImage.f28227d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28225b, Integer.valueOf(this.f28226c), Integer.valueOf(this.f28227d));
    }

    /* renamed from: i */
    public Uri m34097i() {
        return this.f28225b;
    }

    /* renamed from: q */
    public int m34098q() {
        return this.f28227d;
    }

    /* renamed from: r */
    public int m34099r() {
        return this.f28226c;
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f28226c), Integer.valueOf(this.f28227d), this.f28225b.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28224a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49851t(parcel, 2, m34097i(), i11, false);
        AbstractC14106a.m49844m(parcel, 3, m34099r());
        AbstractC14106a.m49844m(parcel, 4, m34098q());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
