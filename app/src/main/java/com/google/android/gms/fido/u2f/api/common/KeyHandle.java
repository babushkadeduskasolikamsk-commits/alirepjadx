package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Arrays;
import java.util.List;
import n00.AbstractC19269c;
import t00.C21661d;

@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public class KeyHandle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<KeyHandle> CREATOR = new C21661d();

    /* renamed from: a */
    public final int f28522a;

    /* renamed from: b */
    public final byte[] f28523b;

    /* renamed from: c */
    public final ProtocolVersion f28524c;

    /* renamed from: d */
    public final List f28525d;

    public KeyHandle(int i11, byte[] bArr, String str, List list) {
        this.f28522a = i11;
        this.f28523b = bArr;
        try {
            this.f28524c = ProtocolVersion.fromString(str);
            this.f28525d = list;
        } catch (ProtocolVersion.UnsupportedProtocolException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: O0 */
    public byte[] m34305O0() {
        return this.f28523b;
    }

    public boolean equals(Object obj) {
        List list;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyHandle)) {
            return false;
        }
        KeyHandle keyHandle = (KeyHandle) obj;
        if (!Arrays.equals(this.f28523b, keyHandle.f28523b) || !this.f28524c.equals(keyHandle.f28524c)) {
            return false;
        }
        List list2 = this.f28525d;
        if (list2 == null && keyHandle.f28525d == null) {
            return true;
        }
        return list2 != null && (list = keyHandle.f28525d) != null && list2.containsAll(list) && keyHandle.f28525d.containsAll(this.f28525d);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(Arrays.hashCode(this.f28523b)), this.f28524c, this.f28525d);
    }

    /* renamed from: i */
    public ProtocolVersion m34306i() {
        return this.f28524c;
    }

    /* renamed from: k */
    public List m34307k() {
        return this.f28525d;
    }

    /* renamed from: t */
    public int m34308t() {
        return this.f28522a;
    }

    public String toString() {
        List list = this.f28525d;
        return String.format("{keyHandle: %s, version: %s, transports: %s}", AbstractC19269c.m61910b(this.f28523b), this.f28524c, list == null ? "null" : list.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m34308t());
        AbstractC14106a.m49837f(parcel, 2, m34305O0(), false);
        AbstractC14106a.m49853v(parcel, 3, this.f28524c.toString(), false);
        AbstractC14106a.m49857z(parcel, 4, m34307k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
