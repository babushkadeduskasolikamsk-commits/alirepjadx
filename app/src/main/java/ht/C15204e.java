package ht;

import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.service.app.AbstractC8160a;
import java.text.Collator;
import java.util.Comparator;

/* renamed from: ht.e */
/* loaded from: classes4.dex */
public class C15204e implements Comparator {

    /* renamed from: a */
    public final Collator f45007a = Collator.getInstance(AbstractC8160a.m30717b().getResources().getConfiguration().locale);

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(IShareUnit iShareUnit, IShareUnit iShareUnit2) {
        UnitInfo unitInfo = iShareUnit == null ? null : iShareUnit.getUnitInfo();
        UnitInfo unitInfo2 = iShareUnit2 == null ? null : iShareUnit2.getUnitInfo();
        String displayName = unitInfo == null ? null : unitInfo.getDisplayName();
        String displayName2 = unitInfo2 != null ? unitInfo2.getDisplayName() : null;
        if (displayName == null) {
            return displayName2 == null ? 0 : 1;
        }
        if (displayName2 == null) {
            return -1;
        }
        return this.f45007a.compare(displayName, displayName2);
    }
}
