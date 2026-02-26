package p671v8;

import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import dk.C14059a;
import java.util.HashMap;
import p546r7.AbstractC20679a;

/* renamed from: v8.a */
/* loaded from: classes.dex */
public abstract class AbstractC22435a {

    /* renamed from: a */
    public static String f66665a = "NotificationStatusTracker";

    /* renamed from: a */
    public static void m71615a() {
        try {
            HashMap map = new HashMap();
            map.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
            boolean zM6703a = NotificationManagerCompat.m6702b(AbstractC8160a.m30717b()).m6703a();
            if (zM6703a) {
                TrackUtil.onCommitEvent("EVENT_CURR_PUSH_ENABLED", map);
                AbstractC8190i.m30863a(f66665a, "EVENT_CURR_PUSH_ENABLED", new Object[0]);
            } else {
                TrackUtil.onCommitEvent("EVENT_CURR_PUSH_DISABLED", map);
                AbstractC8190i.m30863a(f66665a, "EVENT_CURR_PUSH_DISABLED", new Object[0]);
            }
            String strM49710g = C14059a.m49704b().m49710g("areNotificationsEnabled", "");
            if (!TextUtils.isEmpty(strM49710g) && Boolean.parseBoolean(strM49710g) != zM6703a) {
                if (zM6703a) {
                    TrackUtil.onCommitEvent("EVENT_PUSH_DISABLED_TO_ENABLED", map);
                } else {
                    TrackUtil.onCommitEvent("EVENT_PUSH_ENABLED_TO_DISABLED", map);
                }
            }
            C14059a.m49704b().m49714k("areNotificationsEnabled", String.valueOf(zM6703a));
        } catch (Exception unused) {
        }
    }
}
