package p372ks;

import com.taobao.android.launcher.common.api.params.ILauncherParamFactory;
import java.util.HashMap;

/* renamed from: ks.a */
/* loaded from: classes.dex */
public final class C18766a implements ILauncherParamFactory {

    /* renamed from: a */
    public static final C18766a f54347a = new C18766a();

    @Override // com.taobao.android.launcher.common.api.params.ILauncherParamFactory
    public Object getParamOrDefault(String str, Object obj) {
        return obj == null ? "unknown" : obj;
    }

    @Override // com.taobao.android.launcher.common.api.params.ILauncherParamFactory
    public HashMap getParams(String str) {
        return new HashMap();
    }
}
