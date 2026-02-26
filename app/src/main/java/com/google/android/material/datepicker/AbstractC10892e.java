package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.internal.AbstractC10967y;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import k10.AbstractC17643k;
import kotlin.text.Typography;

/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes5.dex */
public abstract class AbstractC10892e extends AbstractC10967y {

    /* renamed from: a */
    public final TextInputLayout f33382a;

    /* renamed from: b */
    public final String f33383b;

    /* renamed from: c */
    public final DateFormat f33384c;

    /* renamed from: d */
    public final CalendarConstraints f33385d;

    /* renamed from: e */
    public final String f33386e;

    /* renamed from: f */
    public final Runnable f33387f;

    /* renamed from: g */
    public Runnable f33388g;

    /* renamed from: h */
    public int f33389h = 0;

    public AbstractC10892e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f33383b = str;
        this.f33384c = dateFormat;
        this.f33382a = textInputLayout;
        this.f33385d = calendarConstraints;
        this.f33386e = textInputLayout.getContext().getString(AbstractC17643k.f51163J);
        this.f33387f = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC10892e.m38696b(this.f33378a, str);
            }
        };
    }

    /* renamed from: a */
    public static /* synthetic */ void m38695a(AbstractC10892e abstractC10892e, long j11) {
        abstractC10892e.getClass();
        abstractC10892e.f33382a.setError(String.format(abstractC10892e.f33386e, abstractC10892e.m38699g(AbstractC10896i.m38705c(j11))));
        abstractC10892e.mo38679d();
    }

    /* renamed from: b */
    public static /* synthetic */ void m38696b(AbstractC10892e abstractC10892e, String str) {
        TextInputLayout textInputLayout = abstractC10892e.f33382a;
        DateFormat dateFormat = abstractC10892e.f33384c;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(AbstractC17643k.f51157D) + "\n" + String.format(context.getString(AbstractC17643k.f51159F), abstractC10892e.m38699g(str)) + "\n" + String.format(context.getString(AbstractC17643k.f51158E), abstractC10892e.m38699g(dateFormat.format(new Date(AbstractC10907t.m38767p().getTimeInMillis())))));
        abstractC10892e.mo38679d();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f33383b.length() && editable.length() >= this.f33389h) {
            char cCharAt = this.f33383b.charAt(editable.length());
            if (Character.isDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.AbstractC10967y, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f33389h = charSequence.length();
    }

    /* renamed from: c */
    public final Runnable m38697c(final long j11) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC10892e.m38695a(this.f33380a, j11);
            }
        };
    }

    /* renamed from: d */
    public abstract void mo38679d();

    /* renamed from: e */
    public abstract void mo38680e(Long l11);

    /* renamed from: f */
    public void m38698f(View view, Runnable runnable) {
        view.post(runnable);
    }

    /* renamed from: g */
    public final String m38699g(String str) {
        return str.replace(' ', Typography.nbsp);
    }

    @Override // com.google.android.material.internal.AbstractC10967y, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) throws ParseException {
        this.f33382a.removeCallbacks(this.f33387f);
        this.f33382a.removeCallbacks(this.f33388g);
        this.f33382a.setError(null);
        mo38680e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f33383b.length()) {
            return;
        }
        try {
            Date date = this.f33384c.parse(charSequence.toString());
            this.f33382a.setError(null);
            long time = date.getTime();
            if (this.f33385d.m38561g().mo38569v0(time) && this.f33385d.m38568n(time)) {
                mo38680e(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableM38697c = m38697c(time);
            this.f33388g = runnableM38697c;
            m38698f(this.f33382a, runnableM38697c);
        } catch (ParseException unused) {
            m38698f(this.f33382a, this.f33387f);
        }
    }
}
