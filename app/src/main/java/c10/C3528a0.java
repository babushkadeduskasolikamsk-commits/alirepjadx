package c10;

import com.google.android.gms.location.DetectedActivity;
import d00.AbstractC13910m;
import java.util.Comparator;

/* renamed from: c10.a0 */
/* loaded from: classes5.dex */
public final class C3528a0 implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        DetectedActivity detectedActivity = (DetectedActivity) obj;
        DetectedActivity detectedActivity2 = (DetectedActivity) obj2;
        AbstractC13910m.m49335l(detectedActivity);
        AbstractC13910m.m49335l(detectedActivity2);
        int iCompareTo = Integer.valueOf(detectedActivity2.m36622i()).compareTo(Integer.valueOf(detectedActivity.m36622i()));
        return iCompareTo == 0 ? Integer.valueOf(detectedActivity.m36623k()).compareTo(Integer.valueOf(detectedActivity2.m36623k())) : iCompareTo;
    }
}
