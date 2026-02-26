package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import h00.C14988d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new C14988d();

    /* renamed from: a */
    public final int f28296a;

    /* renamed from: b */
    public final int f28297b;

    /* renamed from: c */
    public final Long f28298c;

    /* renamed from: d */
    public final Long f28299d;

    /* renamed from: e */
    public final int f28300e;

    /* renamed from: f */
    public final C8931a f28301f;

    @Retention(RetentionPolicy.CLASS)
    public @interface InstallState {
    }

    /* renamed from: com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate$a */
    public static class C8931a {

        /* renamed from: a */
        public final long f28302a;

        /* renamed from: b */
        public final long f28303b;

        public C8931a(long j11, long j12) {
            AbstractC13910m.m49338o(j12);
            this.f28302a = j11;
            this.f28303b = j12;
        }
    }

    public ModuleInstallStatusUpdate(int i11, int i12, Long l11, Long l12, int i13) {
        this.f28296a = i11;
        this.f28297b = i12;
        this.f28298c = l11;
        this.f28299d = l12;
        this.f28300e = i13;
        this.f28301f = (l11 == null || l12 == null || l12.longValue() == 0) ? null : new C8931a(l11.longValue(), l12.longValue());
    }

    /* renamed from: i */
    public int m34165i() {
        return this.f28300e;
    }

    /* renamed from: k */
    public int m34166k() {
        return this.f28297b;
    }

    /* renamed from: t */
    public int m34167t() {
        return this.f28296a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m34167t());
        AbstractC14106a.m49844m(parcel, 2, m34166k());
        AbstractC14106a.m49849r(parcel, 3, this.f28298c, false);
        AbstractC14106a.m49849r(parcel, 4, this.f28299d, false);
        AbstractC14106a.m49844m(parcel, 5, m34165i());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
