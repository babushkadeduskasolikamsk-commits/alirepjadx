package uc0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import org.android.netutil.UtilTool;
import org.android.spdy.spduLog;

/* renamed from: uc0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC22203b {

    /* renamed from: a */
    public static boolean f65854a = true;

    /* renamed from: b */
    public static SharedPreferences f65855b;

    /* renamed from: uc0.b$a */
    public static class a implements OrangeConfigListenerV1 {
        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z11) throws NumberFormatException {
            AbstractC22203b.m70751l(str);
        }
    }

    /* renamed from: b */
    public static String m70741b(String str, String str2) {
        if (!f65854a) {
            spduLog.Logi("tnetsdk.RemoteConfigImp", "no orange sdk");
            return null;
        }
        try {
            return OrangeConfig.getInstance().getConfig("tnet4Android_sdk", str, str2);
        } catch (Exception unused) {
            spduLog.Logi("tnetsdk.RemoteConfigImp", "can not get config");
            return null;
        }
    }

    /* renamed from: c */
    public static long m70742c(String str, long j11) {
        try {
            SharedPreferences sharedPreferences = f65855b;
            if (sharedPreferences != null) {
                return sharedPreferences.getLong(str, j11);
            }
        } catch (Exception unused) {
        }
        return j11;
    }

    /* renamed from: d */
    public static String m70743d(String str, String str2) {
        try {
            SharedPreferences sharedPreferences = f65855b;
            if (sharedPreferences != null) {
                return sharedPreferences.getString(str, str2);
            }
        } catch (Exception unused) {
        }
        return str2;
    }

    /* renamed from: e */
    public static boolean m70744e(String str, boolean z11) {
        try {
            SharedPreferences sharedPreferences = f65855b;
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean(str, z11);
            }
        } catch (Exception unused) {
        }
        return z11;
    }

    /* renamed from: f */
    public static Boolean m70745f(Context context, String str) {
        try {
            Class<?> cls = Class.forName("com.taobao.android.ab.api.ABGlobal");
            Boolean bool = (Boolean) cls.getDeclaredMethod("isFeatureOpened", Context.class, String.class).invoke(cls, context, str);
            bool.booleanValue();
            spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "[isABGlobalFeatureOpened]", "featureName", str, "status", bool);
            return bool;
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "[isABGlobalFeatureOpened]", th2);
            return null;
        }
    }

    /* renamed from: g */
    public static void m70746g(Context context) {
        if (!f65854a || context == null) {
            spduLog.Logi("tnetsdk.RemoteConfigImp", "RemoteConfigImp register fail");
            return;
        }
        try {
            OrangeConfig.getInstance().registerListener(new String[]{"tnet4Android_sdk"}, new a());
        } catch (Exception unused) {
        }
        f65855b = context.getSharedPreferences("tnet_android_config", 0);
        AbstractC22204c.m70830x0(m70744e("tlog_enable_switch", true));
        AbstractC22204c.m70790d0(m70744e("jni_tlog_enable_switch", true));
        AbstractC22204c.m70792e0(m70742c("jni_tlog_xquic_level", 2L));
        AbstractC22204c.m70776T(m70744e("app_lifecycle_listener_enable_switch", true));
        AbstractC22204c.m70806l0(m70744e("multi_network_enable_switch", true));
        AbstractC22204c.m70781Y(m70744e("connect_fast_timeout_switch", true));
        AbstractC22204c.m70816q0(m70742c("quic_connect_timeout_ms", 5000L));
        AbstractC22204c.m70832y0(m70742c("tcp_connect_timeout_ms", 6000L));
        AbstractC22204c.m70759D0(m70744e("tunnel_proxy_enable_switch", true));
        AbstractC22204c.m70755B0(m70744e("tunnel_datagram_switch", true));
        AbstractC22204c.m70802j0(m70744e("mpquic_enable_switch", true));
        AbstractC22204c.m70828w0(m70744e("request_read_idle_timeout_switch", true));
        AbstractC22204c.m70786b0(m70744e("http3_opt_dev_enable", true));
        AbstractC22204c.m70788c0(m70744e("http_zstd_enable", true));
        AbstractC22204c.m70772P(m70744e("agent_free_enable", true));
        AbstractC22204c.m70779W(m70744e("channel_mem_opt_enable", false));
        AbstractC22204c.m70810n0(m70744e("multipath_network_upper_enable", true));
        AbstractC22204c.m70818r0(m70744e("quic_init_opt_enable", true));
        AbstractC22204c.m70822t0(m70744e("quic_so_plugin_load_enable", true));
        AbstractC22204c.m70773Q(m70744e("allow_quic_load_degrade_use_enable", true));
        try {
            AbstractC22204c.m70782Z(m70743d("connect_fast_timeout_host_white_list", ""));
            AbstractC22204c.m70808m0(m70743d("multi_network_harmony_white_list", ""));
            AbstractC22204c.m70761E0(m70743d("weak_network_force_cellular_host_white_list", ""));
            AbstractC22204c.m70800i0(m70743d("mpquic_connect_compensate_host_white_list", ""));
            AbstractC22204c.m70804k0(m70743d("mpquic_request_add_speed_url_white_list", ""));
            AbstractC22204c.m70824u0(m70743d("request_idle_timeout_parameter_config", ""));
            AbstractC22204c.m70770N(m70743d("mpquic_parameter_config", ""));
            AbstractC22204c.m70757C0(m70743d("tunnel_parameter_config", ""));
            AbstractC22204c.m70777U(m70743d("multi_network_background_brand_block_list", ""));
            AbstractC22204c.m70771O(m70743d("accs_parameter_config", ""));
            if ("com.taobao.taobao".equals(UtilTool.getProcessName())) {
                AbstractC22204c.m70798h0(m70743d("mpquic_connect_add_speed_host_white_list", "[\"umsgacs.m.taobao.com\"]"));
            }
            Boolean boolM70745f = m70745f(context, "tnet_connect_fast_timeout_ab_enable");
            if (boolM70745f != null) {
                AbstractC22204c.m70780X(boolM70745f.booleanValue());
            }
            Boolean boolM70745f2 = m70745f(context, "tnet_connect_multi_network_ab_exp");
            if (boolM70745f2 != null) {
                AbstractC22204c.m70784a0(boolM70745f2.booleanValue());
            }
            Boolean boolM70745f3 = m70745f(context, "tnet_tunnel_closed");
            if (boolM70745f3 != null) {
                AbstractC22204c.m70834z0(boolM70745f3.booleanValue());
            }
            Boolean boolM70745f4 = m70745f(context, "tnet_tunnel_datagram_switch");
            if (boolM70745f4 != null) {
                AbstractC22204c.m70753A0(boolM70745f4.booleanValue());
            }
            Boolean boolM70745f5 = m70745f(context, "tnet_request_read_idle_timeout_ab_enable");
            if (boolM70745f5 != null) {
                AbstractC22204c.m70826v0(boolM70745f5.booleanValue());
            }
            Boolean boolM70745f6 = m70745f(context, "tnet_body_read_idle_timeout_ab_exp");
            if (boolM70745f6 != null) {
                AbstractC22204c.m70778V(boolM70745f6.booleanValue());
            }
            Boolean boolM70745f7 = m70745f(context, "tnet_mpquic_compensate_enable");
            if (boolM70745f7 != null) {
                AbstractC22204c.m70796g0(boolM70745f7.booleanValue());
            }
            Boolean boolM70745f8 = m70745f(context, "tnet_mpquic_add_speed_enable");
            if (boolM70745f8 != null) {
                AbstractC22204c.m70794f0(boolM70745f8.booleanValue());
            }
            Boolean boolM70745f9 = m70745f(context, "tnet_amdc_mp_disable");
            if (boolM70745f9 != null) {
                AbstractC22204c.m70774R(boolM70745f9.booleanValue());
            }
            Boolean boolM70745f10 = m70745f(context, "tnet_quic_plugin_load_enbale");
            if (boolM70745f10 != null) {
                AbstractC22204c.m70820s0(boolM70745f10.booleanValue());
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: h */
    public static void m70747h(String str) {
        try {
            SharedPreferences sharedPreferences = f65855b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().remove(str).apply();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: i */
    public static void m70748i(String str, Long l11) {
        try {
            SharedPreferences sharedPreferences = f65855b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putLong(str, l11.longValue()).apply();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: j */
    public static void m70749j(String str, String str2) {
        try {
            SharedPreferences sharedPreferences = f65855b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(str, str2).apply();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public static void m70750k(String str, boolean z11) {
        try {
            SharedPreferences sharedPreferences = f65855b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putBoolean(str, z11).apply();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public static void m70751l(String str) throws NumberFormatException {
        if ("tnet4Android_sdk".equals(str)) {
            try {
                String strM70741b = m70741b("tlog_enable_switch", null);
                if (!TextUtils.isEmpty(strM70741b)) {
                    boolean zBooleanValue = Boolean.valueOf(strM70741b).booleanValue();
                    AbstractC22204c.m70830x0(zBooleanValue);
                    m70750k("tlog_enable_switch", zBooleanValue);
                }
            } catch (Exception unused) {
            }
            try {
                String strM70741b2 = m70741b("jni_tlog_enable_switch", null);
                if (!TextUtils.isEmpty(strM70741b2)) {
                    boolean zBooleanValue2 = Boolean.valueOf(strM70741b2).booleanValue();
                    AbstractC22204c.m70790d0(zBooleanValue2);
                    m70750k("jni_tlog_enable_switch", zBooleanValue2);
                }
            } catch (Exception unused2) {
            }
            try {
                String strM70741b3 = m70741b("jni_tlog_xquic_level", null);
                if (!TextUtils.isEmpty(strM70741b3)) {
                    Long lValueOf = Long.valueOf(strM70741b3);
                    AbstractC22204c.m70792e0(lValueOf.longValue());
                    m70748i("jni_tlog_xquic_level", lValueOf);
                }
            } catch (Exception unused3) {
            }
            try {
                String strM70741b4 = m70741b("app_lifecycle_listener_enable_switch", null);
                if (!TextUtils.isEmpty(strM70741b4)) {
                    boolean zBooleanValue3 = Boolean.valueOf(strM70741b4).booleanValue();
                    AbstractC22204c.m70776T(zBooleanValue3);
                    m70750k("app_lifecycle_listener_enable_switch", zBooleanValue3);
                }
            } catch (Exception unused4) {
            }
            try {
                String strM70741b5 = m70741b("multi_network_enable_switch", null);
                if (!TextUtils.isEmpty(strM70741b5)) {
                    boolean zBooleanValue4 = Boolean.valueOf(strM70741b5).booleanValue();
                    AbstractC22204c.m70806l0(zBooleanValue4);
                    m70750k("multi_network_enable_switch", zBooleanValue4);
                }
            } catch (Exception unused5) {
            }
            try {
                String strM70741b6 = m70741b("tunnel_proxy_enable_switch", null);
                if (!TextUtils.isEmpty(strM70741b6)) {
                    boolean zBooleanValue5 = Boolean.valueOf(strM70741b6).booleanValue();
                    AbstractC22204c.m70759D0(zBooleanValue5);
                    m70750k("tunnel_proxy_enable_switch", zBooleanValue5);
                }
            } catch (Exception unused6) {
            }
            try {
                String strM70741b7 = m70741b("connect_fast_timeout_switch", null);
                if (!TextUtils.isEmpty(strM70741b7)) {
                    boolean zBooleanValue6 = Boolean.valueOf(strM70741b7).booleanValue();
                    AbstractC22204c.m70781Y(zBooleanValue6);
                    m70750k("connect_fast_timeout_switch", zBooleanValue6);
                }
            } catch (Exception unused7) {
            }
            try {
                String strM70741b8 = m70741b("quic_connect_timeout_ms", null);
                if (TextUtils.isEmpty(strM70741b8)) {
                    m70747h("quic_connect_timeout_ms");
                } else {
                    Long lValueOf2 = Long.valueOf(strM70741b8);
                    AbstractC22204c.m70816q0(lValueOf2.longValue());
                    m70748i("quic_connect_timeout_ms", lValueOf2);
                }
            } catch (Exception unused8) {
            }
            try {
                String strM70741b9 = m70741b("tcp_connect_timeout_ms", null);
                if (TextUtils.isEmpty(strM70741b9)) {
                    m70747h("tcp_connect_timeout_ms");
                } else {
                    Long lValueOf3 = Long.valueOf(strM70741b9);
                    AbstractC22204c.m70832y0(lValueOf3.longValue());
                    m70748i("tcp_connect_timeout_ms", lValueOf3);
                }
            } catch (Exception unused9) {
            }
            try {
                String strM70741b10 = m70741b("connect_fast_timeout_host_white_list", null);
                if (TextUtils.isEmpty(strM70741b10)) {
                    m70747h("connect_fast_timeout_host_white_list");
                } else {
                    AbstractC22204c.m70782Z(strM70741b10);
                    m70749j("connect_fast_timeout_host_white_list", strM70741b10);
                }
            } catch (Exception unused10) {
            }
            try {
                String strM70741b11 = m70741b("multi_network_harmony_white_list", null);
                if (TextUtils.isEmpty(strM70741b11)) {
                    m70747h("multi_network_harmony_white_list");
                } else {
                    AbstractC22204c.m70808m0(strM70741b11);
                    m70749j("multi_network_harmony_white_list", strM70741b11);
                }
            } catch (Exception unused11) {
            }
            try {
                String strM70741b12 = m70741b("weak_network_force_cellular_host_white_list", null);
                if (TextUtils.isEmpty(strM70741b12)) {
                    m70747h("weak_network_force_cellular_host_white_list");
                } else {
                    AbstractC22204c.m70761E0(strM70741b12);
                    m70749j("weak_network_force_cellular_host_white_list", strM70741b12);
                }
            } catch (Exception unused12) {
            }
            try {
                String strM70741b13 = m70741b("http3_opt_dev_enable", null);
                if (TextUtils.isEmpty(strM70741b13)) {
                    m70747h("http3_opt_dev_enable");
                } else {
                    boolean zBooleanValue7 = Boolean.valueOf(strM70741b13).booleanValue();
                    AbstractC22204c.m70786b0(zBooleanValue7);
                    m70750k("http3_opt_dev_enable", zBooleanValue7);
                }
            } catch (Exception unused13) {
            }
            try {
                String strM70741b14 = m70741b("mpquic_enable_switch", null);
                if (!TextUtils.isEmpty(strM70741b14)) {
                    boolean zBooleanValue8 = Boolean.valueOf(strM70741b14).booleanValue();
                    AbstractC22204c.m70802j0(zBooleanValue8);
                    m70750k("mpquic_enable_switch", zBooleanValue8);
                }
            } catch (Exception unused14) {
            }
            try {
                String strM70741b15 = m70741b("mpquic_parameter_config", null);
                if (TextUtils.isEmpty(strM70741b15)) {
                    m70747h("mpquic_parameter_config");
                } else {
                    AbstractC22204c.m70770N(strM70741b15);
                    m70749j("mpquic_parameter_config", strM70741b15);
                }
            } catch (Exception unused15) {
            }
            try {
                String strM70741b16 = m70741b("mpquic_connect_compensate_host_white_list", null);
                if (TextUtils.isEmpty(strM70741b16)) {
                    m70747h("mpquic_connect_compensate_host_white_list");
                } else {
                    AbstractC22204c.m70800i0(strM70741b16);
                    m70749j("mpquic_connect_compensate_host_white_list", strM70741b16);
                }
            } catch (Exception unused16) {
            }
            try {
                String strM70741b17 = m70741b("mpquic_connect_add_speed_host_white_list", null);
                if (TextUtils.isEmpty(strM70741b17)) {
                    m70747h("mpquic_connect_add_speed_host_white_list");
                } else {
                    AbstractC22204c.m70798h0(strM70741b17);
                    m70749j("mpquic_connect_add_speed_host_white_list", strM70741b17);
                }
            } catch (Exception unused17) {
            }
            try {
                String strM70741b18 = m70741b("mpquic_request_add_speed_url_white_list", null);
                if (TextUtils.isEmpty(strM70741b18)) {
                    m70747h("mpquic_request_add_speed_url_white_list");
                } else {
                    AbstractC22204c.m70804k0(strM70741b18);
                    m70749j("mpquic_request_add_speed_url_white_list", strM70741b18);
                }
            } catch (Exception unused18) {
            }
            try {
                String strM70741b19 = m70741b("request_read_idle_timeout_switch", null);
                if (TextUtils.isEmpty(strM70741b19)) {
                    m70747h("request_read_idle_timeout_switch");
                } else {
                    boolean zBooleanValue9 = Boolean.valueOf(strM70741b19).booleanValue();
                    AbstractC22204c.m70828w0(zBooleanValue9);
                    m70750k("request_read_idle_timeout_switch", zBooleanValue9);
                }
            } catch (Exception unused19) {
            }
            try {
                String strM70741b20 = m70741b("request_idle_timeout_parameter_config", null);
                if (TextUtils.isEmpty(strM70741b20)) {
                    m70747h("request_idle_timeout_parameter_config");
                } else {
                    AbstractC22204c.m70824u0(strM70741b20);
                    m70749j("request_idle_timeout_parameter_config", strM70741b20);
                }
            } catch (Exception unused20) {
            }
            try {
                String strM70741b21 = m70741b("tunnel_datagram_switch", null);
                if (TextUtils.isEmpty(strM70741b21)) {
                    m70747h("tunnel_datagram_switch");
                } else {
                    boolean zBooleanValue10 = Boolean.valueOf(strM70741b21).booleanValue();
                    AbstractC22204c.m70755B0(zBooleanValue10);
                    m70750k("tunnel_datagram_switch", zBooleanValue10);
                }
            } catch (Exception unused21) {
            }
            try {
                String strM70741b22 = m70741b("tunnel_parameter_config", null);
                if (TextUtils.isEmpty(strM70741b22)) {
                    m70747h("tunnel_parameter_config");
                } else {
                    AbstractC22204c.m70757C0(strM70741b22);
                    m70749j("tunnel_parameter_config", strM70741b22);
                }
            } catch (Exception unused22) {
            }
            try {
                String strM70741b23 = m70741b("multi_network_background_brand_block_list", null);
                if (TextUtils.isEmpty(strM70741b23)) {
                    m70747h("multi_network_background_brand_block_list");
                } else {
                    AbstractC22204c.m70777U(strM70741b23);
                    m70749j("multi_network_background_brand_block_list", strM70741b23);
                }
            } catch (Exception unused23) {
            }
            try {
                String strM70741b24 = m70741b("quic_0rtt_cache_expired_time_ms", null);
                if (TextUtils.isEmpty(strM70741b24)) {
                    m70747h("quic_0rtt_cache_expired_time_ms");
                } else {
                    Long lValueOf4 = Long.valueOf(strM70741b24);
                    AbstractC22204c.m70812o0(lValueOf4.longValue());
                    m70748i("quic_0rtt_cache_expired_time_ms", lValueOf4);
                }
            } catch (Exception unused24) {
            }
            try {
                String strM70741b25 = m70741b("accs_parameter_config", null);
                if (TextUtils.isEmpty(strM70741b25)) {
                    m70747h("accs_parameter_config");
                } else {
                    AbstractC22204c.m70771O(strM70741b25);
                    m70749j("accs_parameter_config", strM70741b25);
                }
            } catch (Exception unused25) {
            }
            try {
                String strM70741b26 = m70741b("http_zstd_enable", null);
                if (TextUtils.isEmpty(strM70741b26)) {
                    m70747h("http_zstd_enable");
                } else {
                    boolean zBooleanValue11 = Boolean.valueOf(strM70741b26).booleanValue();
                    AbstractC22204c.m70788c0(zBooleanValue11);
                    m70750k("http_zstd_enable", zBooleanValue11);
                }
            } catch (Exception unused26) {
            }
            try {
                String strM70741b27 = m70741b("agent_free_enable", null);
                if (TextUtils.isEmpty(strM70741b27)) {
                    m70747h("agent_free_enable");
                } else {
                    boolean zBooleanValue12 = Boolean.valueOf(strM70741b27).booleanValue();
                    AbstractC22204c.m70772P(zBooleanValue12);
                    m70750k("agent_free_enable", zBooleanValue12);
                }
            } catch (Exception unused27) {
            }
            try {
                String strM70741b28 = m70741b("channel_mem_opt_enable", null);
                if (TextUtils.isEmpty(strM70741b28)) {
                    m70747h("channel_mem_opt_enable");
                } else {
                    boolean zBooleanValue13 = Boolean.valueOf(strM70741b28).booleanValue();
                    AbstractC22204c.m70779W(zBooleanValue13);
                    m70750k("channel_mem_opt_enable", zBooleanValue13);
                }
            } catch (Exception unused28) {
            }
            try {
                String strM70741b29 = m70741b("quic_cid_update_enable", null);
                if (!TextUtils.isEmpty(strM70741b29)) {
                    AbstractC22204c.m70814p0(Boolean.valueOf(strM70741b29).booleanValue());
                }
            } catch (Exception unused29) {
            }
            try {
                String strM70741b30 = m70741b("multipath_network_upper_enable", null);
                if (TextUtils.isEmpty(strM70741b30)) {
                    m70747h("multipath_network_upper_enable");
                } else {
                    boolean zBooleanValue14 = Boolean.valueOf(strM70741b30).booleanValue();
                    AbstractC22204c.m70810n0(zBooleanValue14);
                    m70750k("multipath_network_upper_enable", zBooleanValue14);
                }
            } catch (Exception unused30) {
            }
            try {
                String strM70741b31 = m70741b("quic_init_opt_enable", null);
                if (TextUtils.isEmpty(strM70741b31)) {
                    m70747h("quic_init_opt_enable");
                } else {
                    boolean zBooleanValue15 = Boolean.valueOf(strM70741b31).booleanValue();
                    AbstractC22204c.m70818r0(zBooleanValue15);
                    m70750k("quic_init_opt_enable", zBooleanValue15);
                }
            } catch (Exception unused31) {
            }
            try {
                String strM70741b32 = m70741b("quic_so_plugin_load_enable", null);
                if (TextUtils.isEmpty(strM70741b32)) {
                    m70747h("quic_so_plugin_load_enable");
                } else {
                    boolean zBooleanValue16 = Boolean.valueOf(strM70741b32).booleanValue();
                    AbstractC22204c.m70822t0(zBooleanValue16);
                    m70750k("quic_so_plugin_load_enable", zBooleanValue16);
                }
            } catch (Exception unused32) {
            }
            try {
                String strM70741b33 = m70741b("allow_quic_load_degrade_use_enable", null);
                if (TextUtils.isEmpty(strM70741b33)) {
                    m70747h("allow_quic_load_degrade_use_enable");
                } else {
                    boolean zBooleanValue17 = Boolean.valueOf(strM70741b33).booleanValue();
                    AbstractC22204c.m70773Q(zBooleanValue17);
                    m70750k("allow_quic_load_degrade_use_enable", zBooleanValue17);
                }
            } catch (Exception unused33) {
            }
        }
    }
}
