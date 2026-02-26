package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.SubMenuC0552k;
import com.google.android.material.badge.AbstractC10792a;
import com.google.android.material.internal.ParcelableSparseArray;

/* loaded from: classes.dex */
public class NavigationBarPresenter implements InterfaceC0549h {

    /* renamed from: a */
    public C0545d f33842a;

    /* renamed from: b */
    public AbstractC10983e f33843b;

    /* renamed from: c */
    public boolean f33844c = false;

    /* renamed from: d */
    public int f33845d;

    /* loaded from: classes5.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10969a();

        /* renamed from: a */
        public int f33846a;

        /* renamed from: b */
        public ParcelableSparseArray f33847b;

        /* renamed from: com.google.android.material.navigation.NavigationBarPresenter$SavedState$a */
        public class C10969a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f33846a);
            parcel.writeParcelable(this.f33847b, 0);
        }

        public SavedState(Parcel parcel) {
            this.f33846a = parcel.readInt();
            this.f33847b = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: a */
    public void mo1647a(C0545d c0545d, boolean z11) {
    }

    /* renamed from: b */
    public void m39248b(int i11) {
        this.f33845d = i11;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: c */
    public boolean mo1676c(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    /* renamed from: d */
    public void m39249d(AbstractC10983e abstractC10983e) {
        this.f33843b = abstractC10983e;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: f */
    public void mo1651f(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f33843b.tryRestoreSelectedItemId(savedState.f33846a);
            this.f33843b.restoreBadgeDrawables(AbstractC10792a.m38018b(this.f33843b.getContext(), savedState.f33847b));
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: g */
    public boolean mo1652g(SubMenuC0552k subMenuC0552k) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    public int getId() {
        return this.f33845d;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: h */
    public Parcelable mo1653h() {
        SavedState savedState = new SavedState();
        savedState.f33846a = this.f33843b.getSelectedItemId();
        savedState.f33847b = AbstractC10792a.m38019c(this.f33843b.getBadgeDrawables());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: i */
    public void mo1654i(boolean z11) {
        if (this.f33844c) {
            return;
        }
        if (z11) {
            this.f33843b.buildMenuView();
        } else {
            this.f33843b.updateMenuView();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: j */
    public boolean mo1655j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: k */
    public boolean mo1678k(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: l */
    public void mo1679l(Context context, C0545d c0545d) {
        this.f33842a = c0545d;
        this.f33843b.initialize(c0545d);
    }

    /* renamed from: m */
    public void m39250m(boolean z11) {
        this.f33844c = z11;
    }
}
