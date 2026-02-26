package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import k10.AbstractC17641i;

/* renamed from: com.google.android.material.datepicker.u */
/* loaded from: classes5.dex */
public class C10908u extends RecyclerView.Adapter {

    /* renamed from: d */
    public final MaterialCalendar f33424d;

    /* renamed from: com.google.android.material.datepicker.u$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f33425a;

        public a(int i11) {
            this.f33425a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C10908u.this.f33424d.m38620g5(C10908u.this.f33424d.m38614X4().m38560f(Month.m38655b(this.f33425a, C10908u.this.f33424d.m38616Z4().f33336b)));
            C10908u.this.f33424d.m38621h5(MaterialCalendar.CalendarSelector.DAY);
        }
    }

    /* renamed from: com.google.android.material.datepicker.u$b */
    public static class b extends RecyclerView.AbstractC2584z {

        /* renamed from: u */
        public final TextView f33427u;

        public b(TextView textView) {
            super(textView);
            this.f33427u = textView;
        }
    }

    public C10908u(MaterialCalendar materialCalendar) {
        this.f33424d = materialCalendar;
    }

    /* renamed from: K */
    public final View.OnClickListener m38776K(int i11) {
        return new a(i11);
    }

    /* renamed from: L */
    public int m38777L(int i11) {
        return i11 - this.f33424d.m38614X4().m38566l().f33337c;
    }

    /* renamed from: M */
    public int m38778M(int i11) {
        return this.f33424d.m38614X4().m38566l().f33337c + i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public void mo11318x(b bVar, int i11) {
        int iM38778M = m38778M(i11);
        bVar.f33427u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM38778M)));
        TextView textView = bVar.f33427u;
        textView.setContentDescription(AbstractC10896i.m38713k(textView.getContext(), iM38778M));
        C10889b c10889bM38615Y4 = this.f33424d.m38615Y4();
        Calendar calendarM38767p = AbstractC10907t.m38767p();
        C10888a c10888a = calendarM38767p.get(1) == iM38778M ? c10889bM38615Y4.f33375f : c10889bM38615Y4.f33373d;
        Iterator it = this.f33424d.m38617a5().mo38580K1().iterator();
        while (it.hasNext()) {
            calendarM38767p.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarM38767p.get(1) == iM38778M) {
                c10888a = c10889bM38615Y4.f33374e;
            }
        }
        c10888a.m38693d(bVar.f33427u);
        bVar.f33427u.setOnClickListener(m38776K(iM38778M));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public b mo11319z(ViewGroup viewGroup, int i11) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC17641i.f51117A, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f33424d.m38614X4().m38567m();
    }
}
