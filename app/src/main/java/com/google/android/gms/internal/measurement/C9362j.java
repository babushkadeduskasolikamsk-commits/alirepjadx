package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.j */
/* loaded from: classes5.dex */
public final class C9362j implements InterfaceC9498r {

    /* renamed from: a */
    public final Double f29121a;

    public C9362j(Double d11) {
        if (d11 == null) {
            this.f29121a = Double.valueOf(Double.NaN);
        } else {
            this.f29121a = d11;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: c */
    public final String mo34914c() throws NumberFormatException {
        Double d11 = this.f29121a;
        if (Double.isNaN(d11.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d11.doubleValue())) {
            return d11.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalM35020a = AbstractC9346i.m35020a(BigDecimal.valueOf(d11.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalM35020a.scale() > 0 ? bigDecimalM35020a.precision() : bigDecimalM35020a.scale()) - 1);
        String str = decimalFormat.format(bigDecimalM35020a);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i11 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i11 >= 0 || i11 <= -7) && (i11 < 0 || i11 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalM35020a.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: d */
    public final Double mo34915d() {
        return this.f29121a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: e */
    public final Boolean mo34916e() {
        Double d11 = this.f29121a;
        boolean z11 = false;
        if (!Double.isNaN(d11.doubleValue()) && d11.doubleValue() != 0.0d) {
            z11 = true;
        }
        return Boolean.valueOf(z11);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9362j) {
            return this.f29121a.equals(((C9362j) obj).f29121a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: f */
    public final Iterator mo34917f() {
        return null;
    }

    public final int hashCode() {
        return this.f29121a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: k */
    public final InterfaceC9498r mo34919k() {
        return new C9362j(this.f29121a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        if ("toString".equals(str)) {
            return new C9565v(mo34914c());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", mo34914c(), str));
    }

    public final String toString() {
        return mo34914c();
    }
}
