package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new C1992a();

    /* renamed from: a */
    public final List f7187a;

    /* renamed from: b */
    public final List f7188b;

    /* renamed from: androidx.fragment.app.BackStackState$a */
    public class C1992a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i11) {
            return new BackStackState[i11];
        }
    }

    public BackStackState(List list, List list2) {
        this.f7187a = list;
        this.f7188b = list2;
    }

    /* renamed from: a */
    public List m9445a(FragmentManager fragmentManager, Map map) {
        HashMap map2 = new HashMap(this.f7187a.size());
        for (String str : this.f7187a) {
            Fragment fragment = (Fragment) map.get(str);
            if (fragment != null) {
                map2.put(fragment.f7256f, fragment);
            } else {
                Bundle bundleM9990B = fragmentManager.m9702E0().m9990B(str, null);
                if (bundleM9990B != null) {
                    ClassLoader classLoader = fragmentManager.m9708G0().m10110f().getClassLoader();
                    Fragment fragmentM9852a = ((FragmentState) bundleM9990B.getParcelable("state")).m9852a(fragmentManager.m9699D0(), classLoader);
                    fragmentM9852a.f7251b = bundleM9990B;
                    if (bundleM9990B.getBundle("savedInstanceState") == null) {
                        fragmentM9852a.f7251b.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleM9990B.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentM9852a.m9642z4(bundle);
                    map2.put(fragmentM9852a.f7256f, fragmentM9852a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f7188b.iterator();
        while (it.hasNext()) {
            arrayList.add(((BackStackRecordState) it.next()).m9442c(fragmentManager, map2));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.f7187a);
        parcel.writeTypedList(this.f7188b);
    }

    public BackStackState(Parcel parcel) {
        this.f7187a = parcel.createStringArrayList();
        this.f7188b = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }
}
