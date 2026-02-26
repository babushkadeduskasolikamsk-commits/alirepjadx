package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import k10.AbstractC17639g;
import k10.AbstractC17641i;

/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes5.dex */
public class C10901n extends RecyclerView.Adapter {

    /* renamed from: d */
    public final CalendarConstraints f33409d;

    /* renamed from: e */
    public final DateSelector f33410e;

    /* renamed from: f */
    public final DayViewDecorator f33411f;

    /* renamed from: g */
    public final MaterialCalendar.InterfaceC10876l f33412g;

    /* renamed from: h */
    public final int f33413h;

    /* renamed from: com.google.android.material.datepicker.n$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ MaterialCalendarGridView f33414a;

        public a(MaterialCalendarGridView materialCalendarGridView) {
            this.f33414a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            if (this.f33414a.getAdapter().m38740r(i11)) {
                C10901n.this.f33412g.mo38624a(this.f33414a.getAdapter().getItem(i11).longValue());
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.n$b */
    public static class b extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final TextView f33416u;

        /* renamed from: v */
        public final MaterialCalendarGridView f33417v;

        public b(LinearLayout linearLayout, boolean z11) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(AbstractC17639g.f51109w);
            this.f33416u = textView;
            ViewCompat.m7198B0(textView, true);
            this.f33417v = (MaterialCalendarGridView) linearLayout.findViewById(AbstractC17639g.f51101s);
            if (z11) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public C10901n(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, MaterialCalendar.InterfaceC10876l interfaceC10876l) {
        Month monthM38566l = calendarConstraints.m38566l();
        Month monthM38562h = calendarConstraints.m38562h();
        Month monthM38565k = calendarConstraints.m38565k();
        if (monthM38566l.compareTo(monthM38565k) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthM38565k.compareTo(monthM38562h) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f33413h = (C10900m.f33401g * MaterialCalendar.m38608b5(context)) + (MaterialDatePicker.m38639t5(context) ? MaterialCalendar.m38608b5(context) : 0);
        this.f33409d = calendarConstraints;
        this.f33410e = dateSelector;
        this.f33411f = dayViewDecorator;
        this.f33412g = interfaceC10876l;
        m11879G(true);
    }

    /* renamed from: K */
    public Month m38742K(int i11) {
        return this.f33409d.m38566l().m38664n(i11);
    }

    /* renamed from: L */
    public CharSequence m38743L(int i11) {
        return m38742K(i11).m38662l();
    }

    /* renamed from: M */
    public int m38744M(Month month) {
        return this.f33409d.m38566l().m38665o(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public void mo11318x(b bVar, int i11) {
        Month monthM38664n = this.f33409d.m38566l().m38664n(i11);
        bVar.f33416u.setText(monthM38664n.m38662l());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f33417v.findViewById(AbstractC17639g.f51101s);
        if (materialCalendarGridView.getAdapter() == null || !monthM38664n.equals(materialCalendarGridView.getAdapter().f33403a)) {
            C10900m c10900m = new C10900m(monthM38664n, this.f33410e, this.f33409d, this.f33411f);
            materialCalendarGridView.setNumColumns(monthM38664n.f33338d);
            materialCalendarGridView.setAdapter((ListAdapter) c10900m);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m38739q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public b mo11319z(ViewGroup viewGroup, int i11) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC17641i.f51151y, viewGroup, false);
        if (!MaterialDatePicker.m38639t5(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C2571m(-1, this.f33413h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f33409d.m38564j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: h */
    public long mo11123h(int i11) {
        return this.f33409d.m38566l().m38664n(i11).m38663m();
    }
}
