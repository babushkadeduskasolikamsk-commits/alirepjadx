package com.alibaba.felin.core.pager;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: classes4.dex */
public class FelinArrowTabWidget$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<FelinArrowTabWidget$SavedState> CREATOR = new C4309a();

    /* renamed from: a */
    public int f14793a;

    /* renamed from: com.alibaba.felin.core.pager.FelinArrowTabWidget$SavedState$a */
    public static class C4309a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FelinArrowTabWidget$SavedState createFromParcel(Parcel parcel) {
            return new FelinArrowTabWidget$SavedState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FelinArrowTabWidget$SavedState[] newArray(int i11) {
            return new FelinArrowTabWidget$SavedState[i11];
        }
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f14793a);
    }

    public FelinArrowTabWidget$SavedState(Parcel parcel) {
        super(parcel);
        this.f14793a = parcel.readInt();
    }
}
