package p147d5;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import anet.channel.strategy.C3051g;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import p544r5.AbstractC20664b;
import p733x5.AbstractC22916b;
import p733x5.InterfaceC22915a;

/* renamed from: d5.a */
/* loaded from: classes3.dex */
public class C13968a implements InterfaceC22915a {

    /* renamed from: a */
    public static boolean f41449a = true;

    /* renamed from: d5.a$a */
    public class a implements OrangeConfigListenerV1 {
        public a() {
        }

        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z11) {
            C13968a.this.m49472d(str);
        }
    }

    @Override // p733x5.InterfaceC22915a
    /* renamed from: a */
    public void mo49469a() {
        if (!f41449a) {
            ALog.m14365k("awcn.OrangeConfigImpl", "no orange sdk", null, new Object[0]);
            return;
        }
        try {
            OrangeConfig.getInstance().registerListener(new String[]{"networkSdk"}, new a());
            m49471c("networkSdk", "network_empty_scheme_https_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        } catch (Exception e11) {
            ALog.m14358d("awcn.OrangeConfigImpl", "register fail", null, e11, new Object[0]);
        }
    }

    @Override // p733x5.InterfaceC22915a
    /* renamed from: b */
    public void mo49470b() {
        if (f41449a) {
            OrangeConfig.getInstance().unregisterListener(new String[]{"networkSdk"});
        } else {
            ALog.m14365k("awcn.OrangeConfigImpl", "no orange sdk", null, new Object[0]);
        }
    }

    /* renamed from: c */
    public String m49471c(String... strArr) {
        if (!f41449a) {
            ALog.m14365k("awcn.OrangeConfigImpl", "no orange sdk", null, new Object[0]);
            return null;
        }
        try {
            return OrangeConfig.getInstance().getConfig(strArr[0], strArr[1], strArr[2]);
        } catch (Exception e11) {
            ALog.m14358d("awcn.OrangeConfigImpl", "get config failed!", null, e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: d */
    public void m49472d(String str) {
        if ("networkSdk".equals(str)) {
            int i11 = 0;
            ALog.m14360f("awcn.OrangeConfigImpl", "onConfigUpdate", null, "namespace", str);
            try {
                C3051g.m14335a().m14338d(Boolean.valueOf(m49471c(str, "network_empty_scheme_https_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused) {
            }
            try {
                AbstractC22916b.m72599H(Boolean.valueOf(m49471c(str, "network_spdy_enable_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused2) {
            }
            try {
                AbstractC22916b.m72592A(Boolean.valueOf(m49471c(str, "network_http_cache_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused3) {
            }
            try {
                String strM49471c = m49471c(str, "network_http_cache_flag", null);
                if (strM49471c != null) {
                    AbstractC22916b.m72625x(Long.valueOf(strM49471c).longValue());
                }
            } catch (Exception unused4) {
            }
            try {
                AbstractC3009b.m14118s(Boolean.valueOf(m49471c(str, "network_https_sni_enable_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused5) {
            }
            try {
                AbstractC3009b.m14116q(Boolean.valueOf(m49471c(str, "network_accs_session_bg_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused6) {
            }
            try {
                AbstractC22916b.m72596E(Integer.valueOf(m49471c(str, "network_request_statistic_sample_rate", "10000")).intValue());
            } catch (Exception unused7) {
            }
            try {
                String strM49471c2 = m49471c(str, "network_request_forbidden_bg", null);
                if (!TextUtils.isEmpty(strM49471c2)) {
                    AbstractC22916b.m72623v(Boolean.valueOf(strM49471c2).booleanValue());
                }
            } catch (Exception unused8) {
            }
            try {
                AbstractC22916b.m72601J(m49471c(str, "network_url_white_list_bg", null));
            } catch (Exception unused9) {
            }
            try {
                String strM49471c3 = m49471c(str, "network_biz_white_list_bg", null);
                if (!TextUtils.isEmpty(strM49471c3)) {
                    AbstractC22916b.m72600I(strM49471c3);
                }
            } catch (Exception unused10) {
            }
            try {
                String strM49471c4 = m49471c(str, "network_amdc_preset_hosts", null);
                if (!TextUtils.isEmpty(strM49471c4)) {
                    AbstractC22916b.m72621t(strM49471c4);
                }
            } catch (Exception unused11) {
            }
            try {
                AbstractC3009b.m14117r(Boolean.valueOf(m49471c(str, "network_horse_race_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused12) {
            }
            try {
                AbstractC3009b.m14099B(Boolean.valueOf(m49471c(str, "tnet_enable_header_cache", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused13) {
            }
            try {
                String strM49471c5 = m49471c(str, "network_quic_enable_switch", null);
                if (!TextUtils.isEmpty(strM49471c5)) {
                    AbstractC3009b.m14125z(Boolean.valueOf(strM49471c5).booleanValue());
                }
            } catch (Exception unused14) {
            }
            try {
                AbstractC22916b.m72597F(Boolean.valueOf(m49471c(str, "network_response_buffer_switch", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue());
            } catch (Exception unused15) {
            }
            try {
                String strM49471c6 = m49471c(str, "network_get_session_async_switch", null);
                if (!TextUtils.isEmpty(strM49471c6)) {
                    boolean zBooleanValue = Boolean.valueOf(strM49471c6).booleanValue();
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                    editorEdit.putBoolean("SESSION_ASYNC_OPTIMIZE", zBooleanValue);
                    editorEdit.apply();
                }
            } catch (Exception unused16) {
            }
            try {
                String strM49471c7 = m49471c(str, "network_bg_forbid_request_threshold", null);
                if (!TextUtils.isEmpty(strM49471c7)) {
                    int iIntValue = Integer.valueOf(strM49471c7).intValue();
                    if (iIntValue >= 0) {
                        i11 = iIntValue;
                    }
                    AbstractC22916b.m72622u(i11);
                }
            } catch (Exception unused17) {
            }
            try {
                String strM49471c8 = m49471c(str, "network_normal_thread_pool_executor_size", null);
                if (!TextUtils.isEmpty(strM49471c8)) {
                    AbstractC20664b.m66106b(Integer.valueOf(strM49471c8).intValue());
                }
            } catch (Exception unused18) {
            }
            try {
                String strM49471c9 = m49471c(str, "network_idle_session_close_switch", null);
                if (!TextUtils.isEmpty(strM49471c9)) {
                    AbstractC3009b.m14119t(Boolean.valueOf(strM49471c9).booleanValue());
                }
            } catch (Exception unused19) {
            }
            try {
                String strM49471c10 = m49471c(str, "network_monitor_requests", null);
                if (!TextUtils.isEmpty(strM49471c10)) {
                    AbstractC22916b.m72593B(strM49471c10);
                }
            } catch (Exception unused20) {
            }
            try {
                String strM49471c11 = m49471c(str, "network_session_preset_hosts", null);
                if (!TextUtils.isEmpty(strM49471c11)) {
                    AbstractC3009b.m14115p(strM49471c11);
                }
            } catch (Exception unused21) {
            }
            try {
                String strM49471c12 = m49471c(str, "network_ipv6_blacklist_switch", null);
                if (!TextUtils.isEmpty(strM49471c12)) {
                    AbstractC3009b.m14120u(Boolean.valueOf(strM49471c12).booleanValue());
                }
            } catch (Exception unused22) {
            }
            try {
                String strM49471c13 = m49471c(str, "network_ipv6_blacklist_ttl", null);
                if (!TextUtils.isEmpty(strM49471c13)) {
                    AbstractC3009b.m14121v(Long.valueOf(strM49471c13).longValue());
                }
            } catch (Exception unused23) {
            }
            try {
                String strM49471c14 = m49471c(str, "network_url_degrade_list", null);
                if (!TextUtils.isEmpty(strM49471c14)) {
                    AbstractC22916b.m72626y(strM49471c14);
                }
            } catch (Exception unused24) {
            }
            try {
                String strM49471c15 = m49471c(str, "network_delay_retry_request_no_network", null);
                if (!TextUtils.isEmpty(strM49471c15)) {
                    AbstractC22916b.m72595D(Boolean.valueOf(strM49471c15).booleanValue());
                }
            } catch (Exception unused25) {
            }
            try {
                String strM49471c16 = m49471c(str, "network_bind_service_optimize", null);
                if (!TextUtils.isEmpty(strM49471c16)) {
                    boolean zBooleanValue2 = Boolean.valueOf(strM49471c16).booleanValue();
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                    editorEdit2.putBoolean("SERVICE_OPTIMIZE", zBooleanValue2);
                    editorEdit2.apply();
                }
            } catch (Exception unused26) {
            }
            try {
                String strM49471c17 = m49471c(str, "network_forbid_next_launch_optimize", null);
                if (!TextUtils.isEmpty(strM49471c17)) {
                    boolean zBooleanValue3 = Boolean.valueOf(strM49471c17).booleanValue();
                    SharedPreferences.Editor editorEdit3 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                    editorEdit3.putBoolean("NEXT_LAUNCH_FORBID", zBooleanValue3);
                    editorEdit3.apply();
                }
            } catch (Exception unused27) {
            }
            try {
                String strM49471c18 = m49471c(str, "network_detect_enable_switch", null);
                if (!TextUtils.isEmpty(strM49471c18)) {
                    AbstractC3009b.m14123x(Boolean.valueOf(strM49471c18).booleanValue());
                }
            } catch (Exception unused28) {
            }
            try {
                String strM49471c19 = m49471c(str, "network_ping6_enable_switch", null);
                if (!TextUtils.isEmpty(strM49471c19)) {
                    AbstractC3009b.m14124y(Boolean.valueOf(strM49471c19).booleanValue());
                }
            } catch (Exception unused29) {
            }
            try {
                String strM49471c20 = m49471c(str, "network_ipv6_global_enable_swtich", null);
                if (TextUtils.isEmpty(strM49471c20)) {
                    return;
                }
                AbstractC3009b.m14122w(Boolean.valueOf(strM49471c20).booleanValue());
            } catch (Exception unused30) {
            }
        }
    }
}
