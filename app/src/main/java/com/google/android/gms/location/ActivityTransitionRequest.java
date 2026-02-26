package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3565w;
import c10.C3566x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new C3566x();

    /* renamed from: e */
    public static final Comparator f31276e = new C3565w();

    /* renamed from: a */
    public final List f31277a;

    /* renamed from: b */
    public final String f31278b;

    /* renamed from: c */
    public final List f31279c;

    /* renamed from: d */
    public String f31280d;

    public ActivityTransitionRequest(List list, String str, List list2, String str2) {
        AbstractC13910m.m49336m(list, "transitions can't be null");
        AbstractC13910m.m49325b(list.size() > 0, "transitions can't be empty.");
        AbstractC13910m.m49335l(list);
        TreeSet treeSet = new TreeSet(f31276e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActivityTransition activityTransition = (ActivityTransition) it.next();
            AbstractC13910m.m49325b(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f31277a = Collections.unmodifiableList(list);
        this.f31278b = str;
        this.f31279c = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f31280d = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (AbstractC13904k.m49313a(this.f31277a, activityTransitionRequest.f31277a) && AbstractC13904k.m49313a(this.f31278b, activityTransitionRequest.f31278b) && AbstractC13904k.m49313a(this.f31280d, activityTransitionRequest.f31280d) && AbstractC13904k.m49313a(this.f31279c, activityTransitionRequest.f31279c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f31277a.hashCode() * 31;
        String str = this.f31278b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.f31279c;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f31280d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ActivityTransitionRequest [mTransitions=" + String.valueOf(this.f31277a) + ", mTag='" + this.f31278b + "', mClients=" + String.valueOf(this.f31279c) + ", mAttributionTag=" + this.f31280d + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, this.f31277a, false);
        AbstractC14106a.m49853v(parcel, 2, this.f31278b, false);
        AbstractC14106a.m49857z(parcel, 3, this.f31279c, false);
        AbstractC14106a.m49853v(parcel, 4, this.f31280d, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
