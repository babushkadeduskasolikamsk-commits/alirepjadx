package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.util.C1610e;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10946e0;
import java.util.Calendar;
import java.util.Iterator;
import k10.AbstractC17639g;
import p007a3.C0105y;

/* loaded from: classes5.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: a */
    public final Calendar f33292a;

    /* renamed from: b */
    public final boolean f33293b;

    /* renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    public class C10877a extends C1665a {
        public C10877a() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m335q0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public static int m38625d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* renamed from: e */
    public static boolean m38626e(Long l11, Long l12, Long l13, Long l14) {
        return l11 == null || l12 == null || l13 == null || l14 == null || l13.longValue() > l12.longValue() || l14.longValue() < l11.longValue();
    }

    /* renamed from: a */
    public final void m38627a(int i11, Rect rect) {
        if (i11 == 33) {
            setSelection(getAdapter().m38735m());
        } else if (i11 == 130) {
            setSelection(getAdapter().m38724b());
        } else {
            super.onFocusChanged(true, i11, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C10900m getAdapter() {
        return (C10900m) super.getAdapter();
    }

    /* renamed from: c */
    public final View m38629c(int i11) {
        return getChildAt(i11 - getFirstVisiblePosition());
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iM38723a;
        int iM38625d;
        int iM38723a2;
        int iM38625d2;
        int i11;
        int width;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C10900m adapter = materialCalendarGridView.getAdapter();
        DateSelector dateSelector = adapter.f33404b;
        C10889b c10889b = adapter.f33406d;
        int iMax = Math.max(adapter.m38724b(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(adapter.m38735m(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        Iterator it = dateSelector.mo38583W0().iterator();
        while (it.hasNext()) {
            C1610e c1610e = (C1610e) it.next();
            Object obj = c1610e.f6275a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (c1610e.f6276b != null) {
                Long l11 = (Long) obj;
                long jLongValue = l11.longValue();
                Long l12 = (Long) c1610e.f6276b;
                long jLongValue2 = l12.longValue();
                if (!m38626e(item, item2, l11, l12)) {
                    boolean zM39128o = AbstractC10946e0.m39128o(materialCalendarGridView);
                    if (jLongValue < item.longValue()) {
                        iM38625d = adapter.m38730h(iMax) ? 0 : !zM39128o ? materialCalendarGridView.m38629c(iMax - 1).getRight() : materialCalendarGridView.m38629c(iMax - 1).getLeft();
                        iM38723a = iMax;
                    } else {
                        materialCalendarGridView.f33292a.setTimeInMillis(jLongValue);
                        iM38723a = adapter.m38723a(materialCalendarGridView.f33292a.get(5));
                        iM38625d = m38625d(materialCalendarGridView.m38629c(iM38723a));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iM38625d2 = adapter.m38731i(iMin) ? materialCalendarGridView.getWidth() : !zM39128o ? materialCalendarGridView.m38629c(iMin).getRight() : materialCalendarGridView.m38629c(iMin).getLeft();
                        iM38723a2 = iMin;
                    } else {
                        materialCalendarGridView.f33292a.setTimeInMillis(jLongValue2);
                        iM38723a2 = adapter.m38723a(materialCalendarGridView.f33292a.get(5));
                        iM38625d2 = m38625d(materialCalendarGridView.m38629c(iM38723a2));
                    }
                    int itemId = (int) adapter.getItemId(iM38723a);
                    int i12 = iMax;
                    int i13 = iMin;
                    int itemId2 = (int) adapter.getItemId(iM38723a2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        C10900m c10900m = adapter;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View viewM38629c = materialCalendarGridView.m38629c(numColumns);
                        int top = viewM38629c.getTop() + c10889b.f33370a.m38692c();
                        Iterator it2 = it;
                        int bottom = viewM38629c.getBottom() - c10889b.f33370a.m38691b();
                        if (zM39128o) {
                            int i14 = iM38723a2 > numColumns2 ? 0 : iM38625d2;
                            int width2 = numColumns > iM38723a ? getWidth() : iM38625d;
                            i11 = i14;
                            width = width2;
                        } else {
                            i11 = numColumns > iM38723a ? 0 : iM38625d;
                            width = iM38723a2 > numColumns2 ? getWidth() : iM38625d2;
                        }
                        canvas.drawRect(i11, top, width, bottom, c10889b.f33377h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = c10900m;
                        it = it2;
                    }
                    materialCalendarGridView = this;
                    iMax = i12;
                    iMin = i13;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z11, int i11, Rect rect) {
        if (z11) {
            m38627a(i11, rect);
        } else {
            super.onFocusChanged(false, i11, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (!super.onKeyDown(i11, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().m38724b()) {
            return true;
        }
        if (19 != i11) {
            return false;
        }
        setSelection(getAdapter().m38724b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i11, int i12) {
        if (!this.f33293b) {
            super.onMeasure(i11, i12);
            return;
        }
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i11) {
        if (i11 < getAdapter().m38724b()) {
            super.setSelection(getAdapter().m38724b());
        } else {
            super.setSelection(i11);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33292a = AbstractC10907t.m38769r();
        if (MaterialDatePicker.m38639t5(getContext())) {
            setNextFocusLeftId(AbstractC17639g.f51065a);
            setNextFocusRightId(AbstractC17639g.f51071d);
        }
        this.f33293b = MaterialDatePicker.m38641v5(getContext());
        ViewCompat.m7196A0(this, new C10877a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C10900m)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C10900m.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
