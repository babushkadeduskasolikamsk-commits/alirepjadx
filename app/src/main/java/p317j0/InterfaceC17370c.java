package p317j0;

import android.content.Context;
import android.view.View;
import android.webkit.ValueCallback;
import java.util.ArrayList;
import java.util.List;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j0.c */
/* loaded from: classes.dex */
public interface InterfaceC17370c {

    /* renamed from: i0 */
    public static final ConcurrentHashMap f50315i0 = new ConcurrentHashMap();

    /* renamed from: j0 */
    public static final List f50316j0 = new ArrayList();

    Context _getContext();

    boolean _post(Runnable runnable);

    void addJsObject(String str, Object obj);

    void clearCache();

    void evaluateJavascript(String str);

    void evaluateJavascript(String str, ValueCallback valueCallback);

    void fireEvent(String str, String str2);

    Context getContext();

    String getDataOnActive();

    Object getJsObject(String str);

    String getUrl();

    String getUserAgentString();

    View getView();

    void hideLoadingView();

    void loadUrl(String str);

    void setDataOnActive(String str);

    void showLoadingView();
}
