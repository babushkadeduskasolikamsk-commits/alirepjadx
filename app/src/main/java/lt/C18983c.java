package lt;

import android.app.Activity;
import android.content.Intent;
import com.aliexpress.module.share.service.IShareDispatcher;
import java.util.HashMap;

/* renamed from: lt.c */
/* loaded from: classes4.dex */
public class C18983c {

    /* renamed from: a */
    public static HashMap f55328a = new HashMap();

    /* renamed from: b */
    public static HashMap f55329b;

    /* renamed from: c */
    public static C18983c f55330c;

    static {
        HashMap map = new HashMap();
        f55329b = map;
        map.put(IShareDispatcher.PKNAME_COPY_TO_CLIPBOARD, IShareDispatcher.ShareType.COPYTOCLILPBOARD);
        f55330c = new C18983c();
    }

    public C18983c() {
        f55328a.put(IShareDispatcher.ShareType.DEFAULT, new C18982b());
        f55328a.put(IShareDispatcher.ShareType.COPYTOCLILPBOARD, new C18981a());
    }

    /* renamed from: c */
    public static C18983c m60889c() {
        return f55330c;
    }

    /* renamed from: a */
    public void m60890a(Activity activity, Intent intent) {
        if (activity == null || intent == null) {
            return;
        }
        IShareDispatcher iShareDispatcher = (IShareDispatcher) f55328a.get(m60891b(intent.getComponent().getPackageName()));
        if (iShareDispatcher == null) {
            iShareDispatcher = (IShareDispatcher) f55328a.get(IShareDispatcher.ShareType.DEFAULT);
        }
        iShareDispatcher.dispatch(activity, intent);
    }

    /* renamed from: b */
    public final IShareDispatcher.ShareType m60891b(String str) {
        IShareDispatcher.ShareType shareType = (IShareDispatcher.ShareType) f55329b.get(str);
        return shareType != null ? shareType : IShareDispatcher.ShareType.DEFAULT;
    }
}
