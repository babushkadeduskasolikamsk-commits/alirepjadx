package com.taobao.accs;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.Utils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class AccsClientConfig {
    public static final String DEFAULT_CONFIGTAG = "default";
    public static final int SECURITY_OFF = 2;
    public static final int SECURITY_OPEN = 1;
    public static final int SECURITY_TAOBAO = 0;
    private static final String TAG = "AccsClientConfig";
    public static boolean loadedStaticConfig;
    private static Context mContext;
    private String mAppKey;
    private String mAppSecret;
    private String mAuthCode;
    private boolean mAutoUnit;
    private String mChannelHost;
    private int mChannelPubKey;
    private int mConfigEnv;
    private boolean mDisableChannel;
    private String mInappHost;
    private int mInappPubKey;
    private boolean mKeepalive;
    private int mSecurity;
    private String mTag;
    public static final String[] DEFAULT_CENTER_HOSTS = {"msgacs.m.taobao.com", "msgacs.wapa.taobao.com", "msgacs.waptest.taobao.com"};
    private static final String[] DEFAULT_CHANNEL_HOSTS = {"accscdn.m.taobao.com", "acs.wapa.taobao.com", "acs.waptest.taobao.com"};

    @ENV
    public static int mEnv = 0;
    private static Map<String, AccsClientConfig> mReleaseConfigs = new ConcurrentHashMap(1);
    private static Map<String, AccsClientConfig> mPreviewConfigs = new ConcurrentHashMap(1);
    private static Map<String, AccsClientConfig> mDebugConfigs = new ConcurrentHashMap(1);

    public static class Builder {
        private String mAppKey;
        private String mAppSecret;
        private String mAuthCode;
        private String mChannelHost;
        private String mInappHost;
        private String mTag;
        private int mInappPubKey = -1;
        private int mChannelPubKey = -1;
        private boolean mKeepalive = true;
        private boolean mAutoUnit = true;
        private int mConfigEnv = -1;
        private boolean mDisableChannel = false;

        public AccsClientConfig build() throws AccsException {
            if (TextUtils.isEmpty(this.mAppKey)) {
                throw new AccsException("appkey null");
            }
            AccsClientConfig accsClientConfig = new AccsClientConfig();
            accsClientConfig.mAppKey = this.mAppKey;
            accsClientConfig.mAppSecret = this.mAppSecret;
            accsClientConfig.mAuthCode = this.mAuthCode;
            accsClientConfig.mKeepalive = this.mKeepalive;
            accsClientConfig.mAutoUnit = this.mAutoUnit;
            accsClientConfig.mInappPubKey = this.mInappPubKey;
            accsClientConfig.mChannelPubKey = this.mChannelPubKey;
            accsClientConfig.mInappHost = this.mInappHost;
            accsClientConfig.mChannelHost = this.mChannelHost;
            accsClientConfig.mTag = this.mTag;
            accsClientConfig.mConfigEnv = this.mConfigEnv;
            accsClientConfig.mDisableChannel = this.mDisableChannel;
            if (accsClientConfig.mConfigEnv < 0) {
                accsClientConfig.mConfigEnv = AccsClientConfig.mEnv;
            }
            if (TextUtils.isEmpty(accsClientConfig.mAppSecret)) {
                accsClientConfig.mSecurity = 0;
            } else {
                accsClientConfig.mSecurity = 2;
            }
            if (TextUtils.isEmpty(accsClientConfig.mInappHost)) {
                accsClientConfig.mInappHost = AccsClientConfig.DEFAULT_CENTER_HOSTS[accsClientConfig.mConfigEnv];
            }
            if (TextUtils.isEmpty(accsClientConfig.mChannelHost)) {
                accsClientConfig.mChannelHost = AccsClientConfig.DEFAULT_CHANNEL_HOSTS[accsClientConfig.mConfigEnv];
            }
            if (TextUtils.isEmpty(accsClientConfig.mTag)) {
                accsClientConfig.mTag = accsClientConfig.mAppKey;
            }
            int i11 = accsClientConfig.mConfigEnv;
            Map map = i11 != 1 ? i11 != 2 ? AccsClientConfig.mReleaseConfigs : AccsClientConfig.mDebugConfigs : AccsClientConfig.mPreviewConfigs;
            ALog.m46593d(AccsClientConfig.TAG, "build", "config", accsClientConfig);
            AccsClientConfig accsClientConfig2 = (AccsClientConfig) map.get(accsClientConfig.getTag());
            if (accsClientConfig2 != null) {
                ALog.m46599w(AccsClientConfig.TAG, "build conver", "old config", accsClientConfig2);
            }
            map.put(accsClientConfig.getTag(), accsClientConfig);
            return accsClientConfig;
        }

        public Builder setAppKey(String str) {
            this.mAppKey = str;
            return this;
        }

        public Builder setAppSecret(String str) {
            this.mAppSecret = str;
            return this;
        }

        public Builder setAutoCode(String str) {
            this.mAuthCode = str;
            return this;
        }

        public Builder setAutoUnit(boolean z11) {
            this.mAutoUnit = z11;
            return this;
        }

        public Builder setChannelHost(String str) {
            this.mChannelHost = str;
            return this;
        }

        public Builder setChannelPubKey(int i11) {
            this.mChannelPubKey = i11;
            return this;
        }

        public Builder setConfigEnv(@ENV int i11) {
            this.mConfigEnv = i11;
            return this;
        }

        public Builder setDisableChannel(boolean z11) {
            this.mDisableChannel = z11;
            return this;
        }

        public Builder setInappHost(String str) {
            this.mInappHost = str;
            return this;
        }

        public Builder setInappPubKey(int i11) {
            this.mInappPubKey = i11;
            return this;
        }

        public Builder setKeepAlive(boolean z11) {
            this.mKeepalive = z11;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }
    }

    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes5.dex */
    public @interface ENV {
    }

    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes5.dex */
    public @interface SECURITY_TYPE {
    }

    static {
        int i11;
        String[] strArr;
        int i12;
        loadedStaticConfig = false;
        boolean z11 = true;
        try {
            Bundle metaInfo = Utils.getMetaInfo(getContext());
            if (metaInfo != null) {
                String str = null;
                String string = metaInfo.getString("accsConfigTags", null);
                ALog.m46596i(TAG, "init config from xml", "configtags", string);
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                String[] strArrSplit = string.split("\\|");
                if (strArrSplit == null) {
                    strArrSplit = new String[]{string};
                }
                int length = strArrSplit.length;
                int i13 = 0;
                while (i13 < length) {
                    String str2 = strArrSplit[i13];
                    if (TextUtils.isEmpty(str2)) {
                        i11 = length;
                        strArr = strArrSplit;
                        i12 = i13;
                    } else {
                        int i14 = metaInfo.getInt(str2 + "_accsAppkey", -1);
                        String strValueOf = i14 < 0 ? str : String.valueOf(i14);
                        String string2 = metaInfo.getString(str2 + "_accsAppSecret");
                        String string3 = metaInfo.getString(str2 + "_authCode");
                        boolean z12 = metaInfo.getBoolean(str2 + "_keepAlive", z11);
                        boolean z13 = metaInfo.getBoolean(str2 + "_autoUnit", z11);
                        int i15 = metaInfo.getInt(str2 + "_inappPubkey", -1);
                        int i16 = metaInfo.getInt(str2 + "_channelPubkey", -1);
                        String string4 = metaInfo.getString(str2 + "_inappHost");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str2);
                        i11 = length;
                        sb2.append("_channelHost");
                        String string5 = metaInfo.getString(sb2.toString());
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str2);
                        strArr = strArrSplit;
                        sb3.append("_configEnv");
                        int i17 = metaInfo.getInt(sb3.toString(), 0);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(str2);
                        i12 = i13;
                        sb4.append("_disableChannel");
                        boolean z14 = metaInfo.getBoolean(sb4.toString());
                        if (!TextUtils.isEmpty(strValueOf)) {
                            new Builder().setTag(str2).setConfigEnv(i17).setAppKey(strValueOf).setAppSecret(string2).setAutoCode(string3).setKeepAlive(z12).setAutoUnit(z13).setInappHost(string4).setInappPubKey(i15).setChannelHost(string5).setChannelPubKey(i16).setDisableChannel(z14).build();
                            ALog.m46596i(TAG, "init config from xml", new Object[0]);
                        }
                    }
                    i13 = i12 + 1;
                    length = i11;
                    strArrSplit = strArr;
                    z11 = true;
                    str = null;
                }
                loadedStaticConfig = true;
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "init config from xml", th2, new Object[0]);
        }
    }

    @Deprecated
    public static AccsClientConfig getConfig(String str) {
        int i11 = mEnv;
        for (AccsClientConfig accsClientConfig : (i11 != 1 ? i11 != 2 ? mReleaseConfigs : mDebugConfigs : mPreviewConfigs).values()) {
            if (accsClientConfig.mAppKey.equals(str) && accsClientConfig.mConfigEnv == mEnv) {
                return accsClientConfig;
            }
        }
        ALog.m46595e(TAG, "getConfigByTag return null", "appkey", str);
        return null;
    }

    public static AccsClientConfig getConfigByTag(String str) {
        int i11 = mEnv;
        AccsClientConfig accsClientConfig = (i11 != 1 ? i11 != 2 ? mReleaseConfigs : mDebugConfigs : mPreviewConfigs).get(str);
        if (accsClientConfig == null) {
            ALog.m46595e(TAG, "getConfigByTag return null", Constants.KEY_CONFIG_TAG, str);
        }
        return accsClientConfig;
    }

    public static Context getContext() {
        Context context = mContext;
        if (context != null) {
            return context;
        }
        synchronized (AccsClientConfig.class) {
            Context context2 = mContext;
            if (context2 != null) {
                return context2;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
                mContext = (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return mContext;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccsClientConfig accsClientConfig = (AccsClientConfig) obj;
        if (!this.mInappHost.equals(accsClientConfig.mInappHost) || this.mInappPubKey != accsClientConfig.mInappPubKey || !this.mChannelHost.equals(accsClientConfig.mChannelHost) || this.mChannelPubKey != accsClientConfig.mChannelPubKey || this.mSecurity != accsClientConfig.mSecurity || this.mConfigEnv != accsClientConfig.mConfigEnv || !this.mAppKey.equals(accsClientConfig.mAppKey) || this.mKeepalive != accsClientConfig.mKeepalive || this.mDisableChannel != accsClientConfig.mDisableChannel) {
            return false;
        }
        String str = this.mAuthCode;
        if (str == null ? accsClientConfig.mAuthCode != null : !str.equals(accsClientConfig.mAuthCode)) {
            return false;
        }
        String str2 = this.mAppSecret;
        if (str2 == null ? accsClientConfig.mAppSecret == null : str2.equals(accsClientConfig.mAppSecret)) {
            return this.mTag.equals(accsClientConfig.mTag);
        }
        return false;
    }

    public String getAppKey() {
        return this.mAppKey;
    }

    public String getAppSecret() {
        return this.mAppSecret;
    }

    public String getAuthCode() {
        return this.mAuthCode;
    }

    public String getChannelHost() {
        return this.mChannelHost;
    }

    public int getChannelPubKey() {
        return this.mChannelPubKey;
    }

    public int getConfigEnv() {
        return this.mConfigEnv;
    }

    public boolean getDisableChannel() {
        return this.mDisableChannel;
    }

    public String getInappHost() {
        return this.mInappHost;
    }

    public int getInappPubKey() {
        return this.mInappPubKey;
    }

    public int getSecurity() {
        return this.mSecurity;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isAutoUnit() {
        return this.mAutoUnit;
    }

    public boolean isKeepalive() {
        return this.mKeepalive;
    }

    public String toString() {
        return "AccsClientConfig{Tag=" + this.mTag + ", ConfigEnv=" + this.mConfigEnv + ", AppKey=" + this.mAppKey + ", AppSecret=" + this.mAppSecret + ", InappHost=" + this.mInappHost + ", ChannelHost=" + this.mChannelHost + ", Security=" + this.mSecurity + ", AuthCode=" + this.mAuthCode + ", InappPubKey=" + this.mInappPubKey + ", ChannelPubKey=" + this.mChannelPubKey + ", Keepalive=" + this.mKeepalive + ", AutoUnit=" + this.mAutoUnit + ", DisableChannel=" + this.mDisableChannel + "}";
    }
}
