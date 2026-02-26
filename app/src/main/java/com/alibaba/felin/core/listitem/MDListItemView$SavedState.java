package com.alibaba.felin.core.listitem;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: classes4.dex */
class MDListItemView$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<MDListItemView$SavedState> CREATOR = new C4304a();

    /* renamed from: a */
    public int f14761a;

    /* renamed from: b */
    public int f14762b;

    /* renamed from: c */
    public int f14763c;

    /* renamed from: d */
    public int f14764d;

    /* renamed from: e */
    public String f14765e;

    /* renamed from: f */
    public String f14766f;

    /* renamed from: g */
    public boolean f14767g;

    /* renamed from: h */
    public boolean f14768h;

    /* renamed from: i */
    public int f14769i;

    /* renamed from: j */
    public int f14770j;

    /* renamed from: k */
    public int f14771k;

    /* renamed from: l */
    public int f14772l;

    /* renamed from: com.alibaba.felin.core.listitem.MDListItemView$SavedState$a */
    public static class C4304a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MDListItemView$SavedState createFromParcel(Parcel parcel) {
            return new MDListItemView$SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MDListItemView$SavedState[] newArray(int i11) {
            return new MDListItemView$SavedState[i11];
        }
    }

    public /* synthetic */ MDListItemView$SavedState(Parcel parcel, AbstractC4305a abstractC4305a) {
        this(parcel);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f14761a);
        parcel.writeInt(this.f14762b);
        parcel.writeInt(this.f14763c);
        parcel.writeInt(this.f14764d);
        parcel.writeString(this.f14765e);
        parcel.writeString(this.f14766f);
        parcel.writeInt(this.f14767g ? 1 : 0);
        parcel.writeInt(this.f14768h ? 1 : 0);
        parcel.writeInt(this.f14769i);
        parcel.writeInt(this.f14770j);
        parcel.writeInt(this.f14771k);
        parcel.writeInt(this.f14772l);
    }

    public MDListItemView$SavedState(Parcel parcel) {
        super(parcel);
        this.f14761a = parcel.readInt();
        this.f14762b = parcel.readInt();
        this.f14763c = parcel.readInt();
        this.f14764d = parcel.readInt();
        this.f14765e = parcel.readString();
        this.f14766f = parcel.readString();
        this.f14767g = parcel.readInt() == 1;
        this.f14768h = parcel.readInt() == 1;
        this.f14769i = parcel.readInt();
        this.f14770j = parcel.readInt();
        this.f14771k = parcel.readInt();
        this.f14772l = parcel.readInt();
    }
}
