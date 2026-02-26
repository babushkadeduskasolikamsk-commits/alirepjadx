package mtopsdk.mtop.features;

import java.util.Iterator;
import java.util.Set;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* loaded from: classes3.dex */
public abstract class MtopFeatureManager {

    /* loaded from: classes6.dex */
    public enum MtopFeatureEnum {
        SUPPORT_RELATIVE_URL(1),
        UNIT_INFO_FEATURE(2),
        DISABLE_WHITEBOX_SIGN(3),
        SUPPORT_UTDID_UNIT(4),
        DISABLE_X_COMMAND(5),
        SUPPORT_OPEN_ACCOUNT(6);

        long feature;

        MtopFeatureEnum(long j11) {
            this.feature = j11;
        }

        public long getFeature() {
            return this.feature;
        }
    }

    /* renamed from: a */
    public static long m61594a(int i11) {
        if (i11 < 1) {
            return 0L;
        }
        return 1 << (i11 - 1);
    }

    /* renamed from: b */
    public static long m61595b(Mtop mtop) {
        if (mtop == null) {
            mtop = Mtop.instance(null);
        }
        long jM61594a = 0;
        try {
            Iterator it = mtop.m61607h().f56967D.iterator();
            while (it.hasNext()) {
                jM61594a |= m61594a(((Integer) it.next()).intValue());
            }
            return jM61594a;
        } catch (Exception e11) {
            TBSdkLog.m61559q("mtopsdk.MtopFeatureManager", mtop.m61606g() + " [getMtopTotalFeatures] get mtop total features error.---" + e11.toString());
            return jM61594a;
        }
    }

    /* renamed from: c */
    public static void m61596c(Mtop mtop, int i11, boolean z11) {
        if (mtop == null) {
            mtop = Mtop.instance(null);
        }
        Set set = mtop.m61607h().f56967D;
        if (z11) {
            set.add(Integer.valueOf(i11));
        } else {
            set.remove(Integer.valueOf(i11));
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.MtopFeatureManager", mtop.m61606g() + " [setMtopFeatureFlag] set feature=" + i11 + " , openFlag=" + z11);
        }
    }
}
