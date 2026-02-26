package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import k10.AbstractC17641i;
import k10.AbstractC17643k;

/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes5.dex */
public class C10897j extends BaseAdapter {

    /* renamed from: d */
    public static final int f33392d;

    /* renamed from: a */
    public final Calendar f33393a;

    /* renamed from: b */
    public final int f33394b;

    /* renamed from: c */
    public final int f33395c;

    static {
        f33392d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C10897j() {
        Calendar calendarM38769r = AbstractC10907t.m38769r();
        this.f33393a = calendarM38769r;
        this.f33394b = calendarM38769r.getMaximum(7);
        this.f33395c = calendarM38769r.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i11) {
        if (i11 >= this.f33394b) {
            return null;
        }
        return Integer.valueOf(m38721b(i11));
    }

    /* renamed from: b */
    public final int m38721b(int i11) {
        int i12 = i11 + this.f33395c;
        int i13 = this.f33394b;
        return i12 > i13 ? i12 - i13 : i12;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f33394b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC17641i.f51149w, viewGroup, false);
        }
        this.f33393a.set(7, m38721b(i11));
        textView.setText(this.f33393a.getDisplayName(7, f33392d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(AbstractC17643k.f51155B), this.f33393a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C10897j(int i11) {
        Calendar calendarM38769r = AbstractC10907t.m38769r();
        this.f33393a = calendarM38769r;
        this.f33394b = calendarM38769r.getMaximum(7);
        this.f33395c = i11;
    }
}
