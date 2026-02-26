package com.alibaba.felin.core.scrollviewplus;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;

/* loaded from: classes4.dex */
public class ObservableListView extends ListView {

    /* renamed from: a */
    public int f15009a;

    /* renamed from: b */
    public int f15010b;

    /* renamed from: c */
    public int f15011c;

    /* renamed from: d */
    public int f15012d;

    /* renamed from: e */
    public int f15013e;

    /* renamed from: f */
    public SparseIntArray f15014f;

    /* renamed from: g */
    public ViewGroup f15015g;

    /* renamed from: h */
    public AbsListView.OnScrollListener f15016h;

    /* renamed from: i */
    public AbsListView.OnScrollListener f15017i;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4351a();

        /* renamed from: a */
        public int f15018a;

        /* renamed from: b */
        public int f15019b;

        /* renamed from: c */
        public int f15020c;

        /* renamed from: d */
        public int f15021d;

        /* renamed from: e */
        public int f15022e;

        /* renamed from: f */
        public SparseIntArray f15023f;

        /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableListView$SavedState$a */
        public static class C4351a implements Parcelable.Creator {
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

        public /* synthetic */ SavedState(Parcel parcel, C4352a c4352a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f15018a);
            parcel.writeInt(this.f15019b);
            parcel.writeInt(this.f15020c);
            parcel.writeInt(this.f15021d);
            parcel.writeInt(this.f15022e);
            SparseIntArray sparseIntArray = this.f15023f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    parcel.writeInt(this.f15023f.keyAt(i12));
                    parcel.writeInt(this.f15023f.valueAt(i12));
                }
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f15019b = -1;
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f15019b = -1;
            this.f15018a = parcel.readInt();
            this.f15019b = parcel.readInt();
            this.f15020c = parcel.readInt();
            this.f15021d = parcel.readInt();
            this.f15022e = parcel.readInt();
            this.f15023f = new SparseIntArray();
            int i11 = parcel.readInt();
            if (i11 > 0) {
                for (int i12 = 0; i12 < i11; i12++) {
                    this.f15023f.put(parcel.readInt(), parcel.readInt());
                }
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableListView$a */
    public class C4352a implements AbsListView.OnScrollListener {
        public C4352a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            if (ObservableListView.this.f15016h != null) {
                ObservableListView.this.f15016h.onScroll(absListView, i11, i12, i13);
            }
            ObservableListView.this.m18277d();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            if (ObservableListView.this.f15016h != null) {
                ObservableListView.this.f15016h.onScrollStateChanged(absListView, i11);
            }
        }
    }

    public ObservableListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15010b = -1;
        this.f15017i = new C4352a();
        m18276c();
    }

    /* renamed from: c */
    public final void m18276c() {
        this.f15014f = new SparseIntArray();
        super.setOnScrollListener(this.f15017i);
    }

    /* renamed from: d */
    public final void m18277d() {
    }

    public int getCurrentScrollY() {
        return this.f15013e;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f15009a = savedState.f15018a;
        this.f15010b = savedState.f15019b;
        this.f15011c = savedState.f15020c;
        this.f15012d = savedState.f15021d;
        this.f15013e = savedState.f15022e;
        this.f15014f = savedState.f15023f;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15018a = this.f15009a;
        savedState.f15019b = this.f15010b;
        savedState.f15020c = this.f15011c;
        savedState.f15021d = this.f15012d;
        savedState.f15022e = this.f15013e;
        savedState.f15023f = this.f15014f;
        return savedState;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f15016h = onScrollListener;
    }

    public void setScrollViewCallbacks(InterfaceC4361a interfaceC4361a) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
        this.f15015g = viewGroup;
    }
}
