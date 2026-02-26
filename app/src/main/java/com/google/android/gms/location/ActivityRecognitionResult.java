package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3562t;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import e00.AbstractC14107b;
import java.lang.reflect.Array;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new C3562t();

    /* renamed from: a */
    public List f31266a;

    /* renamed from: b */
    public long f31267b;

    /* renamed from: c */
    public long f31268c;

    /* renamed from: d */
    public int f31269d;

    /* renamed from: e */
    public Bundle f31270e;

    public ActivityRecognitionResult(List list, long j11, long j12, int i11, Bundle bundle) {
        AbstractC13910m.m49325b(list != null && list.size() > 0, "Must have at least 1 detected activity");
        AbstractC13910m.m49325b(j11 > 0 && j12 > 0, "Must set times");
        this.f31266a = list;
        this.f31267b = j11;
        this.f31268c = j12;
        this.f31269d = i11;
        this.f31270e = bundle;
    }

    /* renamed from: d0 */
    public static List m36607d0(Intent intent) {
        if (intent != null && intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST")) {
            return AbstractC14107b.m49859b(intent, "com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST", CREATOR);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.location.ActivityRecognitionResult m36608i(android.content.Intent r3) {
        /*
            boolean r0 = m36609t(r3)
            r1 = 0
            if (r0 != 0) goto L9
        L7:
            r0 = r1
            goto L2b
        L9:
            android.os.Bundle r0 = r3.getExtras()
            if (r0 != 0) goto L10
            goto L7
        L10:
            java.lang.String r2 = "com.google.android.location.internal.EXTRA_ACTIVITY_RESULT"
            java.lang.Object r0 = r0.get(r2)
            boolean r2 = r0 instanceof byte[]
            if (r2 == 0) goto L25
            byte[] r0 = (byte[]) r0
            android.os.Parcelable$Creator<com.google.android.gms.location.ActivityRecognitionResult> r2 = com.google.android.gms.location.ActivityRecognitionResult.CREATOR
            com.google.android.gms.common.internal.safeparcel.SafeParcelable r0 = e00.AbstractC14107b.m49858a(r0, r2)
            com.google.android.gms.location.ActivityRecognitionResult r0 = (com.google.android.gms.location.ActivityRecognitionResult) r0
            goto L2b
        L25:
            boolean r2 = r0 instanceof com.google.android.gms.location.ActivityRecognitionResult
            if (r2 == 0) goto L7
            com.google.android.gms.location.ActivityRecognitionResult r0 = (com.google.android.gms.location.ActivityRecognitionResult) r0
        L2b:
            if (r0 == 0) goto L2e
            return r0
        L2e:
            java.util.List r3 = m36607d0(r3)
            if (r3 == 0) goto L48
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L3b
            goto L48
        L3b:
            int r0 = r3.size()
            int r0 = r0 + (-1)
            java.lang.Object r3 = r3.get(r0)
            com.google.android.gms.location.ActivityRecognitionResult r3 = (com.google.android.gms.location.ActivityRecognitionResult) r3
            return r3
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.location.ActivityRecognitionResult.m36608i(android.content.Intent):com.google.android.gms.location.ActivityRecognitionResult");
    }

    /* renamed from: t */
    public static boolean m36609t(Intent intent) {
        if (intent == null) {
            return false;
        }
        if (intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT")) {
            return true;
        }
        List listM36607d0 = m36607d0(intent);
        return (listM36607d0 == null || listM36607d0.isEmpty()) ? false : true;
    }

    /* renamed from: x0 */
    public static boolean m36610x0(Bundle bundle, Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!m36610x0(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i11 = 0; i11 < length; i11++) {
                            if (AbstractC13904k.m49313a(Array.get(obj, i11), Array.get(obj2, i11))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
            if (this.f31267b == activityRecognitionResult.f31267b && this.f31268c == activityRecognitionResult.f31268c && this.f31269d == activityRecognitionResult.f31269d && AbstractC13904k.m49313a(this.f31266a, activityRecognitionResult.f31266a) && m36610x0(this.f31270e, activityRecognitionResult.f31270e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Long.valueOf(this.f31267b), Long.valueOf(this.f31268c), Integer.valueOf(this.f31269d), this.f31266a, this.f31270e);
    }

    /* renamed from: k */
    public List m36611k() {
        return this.f31266a;
    }

    public String toString() {
        return "ActivityRecognitionResult [probableActivities=" + String.valueOf(this.f31266a) + ", timeMillis=" + this.f31267b + ", elapsedRealtimeMillis=" + this.f31268c + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, this.f31266a, false);
        AbstractC14106a.m49848q(parcel, 2, this.f31267b);
        AbstractC14106a.m49848q(parcel, 3, this.f31268c);
        AbstractC14106a.m49844m(parcel, 4, this.f31269d);
        AbstractC14106a.m49836e(parcel, 5, this.f31270e, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
