package com.p118ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.p118ta.utdid2.android.utils.Base64;
import com.p118ta.utdid2.android.utils.IntUtils;
import com.p118ta.utdid2.android.utils.PhoneInfoUtils;
import com.p118ta.utdid2.android.utils.RC4;
import com.p118ta.utdid2.android.utils.StringUtils;
import com.p118ta.utdid2.core.persistent.PersistentConfiguration;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class UTUtdid {
    private static final Object CREATE_LOCK = new Object();
    private static final String S_GLOBAL_PERSISTENT_CONFIG_DIR = ".UTSystemConfig" + File.separator + "Global";
    private static final String S_GLOBAL_PERSISTENT_CONFIG_KEY = "Alvin2";
    private static final String S_LOCAL_STORAGE_KEY = "ContextData";
    private static final String S_LOCAL_STORAGE_NAME = ".DataStorage";
    private static final String UM_SETTINGS_STORAGE = "dxCRMxhQkdGePGnp";
    private static final String UM_SETTINGS_STORAGE_NEW = "mqBRboGZkQPcAkyk";
    private static UTUtdid s_umutdid;
    private String mCBDomain;
    private String mCBKey;
    private Context mContext;
    private PersistentConfiguration mPC;
    private PersistentConfiguration mTaoPC;
    private UTUtdidHelper mUtdidHelper;
    private String mUtdid = null;
    private Pattern mPattern = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private UTUtdid(Context context) {
        this.mContext = null;
        this.mUtdidHelper = null;
        this.mCBKey = "xx_utdid_key";
        this.mCBDomain = "xx_utdid_domain";
        this.mPC = null;
        this.mTaoPC = null;
        this.mContext = context;
        this.mTaoPC = new PersistentConfiguration(context, S_GLOBAL_PERSISTENT_CONFIG_DIR, S_GLOBAL_PERSISTENT_CONFIG_KEY, false, true);
        this.mPC = new PersistentConfiguration(context, S_LOCAL_STORAGE_NAME, S_LOCAL_STORAGE_KEY, false, true);
        this.mUtdidHelper = new UTUtdidHelper();
        this.mCBKey = String.format("K_%d", Integer.valueOf(StringUtils.hashCode(this.mCBKey)));
        this.mCBDomain = String.format("D_%d", Integer.valueOf(StringUtils.hashCode(this.mCBDomain)));
    }

    public static String calcHmac(byte[] bArr) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(RC4.rc4(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return Base64.encodeToString(mac.doFinal(bArr), 2);
    }

    private boolean checkSettingsPermission() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }

    private byte[] generateUtdid() throws Exception {
        String imei;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bytes = IntUtils.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = IntUtils.getBytes(iNextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            imei = PhoneInfoUtils.getImei(this.mContext);
        } catch (Exception unused) {
            imei = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(IntUtils.getBytes(StringUtils.hashCode(imei)), 0, 4);
        byteArrayOutputStream.write(IntUtils.getBytes(StringUtils.hashCode(calcHmac(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    private String getUtdidFromTaoPPC() throws Throwable {
        PersistentConfiguration persistentConfiguration = this.mTaoPC;
        if (persistentConfiguration == null) {
            return null;
        }
        String string = persistentConfiguration.getString("UTDID2");
        if (StringUtils.isEmpty(string) || this.mUtdidHelper.packUtdidStr(string) == null) {
            return null;
        }
        return string;
    }

    public static UTUtdid instance(Context context) {
        if (context != null && s_umutdid == null) {
            synchronized (CREATE_LOCK) {
                try {
                    if (s_umutdid == null) {
                        UTUtdid uTUtdid = new UTUtdid(context);
                        s_umutdid = uTUtdid;
                        uTUtdid.removeIllegalKeys();
                    }
                } finally {
                }
            }
        }
        return s_umutdid;
    }

    private boolean isValidUtdid(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.mPattern.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    private void removeIllegalKeys() throws Throwable {
        boolean z11;
        PersistentConfiguration persistentConfiguration = this.mTaoPC;
        if (persistentConfiguration != null) {
            if (StringUtils.isEmpty(persistentConfiguration.getString("UTDID2"))) {
                String string = this.mTaoPC.getString("UTDID");
                if (!StringUtils.isEmpty(string)) {
                    saveUtdidToTaoPPC(string);
                }
            }
            boolean z12 = true;
            if (StringUtils.isEmpty(this.mTaoPC.getString("DID"))) {
                z11 = false;
            } else {
                this.mTaoPC.remove("DID");
                z11 = true;
            }
            if (!StringUtils.isEmpty(this.mTaoPC.getString("EI"))) {
                this.mTaoPC.remove("EI");
                z11 = true;
            }
            if (StringUtils.isEmpty(this.mTaoPC.getString("SI"))) {
                z12 = z11;
            } else {
                this.mTaoPC.remove("SI");
            }
            if (z12) {
                this.mTaoPC.commit();
            }
        }
    }

    private void saveUtdidToLocalStorage(String str) throws Throwable {
        PersistentConfiguration persistentConfiguration;
        if (str == null || (persistentConfiguration = this.mPC) == null || str.equals(persistentConfiguration.getString(this.mCBKey))) {
            return;
        }
        this.mPC.putString(this.mCBKey, str);
        this.mPC.commit();
    }

    private void saveUtdidToNewSettings(String str) {
        String string;
        if (checkSettingsPermission() && isValidUtdid(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                try {
                    string = Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_NEW);
                } catch (Exception unused) {
                    string = null;
                }
                if (isValidUtdid(string)) {
                    return;
                }
                try {
                    Settings.System.putString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_NEW, str);
                } catch (Exception unused2) {
                }
            }
        }
    }

    private void saveUtdidToSettings(String str) {
        if (!checkSettingsPermission() || str == null) {
            return;
        }
        syncUtdidToSettings(str);
    }

    private void saveUtdidToTaoPPC(String str) throws Throwable {
        PersistentConfiguration persistentConfiguration;
        if (isValidUtdid(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() != 24 || (persistentConfiguration = this.mTaoPC) == null) {
                return;
            }
            persistentConfiguration.putString("UTDID2", str);
            this.mTaoPC.commit();
        }
    }

    private void syncUtdidToSettings(String str) {
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE);
        } catch (Exception unused) {
            string = null;
        }
        if (str.equals(string)) {
            return;
        }
        try {
            Settings.System.putString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE, str);
        } catch (Exception unused2) {
        }
    }

    public synchronized String getValue() {
        String str = this.mUtdid;
        if (str != null) {
            return str;
        }
        return getValueForUpdate();
    }

    public synchronized String getValueForUpdate() {
        String utdid = readUtdid();
        this.mUtdid = utdid;
        if (!TextUtils.isEmpty(utdid)) {
            return this.mUtdid;
        }
        try {
            byte[] bArrGenerateUtdid = generateUtdid();
            if (bArrGenerateUtdid != null) {
                String strEncodeToString = Base64.encodeToString(bArrGenerateUtdid, 2);
                this.mUtdid = strEncodeToString;
                saveUtdidToTaoPPC(strEncodeToString);
                String strPack = this.mUtdidHelper.pack(bArrGenerateUtdid);
                if (strPack != null) {
                    saveUtdidToSettings(strPack);
                    saveUtdidToLocalStorage(strPack);
                }
                return this.mUtdid;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    public synchronized String readUtdid() {
        String string;
        boolean z11;
        String string2 = "";
        try {
            string2 = Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE_NEW);
        } catch (Exception unused) {
        }
        if (isValidUtdid(string2)) {
            return string2;
        }
        UTUtdidHelper2 uTUtdidHelper2 = new UTUtdidHelper2();
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE);
        } catch (Exception unused2) {
            string = null;
        }
        if (StringUtils.isEmpty(string)) {
            z11 = true;
        } else {
            String strDePackWithBase64 = uTUtdidHelper2.dePackWithBase64(string);
            if (isValidUtdid(strDePackWithBase64)) {
                saveUtdidToNewSettings(strDePackWithBase64);
                return strDePackWithBase64;
            }
            String strDePack = uTUtdidHelper2.dePack(string);
            if (isValidUtdid(strDePack)) {
                String strPackUtdidStr = this.mUtdidHelper.packUtdidStr(strDePack);
                if (!StringUtils.isEmpty(strPackUtdidStr)) {
                    saveUtdidToSettings(strPackUtdidStr);
                    try {
                        string = Settings.System.getString(this.mContext.getContentResolver(), UM_SETTINGS_STORAGE);
                    } catch (Exception unused3) {
                    }
                }
            }
            String strDePack2 = this.mUtdidHelper.dePack(string);
            if (isValidUtdid(strDePack2)) {
                this.mUtdid = strDePack2;
                saveUtdidToTaoPPC(strDePack2);
                saveUtdidToLocalStorage(string);
                saveUtdidToNewSettings(this.mUtdid);
                return this.mUtdid;
            }
            z11 = false;
        }
        String utdidFromTaoPPC = getUtdidFromTaoPPC();
        if (isValidUtdid(utdidFromTaoPPC)) {
            String strPackUtdidStr2 = this.mUtdidHelper.packUtdidStr(utdidFromTaoPPC);
            if (z11) {
                saveUtdidToSettings(strPackUtdidStr2);
            }
            saveUtdidToNewSettings(utdidFromTaoPPC);
            saveUtdidToLocalStorage(strPackUtdidStr2);
            this.mUtdid = utdidFromTaoPPC;
            return utdidFromTaoPPC;
        }
        String string3 = this.mPC.getString(this.mCBKey);
        if (!StringUtils.isEmpty(string3)) {
            String strDePack3 = uTUtdidHelper2.dePack(string3);
            if (!isValidUtdid(strDePack3)) {
                strDePack3 = this.mUtdidHelper.dePack(string3);
            }
            if (isValidUtdid(strDePack3)) {
                String strPackUtdidStr3 = this.mUtdidHelper.packUtdidStr(strDePack3);
                if (!StringUtils.isEmpty(strDePack3)) {
                    this.mUtdid = strDePack3;
                    if (z11) {
                        saveUtdidToSettings(strPackUtdidStr3);
                    }
                    saveUtdidToTaoPPC(this.mUtdid);
                    return this.mUtdid;
                }
            }
        }
        return null;
    }
}
