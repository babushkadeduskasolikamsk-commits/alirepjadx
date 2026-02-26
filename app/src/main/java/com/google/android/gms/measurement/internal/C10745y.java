package com.google.android.gms.measurement.internal;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.measurement.internal.y */
/* loaded from: classes.dex */
public final class C10745y extends AbstractC10498i8 {

    /* renamed from: c */
    public long f32469c;

    /* renamed from: d */
    public String f32470d;

    public C10745y(C10433e7 c10433e7) {
        super(c10433e7);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10498i8
    /* renamed from: i */
    public final boolean mo36699i() {
        Calendar calendar = Calendar.getInstance();
        this.f32469c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb2.append(lowerCase);
        sb2.append("-");
        sb2.append(lowerCase2);
        this.f32470d = sb2.toString();
        return false;
    }

    /* renamed from: o */
    public final long m37692o() {
        m37092l();
        return this.f32469c;
    }

    /* renamed from: p */
    public final String m37693p() {
        m37092l();
        return this.f32470d;
    }
}
