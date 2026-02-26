package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.p127uc.startup.C13232a;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.utility.C13264p;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.internal.setup.i */
/* loaded from: classes5.dex */
public final class C13210i extends AbstractRunnableC13147a {
    public C13210i() {
        this.f39093a = "InitCoreEngineJob";
        this.f39094b = new Pair<>(261, 262);
    }

    @Override // com.p125uc.webview.export.internal.setup.AbstractRunnableC13147a
    /* renamed from: a */
    public final void mo47001a() {
        HashMap map = new HashMap();
        C13194bt c13194bt = C13153af.f39141c;
        if (c13194bt != null) {
            map.put("ucm_corelib_path", c13194bt.soDirPath);
            map.put("ucm_paks_resource_dir", c13194bt.resDirPath);
            Pair<String, String> pair = c13194bt.coreImplModule;
            if (pair != null) {
                map.put("ucm_dex_path", pair.first);
                map.put("ucm_odex_path", c13194bt.coreImplModule.second);
            }
            String str = (String) C13153af.m47014a(UCCore.OPTION_PRIVATE_DATA_DIRECTORY_SUFFIX);
            if (str != null) {
                map.put("ucm_private_data_dir_suffix", str);
            }
            map.put(UCCore.OPTION_DISABLE_CRITICAL_MEMORY_PRESSURE, C13264p.m47406b(C13153af.m47014a(UCCore.OPTION_DISABLE_CRITICAL_MEMORY_PRESSURE)) ? "1" : "0");
            Integer num = (Integer) C13153af.m47014a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS);
            if (num == null) {
                num = num;
            }
            Integer num2 = (Integer) C13153af.m47014a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS_FALLBACK_TIMEOUT);
            if (num2 == null) {
                num2 = num;
            }
            Boolean bool = (Boolean) C13153af.m47014a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS_ENABLE_SERVICE_SPEEDUP);
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            map.put("ucm_multi_process", String.valueOf(num));
            map.put("ucm_multi_process_fallback_timeout", String.valueOf(num2));
            map.put("ucm_multi_process_enable_service_speedup", String.valueOf(bool));
            map.put(UCCore.OPTION_WEBVIEW_MULTI_PROCESS_ENABLE_SECCOMP, C13264p.m47406b(C13153af.m47014a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS_ENABLE_SECCOMP)) ? "1" : "0");
            Integer num3 = (Integer) C13153af.m47014a(UCCore.OPTION_MULTI_PROCESS_STARTUP_TIMEOUT);
            if (num3 == null) {
                num3 = num;
            }
            map.put(UCCore.OPTION_MULTI_PROCESS_STARTUP_TIMEOUT, String.valueOf(num3));
            map.put(UCCore.OPTION_MULTI_PROCESS_DISABLE_FALLBACK_TO_SINGLE_PROCESS, C13264p.m47406b(C13153af.m47014a(UCCore.OPTION_MULTI_PROCESS_DISABLE_FALLBACK_TO_SINGLE_PROCESS)) ? "1" : "0");
            Integer num4 = (Integer) C13153af.m47014a(UCCore.OPTION_GPU_PROCESS_MODE);
            map.put("ucm_gpu_process_mode", String.valueOf(num4 != null ? num4 : 0));
            Integer num5 = (Integer) C13153af.m47014a(UCCore.OPTION_GPU_WARM_UP_TIME);
            if (num5 != null) {
                map.put(UCCore.OPTION_GPU_WARM_UP_TIME, String.valueOf(num5));
            } else {
                map.put(UCCore.OPTION_GPU_WARM_UP_TIME, ShareConstants.PARAMS_INVALID);
            }
            Integer num6 = (Integer) C13153af.m47014a(UCCore.OPTION_GPU_PROC_INIT_TIMEOUT);
            if (num6 != null) {
                map.put(UCCore.OPTION_GPU_PROC_INIT_TIMEOUT, String.valueOf(num6));
            }
            Boolean bool2 = (Boolean) C13153af.m47014a("AloneLauncherThread");
            if (bool2 != null) {
                map.put("AloneLauncherThread", bool2.booleanValue() ? "1" : "0");
            }
            Boolean bool3 = (Boolean) C13153af.m47014a("GPUInfoCache");
            if (bool3 != null) {
                map.put("GPUInfoCache", bool3.booleanValue() ? "1" : "0");
            }
            map.put("ucm_skip_init_setting", String.valueOf(!C13153af.f39140b));
            map.put("ucm_is_hardware_ac", String.valueOf(C13153af.f39143e));
            map.put("ucm_sup", String.valueOf(C13153af.m47011a()));
            Object objM47014a = C13153af.m47014a(UCCore.OPTION_THREAD_WATCHDOG_WATCH_LIST);
            if (objM47014a != null) {
                map.put("ucm_twd_watch_list", String.valueOf(objM47014a));
            }
            Object objM47014a2 = C13153af.m47014a(UCCore.OPTION_TRHEAD_WATCHDOG_ALARM_DURATION);
            if (objM47014a2 != null) {
                map.put("ucm_twd_alarm_duration", String.valueOf(objM47014a2));
            }
            Object objM47014a3 = C13153af.m47014a("twd_dump_rate");
            if (objM47014a3 != null) {
                map.put("ucm_twd_dump_rate", String.valueOf(objM47014a3));
            }
        }
        try {
            C13232a.m47163a(9002, new Object[]{C13153af.f39139a, map});
            C13153af.m47017a(C13153af.a.CORE_LIBRARY_LOADED, new Object[0]);
        } catch (Throwable th2) {
            throw new UCSetupException(3007, th2);
        }
    }
}
