package com.alibaba.wireless.security.open;

import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.C4547d;
import com.alibaba.wireless.security.framework.ISGPluginManager;
import com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent;
import com.alibaba.wireless.security.open.compat.ICompatComponent;
import com.alibaba.wireless.security.open.datacollection.IDataCollectionComponent;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.initialize.C4554a;
import com.alibaba.wireless.security.open.initialize.C4556c;
import com.alibaba.wireless.security.open.initialize.IInitializeComponent;
import com.alibaba.wireless.security.open.maldetection.IMalDetect;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent;
import com.alibaba.wireless.security.open.pkgvaliditycheck.IPkgValidityCheckComponent;
import com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.alibaba.wireless.security.open.simulatordetect.ISimulatorDetectComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.alibaba.wireless.security.open.staticdatastore.IStaticDataStoreComponent;
import com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SecurityGuardManager {

    /* renamed from: c */
    private static volatile SecurityGuardManager f16506c = null;

    /* renamed from: d */
    private static volatile IInitializeComponent f16507d = null;

    /* renamed from: f */
    private static JSONObject f16509f = null;

    /* renamed from: g */
    private static boolean f16510g = false;

    /* renamed from: i */
    public static final /* synthetic */ int f16512i = 0;

    /* renamed from: a */
    private ISGPluginManager f16513a;

    /* renamed from: b */
    private final Map<Integer, Class> f16514b = new C4553a(this);

    /* renamed from: e */
    private static final Object f16508e = new Object();

    /* renamed from: h */
    private static Object f16511h = new Object();

    /* renamed from: com.alibaba.wireless.security.open.SecurityGuardManager$a */
    public class C4553a extends HashMap<Integer, Class> {
        public C4553a(SecurityGuardManager securityGuardManager) {
            put(1, ISecureSignatureComponent.class);
            put(2, IDynamicDataStoreComponent.class);
            put(3, IStaticDataStoreComponent.class);
            put(5, IDataCollectionComponent.class);
            put(6, IStaticDataEncryptComponent.class);
            put(7, IDynamicDataEncryptComponent.class);
            put(8, ISimulatorDetectComponent.class);
            put(9, IStaticKeyEncryptComponent.class);
            put(10, IOpenSDKComponent.class);
            put(11, IUMIDComponent.class);
            put(12, IPkgValidityCheckComponent.class);
            put(13, IAtlasEncryptComponent.class);
            put(14, IMalDetect.class);
            put(15, INoCaptchaComponent.class);
            put(16, ISafeTokenComponent.class);
            put(17, ISecurityBodyComponent.class);
            put(18, ICompatComponent.class);
        }
    }

    private SecurityGuardManager(ISGPluginManager iSGPluginManager) {
        this.f16513a = iSGPluginManager;
    }

    private static String getGlobalUserData() {
        String string;
        synchronized (f16511h) {
            string = f16509f.toString();
        }
        return string;
    }

    public static IInitializeComponent getInitializer() {
        return getInitializer(null);
    }

    public static SecurityGuardManager getInstance(Context context) throws SecException {
        return getInstance(context, null);
    }

    public static boolean getSilentMode() {
        return f16510g;
    }

    public static boolean setGlobalUserData(String str, String str2) throws SecException {
        try {
            synchronized (f16511h) {
                try {
                    if (str == null && str2 == null) {
                        f16509f = null;
                    } else {
                        if (str == null || str2 == null) {
                            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM);
                        }
                        if (f16509f == null) {
                            f16509f = new JSONObject();
                        }
                        f16509f.put(str, str2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        } catch (JSONException e11) {
            throw new SecException(e11.getMessage(), SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA);
        }
    }

    public static void setSilentMode(boolean z11) {
        f16510g = z11;
    }

    /* renamed from: a */
    public IComponent m19114a(int i11) {
        try {
            return (IComponent) getInterface(this.f16514b.get(Integer.valueOf(i11)));
        } catch (SecException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public IAtlasEncryptComponent getAtlasEncryptComp() {
        IAtlasEncryptComponent iAtlasEncryptComponent = (IAtlasEncryptComponent) m19114a(13);
        if (iAtlasEncryptComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_ATLAS_UNSUPPORTED).printStackTrace();
        }
        return iAtlasEncryptComponent;
    }

    public ICompatComponent getCompatComp() {
        return (ICompatComponent) m19114a(18);
    }

    public IDataCollectionComponent getDataCollectionComp() {
        return (IDataCollectionComponent) m19114a(5);
    }

    public IDynamicDataEncryptComponent getDynamicDataEncryptComp() {
        return (IDynamicDataEncryptComponent) m19114a(7);
    }

    public IDynamicDataStoreComponent getDynamicDataStoreComp() {
        return (IDynamicDataStoreComponent) m19114a(2);
    }

    public <T> T getInterface(Class<T> cls) throws SecException {
        return (T) this.f16513a.getInterface(cls);
    }

    public IMalDetect getMalDetectionComp() {
        IMalDetect iMalDetect = (IMalDetect) m19114a(14);
        if (iMalDetect == null) {
            new SecException(SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED).printStackTrace();
        }
        return iMalDetect;
    }

    public INoCaptchaComponent getNoCaptchaComp() {
        INoCaptchaComponent iNoCaptchaComponent = (INoCaptchaComponent) m19114a(15);
        if (iNoCaptchaComponent == null) {
            new SecException(1299).printStackTrace();
        }
        return iNoCaptchaComponent;
    }

    public IOpenSDKComponent getOpenSDKComp() {
        return (IOpenSDKComponent) m19114a(10);
    }

    public IPkgValidityCheckComponent getPackageValidityCheckComp() {
        return (IPkgValidityCheckComponent) m19114a(12);
    }

    public String getSDKVerison() {
        return C4556c.m19126a();
    }

    public ISGPluginManager getSGPluginManager() {
        return this.f16513a;
    }

    public ISafeTokenComponent getSafeTokenComp() {
        ISafeTokenComponent iSafeTokenComponent = (ISafeTokenComponent) m19114a(16);
        if (iSafeTokenComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_SAFETOKEN_UNKNOWN_ERR).printStackTrace();
        }
        return iSafeTokenComponent;
    }

    public ISecureSignatureComponent getSecureSignatureComp() {
        return (ISecureSignatureComponent) m19114a(1);
    }

    public ISecurityBodyComponent getSecurityBodyComp() {
        ISecurityBodyComponent iSecurityBodyComponent = (ISecurityBodyComponent) m19114a(17);
        if (iSecurityBodyComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_SECURITYBODY_UNSUPPORTED).printStackTrace();
        }
        return iSecurityBodyComponent;
    }

    public ISimulatorDetectComponent getSimulatorDetectComp() {
        ISimulatorDetectComponent iSimulatorDetectComponent = (ISimulatorDetectComponent) m19114a(8);
        if (iSimulatorDetectComponent == null) {
            new SecException(SecExceptionCode.SEC_ERROR_SIMULATORDETECT_UNSUPPORTED).printStackTrace();
        }
        return iSimulatorDetectComponent;
    }

    public IStaticDataEncryptComponent getStaticDataEncryptComp() {
        return (IStaticDataEncryptComponent) m19114a(6);
    }

    public IStaticDataStoreComponent getStaticDataStoreComp() {
        return (IStaticDataStoreComponent) m19114a(3);
    }

    public IStaticKeyEncryptComponent getStaticKeyEncryptComp() {
        return (IStaticKeyEncryptComponent) m19114a(9);
    }

    public IUMIDComponent getUMIDComp() {
        return (IUMIDComponent) m19114a(11);
    }

    public Boolean isOpen() {
        return Boolean.TRUE;
    }

    public static IInitializeComponent getInitializer(String str) {
        if (f16507d == null) {
            synchronized (f16508e) {
                try {
                    if (f16507d == null) {
                        f16507d = new C4554a(str);
                    }
                } finally {
                }
            }
        }
        return f16507d;
    }

    public static SecurityGuardManager getInstance(Context context, String str) throws SecException {
        if (f16506c == null) {
            synchronized (SecurityGuardManager.class) {
                try {
                    if (context == null) {
                        return null;
                    }
                    if (f16506c == null && getInitializer(str).initialize(context) == 0) {
                        ISGPluginManager iSGPluginManagerM19116a = ((C4554a) getInitializer(str)).m19116a();
                        if (iSGPluginManagerM19116a instanceof C4547d) {
                            ((C4547d) iSGPluginManagerM19116a).m19075a(f16510g);
                        }
                        f16506c = new SecurityGuardManager(iSGPluginManagerM19116a);
                    }
                } finally {
                }
            }
        }
        if (f16506c.f16513a instanceof C4547d) {
            ((C4547d) f16506c.f16513a).m19075a(f16510g);
        }
        return f16506c;
    }
}
