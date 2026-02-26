package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import p263ha.AbstractC15075b;

/* loaded from: classes4.dex */
public class MaterialDesignQuickScroller extends View {

    /* renamed from: a */
    public boolean f14967a;

    /* renamed from: b */
    public AlphaAnimation f14968b;

    /* renamed from: c */
    public AlphaAnimation f14969c;

    /* renamed from: d */
    public TextView f14970d;

    /* renamed from: e */
    public ListView f14971e;

    /* renamed from: f */
    public int f14972f;

    /* renamed from: g */
    public int f14973g;

    /* renamed from: h */
    public boolean f14974h;

    /* renamed from: i */
    public View f14975i;

    public MaterialDesignQuickScroller(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14974h = false;
    }

    /* renamed from: a */
    public void m18260a(float f11) {
        int i11 = this.f14973g;
        if (i11 == 2) {
            this.f14975i.getHeight();
            throw null;
        }
        if (i11 != 1) {
            throw null;
        }
        float height = f11 - (this.f14975i.getHeight() / 2);
        if (height < 0.0f) {
            height = 0.0f;
        } else if (height > getHeight() - this.f14975i.getHeight()) {
            height = getHeight() - this.f14975i.getHeight();
        }
        AbstractC15075b.m52664a(this.f14975i, height);
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ListAdapter adapter = this.f14971e.getAdapter();
        if (adapter == null) {
            return false;
        }
        if (adapter instanceof HeaderViewListAdapter) {
            adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
        }
        int count = adapter.getCount();
        this.f14972f = count;
        if (count == 0) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    m18260a(motionEvent.getY());
                    return true;
                }
                if (actionMasked != 3) {
                    return false;
                }
            }
            throw null;
        }
        int i11 = this.f14973g;
        if (i11 == 1 || i11 == 2) {
            this.f14975i.startAnimation(this.f14968b);
            this.f14975i.setPadding(0, 0, getWidth(), 0);
        } else {
            this.f14975i.startAnimation(this.f14968b);
        }
        m18260a(motionEvent.getY());
        this.f14967a = true;
        return true;
    }

    public void setFadeDuration(long j11) {
        this.f14968b.setDuration(j11);
        this.f14969c.setDuration(j11);
    }

    public void setFixedSize(int i11) {
        this.f14970d.setEms(i11);
    }

    public void setScrollBarVisible(int i11) {
        throw null;
    }

    public void setScrollLineVisible(int i11) {
        throw null;
    }
}
