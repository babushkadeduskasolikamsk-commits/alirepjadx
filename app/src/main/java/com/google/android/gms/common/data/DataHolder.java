package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import c00.C3498b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

@KeepForSdk
@KeepName
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<DataHolder> CREATOR = new C3498b();

    /* renamed from: k */
    public static final C8923a f28209k = new C8924a(new String[0], null);

    /* renamed from: a */
    public final int f28210a;

    /* renamed from: b */
    public final String[] f28211b;

    /* renamed from: c */
    public Bundle f28212c;

    /* renamed from: d */
    public final CursorWindow[] f28213d;

    /* renamed from: e */
    public final int f28214e;

    /* renamed from: f */
    public final Bundle f28215f;

    /* renamed from: g */
    public int[] f28216g;

    /* renamed from: h */
    public int f28217h;

    /* renamed from: i */
    public boolean f28218i = false;

    /* renamed from: j */
    public boolean f28219j = true;

    /* renamed from: com.google.android.gms.common.data.DataHolder$a */
    public static class C8923a {

        /* renamed from: a */
        public final String[] f28220a;

        /* renamed from: b */
        public final ArrayList f28221b = new ArrayList();

        /* renamed from: c */
        public final HashMap f28222c = new HashMap();
    }

    public DataHolder(int i11, String[] strArr, CursorWindow[] cursorWindowArr, int i12, Bundle bundle) {
        this.f28210a = i11;
        this.f28211b = strArr;
        this.f28213d = cursorWindowArr;
        this.f28214e = i12;
        this.f28215f = bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.f28218i) {
                    this.f28218i = true;
                    int i11 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f28213d;
                        if (i11 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i11].close();
                        i11++;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f28219j && this.f28213d.length > 0 && !isClosed()) {
                close();
                String string = toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 178);
                sb2.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb2.append(string);
                sb2.append(")");
                Log.e("DataBuffer", sb2.toString());
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: i */
    public Bundle m34094i() {
        return this.f28215f;
    }

    public boolean isClosed() {
        boolean z11;
        synchronized (this) {
            z11 = this.f28218i;
        }
        return z11;
    }

    /* renamed from: k */
    public int m34095k() {
        return this.f28214e;
    }

    /* renamed from: t */
    public final void m34096t() {
        this.f28212c = new Bundle();
        int i11 = 0;
        while (true) {
            String[] strArr = this.f28211b;
            if (i11 >= strArr.length) {
                break;
            }
            this.f28212c.putInt(strArr[i11], i11);
            i11++;
        }
        CursorWindow[] cursorWindowArr = this.f28213d;
        this.f28216g = new int[cursorWindowArr.length];
        int numRows = 0;
        for (int i12 = 0; i12 < cursorWindowArr.length; i12++) {
            this.f28216g[i12] = numRows;
            numRows += cursorWindowArr[i12].getNumRows() - (numRows - cursorWindowArr[i12].getStartPosition());
        }
        this.f28217h = numRows;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String[] strArr = this.f28211b;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49854w(parcel, 1, strArr, false);
        AbstractC14106a.m49856y(parcel, 2, this.f28213d, i11, false);
        AbstractC14106a.m49844m(parcel, 3, m34095k());
        AbstractC14106a.m49836e(parcel, 4, m34094i(), false);
        AbstractC14106a.m49844m(parcel, 1000, this.f28210a);
        AbstractC14106a.m49833b(parcel, iM49832a);
        if ((i11 & 1) != 0) {
            close();
        }
    }
}
