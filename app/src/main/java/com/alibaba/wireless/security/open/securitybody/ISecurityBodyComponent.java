package com.alibaba.wireless.security.open.securitybody;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashMap;

@InterfacePluginInfo(pluginName = "securitybody")
/* loaded from: classes.dex */
public interface ISecurityBodyComponent extends IComponent {
    boolean enterRiskScene(int i11, HashMap<String, Object> map) throws SecException;

    String getSecurityBodyDataEx(String str, String str2, String str3, HashMap<String, String> map, int i11, int i12) throws SecException;

    String getSecurityBodyDataEx(String str, HashMap<String, String> map, int i11, int i12) throws SecException;

    boolean leaveRiskScene(int i11) throws SecException;
}
