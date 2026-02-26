package p538r;

import android.taobao.windvane.WindvaneException;
import android.webkit.ValueCallback;
import p692w.C22606e;

/* renamed from: r.c */
/* loaded from: classes.dex */
public interface InterfaceC20566c {
    C22606e getGlobalConfig();

    void requestFullConfigNextTime();

    boolean saveLocalConfig(C22606e c22606e);

    void updateGlobalConfig(boolean z11, ValueCallback<C22606e> valueCallback, ValueCallback<WindvaneException> valueCallback2, String str, String str2);
}
