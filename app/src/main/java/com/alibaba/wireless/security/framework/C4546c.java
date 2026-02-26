package com.alibaba.wireless.security.framework;

import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import com.alibaba.wireless.security.framework.utils.C4550c;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;

/* renamed from: com.alibaba.wireless.security.framework.c */
/* loaded from: classes.dex */
public class C4546c implements ISGPluginInfo {

    /* renamed from: a */
    private String f16406a;

    /* renamed from: b */
    private String f16407b;

    /* renamed from: c */
    private ClassLoader f16408c;

    /* renamed from: d */
    private AssetManager f16409d;

    /* renamed from: e */
    private C4544a f16410e;

    /* renamed from: f */
    private ISecurityGuardPlugin f16411f;

    /* renamed from: g */
    private ISGPluginManager f16412g;

    public C4546c(String str, ISGPluginManager iSGPluginManager, String str2, ClassLoader classLoader, C4544a c4544a, ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.f16406a = str;
        this.f16412g = iSGPluginManager;
        this.f16407b = str2;
        this.f16408c = classLoader;
        this.f16410e = c4544a;
        this.f16411f = iSecurityGuardPlugin;
    }

    /* renamed from: a */
    public String m19022a(String str) {
        C4544a c4544a = this.f16410e;
        PackageInfo packageInfo = c4544a.f16393c;
        return packageInfo != null ? packageInfo.applicationInfo.metaData.getString(str) : c4544a.m19011a(str);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public AssetManager getAssetManager() {
        AssetManager assetManager = this.f16409d;
        if (assetManager != null) {
            return assetManager;
        }
        try {
            AssetManager assetManager2 = (AssetManager) AssetManager.class.newInstance();
            C4550c.m19093a(assetManager2).m19102a("addAssetPath", this.f16406a);
            this.f16409d = assetManager2;
            return assetManager2;
        } catch (Exception e11) {
            FLOG.m19082w("", e11);
            return null;
        }
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ClassLoader getClassLoader() {
        return this.f16408c;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public PackageInfo getPackageInfo() {
        return this.f16410e.f16393c;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getPluginName() {
        return this.f16407b;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getPluginPath() {
        return this.f16406a;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ISecurityGuardPlugin getSGPluginEntry() {
        return this.f16411f;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public ISGPluginManager getSGPluginManager() {
        return this.f16412g;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginInfo
    public String getVersion() {
        C4544a c4544a = this.f16410e;
        PackageInfo packageInfo = c4544a.f16393c;
        return packageInfo != null ? packageInfo.versionName : c4544a.m19011a("version");
    }
}
