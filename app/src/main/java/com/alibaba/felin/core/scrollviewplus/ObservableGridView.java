package com.alibaba.felin.core.scrollviewplus;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.GridView;

/* loaded from: classes4.dex */
public class ObservableGridView extends GridView {

    /* renamed from: a */
    public int f14993a;

    /* renamed from: b */
    public int f14994b;

    /* renamed from: c */
    public int f14995c;

    /* renamed from: d */
    public int f14996d;

    /* renamed from: e */
    public int f14997e;

    /* renamed from: f */
    public SparseIntArray f14998f;

    /* renamed from: g */
    public ViewGroup f14999g;

    /* renamed from: h */
    public AbsListView.OnScrollListener f15000h;

    /* renamed from: i */
    public AbsListView.OnScrollListener f15001i;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4349a();

        /* renamed from: a */
        public int f15002a;

        /* renamed from: b */
        public int f15003b;

        /* renamed from: c */
        public int f15004c;

        /* renamed from: d */
        public int f15005d;

        /* renamed from: e */
        public int f15006e;

        /* renamed from: f */
        public SparseIntArray f15007f;

        /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableGridView$SavedState$a */
        public static class C4349a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C4350a c4350a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f15002a);
            parcel.writeInt(this.f15003b);
            parcel.writeInt(this.f15004c);
            parcel.writeInt(this.f15005d);
            parcel.writeInt(this.f15006e);
            SparseIntArray sparseIntArray = this.f15007f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    parcel.writeInt(this.f15007f.keyAt(i12));
                    parcel.writeInt(this.f15007f.valueAt(i12));
                }
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f15003b = -1;
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f15003b = -1;
            this.f15002a = parcel.readInt();
            this.f15003b = parcel.readInt();
            this.f15004c = parcel.readInt();
            this.f15005d = parcel.readInt();
            this.f15006e = parcel.readInt();
            this.f15007f = new SparseIntArray();
            int i11 = parcel.readInt();
            if (i11 > 0) {
                for (int i12 = 0; i12 < i11; i12++) {
                    this.f15007f.put(parcel.readInt(), parcel.readInt());
                }
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableGridView$a */
    public class C4350a implements AbsListView.OnScrollListener {
        public C4350a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            if (ObservableGridView.this.f15000h != null) {
                ObservableGridView.this.f15000h.onScroll(absListView, i11, i12, i13);
            }
            ObservableGridView.this.m18271d();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (ObservableGridView.this.f15000h != null) {
                ObservableGridView.this.f15000h.onScrollStateChanged(absListView, i11);
            }
        }
    }

    public ObservableGridView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14994b = -1;
        this.f15001i = new C4350a();
        m18270c();
    }

    @SuppressLint({"NewApi"})
    private int getNumColumnsCompat() {
        return getNumColumns();
    }

    /* renamed from: c */
    public final void m18270c() {
        this.f14998f = new SparseIntArray();
        super.setOnScrollListener(this.f15001i);
    }

    /* renamed from: d */
    public final void m18271d() {
    }

    public int getCurrentScrollY() {
        return this.f14997e;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f14993a = savedState.f15002a;
        this.f14994b = savedState.f15003b;
        this.f14995c = savedState.f15004c;
        this.f14996d = savedState.f15005d;
        this.f14997e = savedState.f15006e;
        this.f14998f = savedState.f15007f;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15002a = this.f14993a;
        savedState.f15003b = this.f14994b;
        savedState.f15004c = this.f14995c;
        savedState.f15005d = this.f14996d;
        savedState.f15006e = this.f14997e;
        savedState.f15007f = this.f14998f;
        return savedState;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f15000h = onScrollListener;
    }

    public void setScrollViewCallbacks(InterfaceC4361a interfaceC4361a) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
        this.f14999g = viewGroup;
    }
}
