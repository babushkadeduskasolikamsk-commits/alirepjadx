package com.alibaba.felin.core.scrollviewplus;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

/* loaded from: classes4.dex */
public class ObservableWebView extends WebView {

    /* renamed from: a */
    public int f15045a;

    /* renamed from: b */
    public int f15046b;

    /* renamed from: c */
    public ViewGroup f15047c;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4358a();

        /* renamed from: a */
        public int f15048a;

        /* renamed from: b */
        public int f15049b;

        /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableWebView$SavedState$a */
        public static class C4358a implements Parcelable.Creator {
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

        public /* synthetic */ SavedState(Parcel parcel, RunnableC4359a runnableC4359a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f15048a);
            parcel.writeInt(this.f15049b);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f15048a = parcel.readInt();
            this.f15049b = parcel.readInt();
        }
    }

    /* renamed from: com.alibaba.felin.core.scrollviewplus.ObservableWebView$a */
    public class RunnableC4359a implements Runnable {
    }

    public ObservableWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    public int getCurrentScrollY() {
        return this.f15046b;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.f15045a = savedState.f15048a;
        this.f15046b = savedState.f15049b;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15048a = this.f15045a;
        savedState.f15049b = this.f15046b;
        return savedState;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollViewCallbacks(InterfaceC4361a interfaceC4361a) {
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
        this.f15047c = viewGroup;
    }
}
