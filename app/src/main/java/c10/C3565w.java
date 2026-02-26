package c10;

import com.google.android.gms.location.ActivityTransition;
import d00.AbstractC13910m;
import java.util.Comparator;

/* renamed from: c10.w */
/* loaded from: classes5.dex */
public final class C3565w implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ActivityTransition activityTransition = (ActivityTransition) obj;
        ActivityTransition activityTransition2 = (ActivityTransition) obj2;
        AbstractC13910m.m49335l(activityTransition);
        AbstractC13910m.m49335l(activityTransition2);
        int iM36613i = activityTransition.m36613i();
        int iM36613i2 = activityTransition2.m36613i();
        if (iM36613i != iM36613i2) {
            return iM36613i >= iM36613i2 ? 1 : -1;
        }
        int iM36614k = activityTransition.m36614k();
        int iM36614k2 = activityTransition2.m36614k();
        if (iM36614k == iM36614k2) {
            return 0;
        }
        return iM36614k < iM36614k2 ? -1 : 1;
    }
}
