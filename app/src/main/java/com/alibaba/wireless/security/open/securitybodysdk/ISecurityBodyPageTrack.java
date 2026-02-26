package com.alibaba.wireless.security.open.securitybodysdk;

import android.view.KeyEvent;
import android.view.MotionEvent;
import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;

@InterfacePluginInfo(pluginName = "securitybody")
/* loaded from: classes.dex */
public interface ISecurityBodyPageTrack extends IComponent {
    public static final String PAGE_ID_KEY = "pageId";

    void addKeyEvent(String str, KeyEvent keyEvent) throws SecException;

    void addScrollEvent(String str, int i11, int i12, int i13, int i14) throws SecException;

    void addTouchEvent(String str, MotionEvent motionEvent) throws SecException;

    void onPageDestroy(String str) throws SecException;

    void onPageStart(String str) throws SecException;
}
