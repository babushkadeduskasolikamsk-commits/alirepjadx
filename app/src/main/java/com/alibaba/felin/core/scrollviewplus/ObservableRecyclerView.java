package com.alibaba.felin.core.scrollviewplus;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.felin.core.recycler.ExtendedRecyclerView;

/* loaded from: classes4.dex */
public class ObservableRecyclerView extends ExtendedRecyclerView {

    /* renamed from: h1 */
    public int f15025h1;

    /* renamed from: i1 */
    public int f15026i1;

    /* renamed from: j1 */
    public int f15027j1;

    /* renamed from: k1 */
    public int f15028k1;

    /* renamed from: l1 */
    public int f15029l1;

    /* renamed from: m1 */
    public SparseIntArray f15030m1;

    /* renamed from: n1 */
    public ViewGroup f15031n1;

    public static class SavedState implements Parcelable {

        /* renamed from: a */
        public int f15033a;

        /* renamed from: b */
        public int f15034b;

        /* renamed from: c */
        public int f15035c;

        /* renamed from: d */
        public int f15036d;

        /* renamed from: e */
        public int f15037e;

        /* renamed from: f */
        public SparseIntArray f15038f;

        /* renamed from: g */
        public Parcelable f15039g;

        /* renamed from: h */
        public static final SavedState f15032h = new SavedState() { // from class: com.alibaba.felin.core.scrollviewplus.ObservableRecyclerView.SavedState.1
        };
        public static final Parcelable.Creator<SavedState> CREATOR = new C4354a();

        /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableRecyclerView$SavedState$a */
        public static class C4354a implements Parcelable.Creator {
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

        public /* synthetic */ SavedState(Parcel parcel, RunnableC4355a runnableC4355a) {
            this(parcel);
        }

        /* renamed from: a */
        public Parcelable m18281a() {
            return this.f15039g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeParcelable(this.f15039g, i11);
            parcel.writeInt(this.f15033a);
            parcel.writeInt(this.f15034b);
            parcel.writeInt(this.f15035c);
            parcel.writeInt(this.f15036d);
            parcel.writeInt(this.f15037e);
            SparseIntArray sparseIntArray = this.f15038f;
            int size = sparseIntArray == null ? 0 : sparseIntArray.size();
            parcel.writeInt(size);
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    parcel.writeInt(this.f15038f.keyAt(i12));
                    parcel.writeInt(this.f15038f.valueAt(i12));
                }
            }
        }

        public /* synthetic */ SavedState(RunnableC4355a runnableC4355a) {
            this();
        }

        private SavedState() {
            this.f15034b = -1;
            this.f15039g = null;
        }

        public SavedState(Parcelable parcelable) {
            this.f15034b = -1;
            this.f15039g = parcelable == f15032h ? null : parcelable;
        }

        public SavedState(Parcel parcel) {
            this.f15034b = -1;
            Parcelable parcelable = parcel.readParcelable(RecyclerView.class.getClassLoader());
            this.f15039g = parcelable == null ? f15032h : parcelable;
            this.f15033a = parcel.readInt();
            this.f15034b = parcel.readInt();
            this.f15035c = parcel.readInt();
            this.f15036d = parcel.readInt();
            this.f15037e = parcel.readInt();
            this.f15038f = new SparseIntArray();
            int i11 = parcel.readInt();
            if (i11 > 0) {
                for (int i12 = 0; i12 < i11; i12++) {
                    this.f15038f.put(parcel.readInt(), parcel.readInt());
                }
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableRecyclerView$a */
    public class RunnableC4355a implements Runnable {
    }

    public ObservableRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15026i1 = -1;
        m18280M1();
    }

    /* renamed from: M1 */
    private void m18280M1() {
        this.f15030m1 = new SparseIntArray();
    }

    public int getCurrentScrollY() {
        return this.f15029l1;
    }

    @Override // com.alibaba.felin.core.recycler.ExtendedRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f15025h1 = savedState.f15033a;
        this.f15026i1 = savedState.f15034b;
        this.f15027j1 = savedState.f15035c;
        this.f15028k1 = savedState.f15036d;
        this.f15029l1 = savedState.f15037e;
        this.f15030m1 = savedState.f15038f;
        super.onRestoreInstanceState(savedState.m18281a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15033a = this.f15025h1;
        savedState.f15034b = this.f15026i1;
        savedState.f15035c = this.f15027j1;
        savedState.f15036d = this.f15028k1;
        savedState.f15037e = this.f15029l1;
        savedState.f15038f = this.f15030m1;
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
    }

    @Override // com.alibaba.felin.core.recycler.ExtendedRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollViewCallbacks(InterfaceC4361a interfaceC4361a) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
        this.f15031n1 = viewGroup;
    }
}
