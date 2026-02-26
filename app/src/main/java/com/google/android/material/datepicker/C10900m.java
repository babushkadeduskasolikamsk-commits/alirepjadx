package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.util.C1610e;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes5.dex */
public class C10900m extends BaseAdapter {

    /* renamed from: g */
    public static final int f33401g = AbstractC10907t.m38769r().getMaximum(4);

    /* renamed from: h */
    public static final int f33402h = (AbstractC10907t.m38769r().getMaximum(5) + AbstractC10907t.m38769r().getMaximum(7)) - 1;

    /* renamed from: a */
    public final Month f33403a;

    /* renamed from: b */
    public final DateSelector f33404b;

    /* renamed from: c */
    public Collection f33405c;

    /* renamed from: d */
    public C10889b f33406d;

    /* renamed from: e */
    public final CalendarConstraints f33407e;

    /* renamed from: f */
    public final DayViewDecorator f33408f;

    public C10900m(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f33403a = month;
        this.f33404b = dateSelector;
        this.f33407e = calendarConstraints;
        this.f33408f = dayViewDecorator;
        this.f33405c = dateSelector.mo38580K1();
    }

    /* renamed from: a */
    public int m38723a(int i11) {
        return m38724b() + (i11 - 1);
    }

    /* renamed from: b */
    public int m38724b() {
        return this.f33403a.m38659i(this.f33407e.m38563i());
    }

    /* renamed from: c */
    public final String m38725c(Context context, long j11) {
        return AbstractC10896i.m38707e(context, j11, m38734l(j11), m38733k(j11), m38729g(j11));
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i11) {
        if (i11 < m38724b() || i11 > m38735m()) {
            return null;
        }
        return Long.valueOf(this.f33403a.m38660j(m38736n(i11)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.m38728f(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = k10.AbstractC17641i.f51148v
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.m38724b()
            int r7 = r6 - r7
            if (r7 < 0) goto L54
            com.google.android.material.datepicker.Month r8 = r5.f33403a
            int r2 = r8.f33339e
            if (r7 < r2) goto L2d
            goto L54
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r4[r1] = r3
            java.lang.String r3 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r3, r4)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L5d
        L54:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L5d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L64
            return r0
        L64:
            long r1 = r6.longValue()
            r5.m38737o(r0, r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C10900m.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    /* renamed from: f */
    public final void m38728f(Context context) {
        if (this.f33406d == null) {
            this.f33406d = new C10889b(context);
        }
    }

    /* renamed from: g */
    public boolean m38729g(long j11) {
        Iterator it = this.f33404b.mo38583W0().iterator();
        while (it.hasNext()) {
            Object obj = ((C1610e) it.next()).f6276b;
            if (obj != null && ((Long) obj).longValue() == j11) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f33402h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11 / this.f33403a.f33338d;
    }

    /* renamed from: h */
    public boolean m38730h(int i11) {
        return i11 % this.f33403a.f33338d == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* renamed from: i */
    public boolean m38731i(int i11) {
        return (i11 + 1) % this.f33403a.f33338d == 0;
    }

    /* renamed from: j */
    public final boolean m38732j(long j11) {
        Iterator it = this.f33404b.mo38580K1().iterator();
        while (it.hasNext()) {
            if (AbstractC10907t.m38752a(j11) == AbstractC10907t.m38752a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public boolean m38733k(long j11) {
        Iterator it = this.f33404b.mo38583W0().iterator();
        while (it.hasNext()) {
            Object obj = ((C1610e) it.next()).f6275a;
            if (obj != null && ((Long) obj).longValue() == j11) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public final boolean m38734l(long j11) {
        return AbstractC10907t.m38767p().getTimeInMillis() == j11;
    }

    /* renamed from: m */
    public int m38735m() {
        return (m38724b() + this.f33403a.f33339e) - 1;
    }

    /* renamed from: n */
    public int m38736n(int i11) {
        return (i11 - m38724b()) + 1;
    }

    /* renamed from: o */
    public final void m38737o(TextView textView, long j11, int i11) {
        C10888a c10888a;
        boolean z11;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strM38725c = m38725c(context, j11);
        textView.setContentDescription(strM38725c);
        boolean zMo38569v0 = this.f33407e.m38561g().mo38569v0(j11);
        if (zMo38569v0) {
            textView.setEnabled(true);
            boolean zM38732j = m38732j(j11);
            textView.setSelected(zM38732j);
            c10888a = zM38732j ? this.f33406d.f33371b : m38734l(j11) ? this.f33406d.f33372c : this.f33406d.f33370a;
            z11 = zM38732j;
        } else {
            textView.setEnabled(false);
            c10888a = this.f33406d.f33376g;
            z11 = false;
        }
        DayViewDecorator dayViewDecorator = this.f33408f;
        if (dayViewDecorator == null || i11 == -1) {
            c10888a.m38693d(textView);
            return;
        }
        Month month = this.f33403a;
        int i12 = month.f33337c;
        int i13 = month.f33336b;
        c10888a.m38694e(textView, dayViewDecorator.m38593a(context, i12, i13, i11, zMo38569v0, z11), this.f33408f.m38599g(context, i12, i13, i11, zMo38569v0, z11));
        textView.setCompoundDrawables(this.f33408f.m38595c(context, i12, i13, i11, zMo38569v0, z11), this.f33408f.m38597e(context, i12, i13, i11, zMo38569v0, z11), this.f33408f.m38596d(context, i12, i13, i11, zMo38569v0, z11), this.f33408f.m38594b(context, i12, i13, i11, zMo38569v0, z11));
        textView.setContentDescription(this.f33408f.m38598f(context, i12, i13, i11, zMo38569v0, z11, strM38725c));
    }

    /* renamed from: p */
    public final void m38738p(MaterialCalendarGridView materialCalendarGridView, long j11) {
        if (Month.m38656c(j11).equals(this.f33403a)) {
            int iM38661k = this.f33403a.m38661k(j11);
            m38737o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m38723a(iM38661k) - materialCalendarGridView.getFirstVisiblePosition()), j11, iM38661k);
        }
    }

    /* renamed from: q */
    public void m38739q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f33405c.iterator();
        while (it.hasNext()) {
            m38738p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.f33404b;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.mo38580K1().iterator();
            while (it2.hasNext()) {
                m38738p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f33405c = this.f33404b.mo38580K1();
        }
    }

    /* renamed from: r */
    public boolean m38740r(int i11) {
        return i11 >= m38724b() && i11 <= m38735m();
    }
}
