package pm;

import com.aliexpress.aer.notifications.settings.platform.data.model.Cell;
import com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse;
import com.aliexpress.aer.notifications.settings.platform.data.model.Section;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.DisableSettingsAlert;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.Heading;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pm.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20251a {
    /* renamed from: a */
    public static final List m64811a(GetNotificationSettingsResponse getNotificationSettingsResponse) {
        Intrinsics.checkNotNullParameter(getNotificationSettingsResponse, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Section section : getNotificationSettingsResponse.getSections()) {
            arrayList.add(m64814d(section));
            for (Cell cell : section.getCells()) {
                if (Intrinsics.areEqual(cell.getType(), "DisableSettingsAlert")) {
                    arrayList.add(m64813c(cell));
                } else if (Intrinsics.areEqual(cell.getType(), "SettingToggle")) {
                    arrayList.add(m64815e(cell));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final String m64812b(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: c */
    public static final DisableSettingsAlert m64813c(Cell cell) {
        return new DisableSettingsAlert(m64812b(cell.getValue().getTitle()), m64812b(cell.getValue().getDescription()), m64812b(cell.getValue().getActionTitle()));
    }

    /* renamed from: d */
    public static final Heading m64814d(Section section) {
        return new Heading(section.getTitle());
    }

    /* renamed from: e */
    public static final SettingToggle m64815e(Cell cell) {
        String str;
        int iIntValue;
        String strM64812b = m64812b(cell.getValue().getTitle());
        String strM64812b2 = m64812b(cell.getValue().getDescription());
        Boolean boolIsChecked = cell.getValue().isChecked();
        boolean zBooleanValue = boolIsChecked != null ? boolIsChecked.booleanValue() : false;
        String strM64812b3 = m64812b(cell.getValue().getNotificationType());
        Integer subscriptionCode = cell.getValue().getSubscriptionCode();
        if (subscriptionCode != null) {
            iIntValue = subscriptionCode.intValue();
            str = strM64812b3;
        } else {
            str = strM64812b3;
            iIntValue = 0;
        }
        return new SettingToggle(strM64812b, strM64812b2, zBooleanValue, str, iIntValue);
    }
}
