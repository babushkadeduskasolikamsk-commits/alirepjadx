package com.p125uc.webview.export.extension;

import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IGlobalSettings;
import com.p125uc.webview.export.internal.interfaces.InvokeObject;
import com.p125uc.webview.export.internal.utility.C13253e;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.HashSet;
import java.util.Set;

@Api
/* loaded from: classes5.dex */
public abstract class UCSettings implements InvokeObject {
    public static final String CD_RESOURCE_DISABLE_SW_SCRIPTCACHE_LIST = "crwp_disable_sw_scriptcache_list";
    public static final String CD_RESOURCE_EMBED_SURFACE_EMBED_VIEW_ENABLE_LIST = "crwp_embed_surface_embed_view_enable_list";
    public static final String CD_RESOURCE_EMBED_VIEW_REATTACH_LIST = "crwp_embed_view_reattach_list";
    public static final String CD_RESOURCE_ENABLE_IMG_ERROR_INFO = "enable_img_error_info";
    public static final String CD_RESOURCE_FOCUS_AUTO_POPUP_INPUT_WHITELIST = "u4_focus_auto_popup_input_list";
    public static final String CD_RESOURCE_HYBRID_RENDER_EMBED_VIEW_ENABLE_LIST = "crwp_hybrid_render_embed_view_enable_list";
    public static final String CD_RESOURCE_STAT_FILTER_LIST = "stat_filter_list";
    public static final String KEY_ADBLOCK_WHITE_LIST = "resadwhitelist";
    public static final String KEY_COOKIES_BLACKLIST_FOR_JS = "CookiesBlacklistForJs";
    public static final String KEY_DISABLE_ACCELERATE_CANVAS = "DisableAccelerateCanvas";

    @Deprecated
    public static final String KEY_DISABLE_FLOAT_VIDEO_VIEW = "video_fixed_sw_hostlist";

    @Deprecated
    public static final String KEY_DISABLE_VIDEO_RESUME = "disable_video_resume";
    public static final String KEY_DISCARDABLE_FREE_IF_HAS_GPU_DECODE = "DiscardableFreeIfHasGpuDecode";

    @Deprecated
    public static final String KEY_DONOT_PAUSE_AFTER_EXIT_VIDEO_FULLSCREEN = "crsp_npef";

    @Deprecated
    public static final String KEY_DONOT_PAUSE_AFTER_SHOW_MODE_CHANGED = "crsp_npsmc";
    public static final String KEY_ENABLE_VIDEO_AUTO_PLAY_LIST = "video_play_gesture_whitelist";
    public static final String KEY_MEM_CACHE_PAGE_COUNT = "CachePageNumber";
    public static final String KEY_MEM_DISCARDABLE_LIMIT_BYTE = "DiscardableLimitBytes";
    public static final String KEY_MEM_DISCARDABLE_RELEASE_FOR_ALLOC_FAILED_SWITCH = "DiscardableReleaseForAllocFailedSwitch";
    public static final String KEY_MEM_DISCARDABLE_RELEASE_FREE_AFTER_SECOND = "DiscardableReleaseFreeAfterSecond";
    public static final String KEY_MEM_DISCARDABLE_RELEASE_FREE_AFTER_TIME_SWITCH = "DiscardableReleaseFreeAfterTimeSwitch";
    public static final String KEY_MEM_DISCARDABLE_RELEASE_FREE_UNTIL_BYTE = "DiscardableReleaseFreeUntilByte";
    public static final String KEY_MEM_GR_DISCARDABLE_LIMIT_BYTE = "GrDiscardableLimitByte";
    public static final String KEY_MEM_GR_RESOURCE_CACHE_LIMIT_BYTE = "GrResourceCacheLimitByte";
    public static final String KEY_NIGHT_MODE_COLOR = "NightModeColor";

    @Deprecated
    public static final String KEY_NO_DISPLAY_WANING_WHEN_PLAY_MEDIA_ON_MOBILE_NETWORK = "crsp_nwomn";
    public static final String KEY_USE_RAW_VIDEO_CONTROLS = "u4xr_video_st_list";

    @Deprecated
    public static final String KEY_VIDEO_ENTER_VIEW_FULLSCREEN_ONLY = "crsp_fsa_bl";

    @Deprecated
    public static final String KEY_VIDEO_SUPPORT_RAW_CONTROLS_ATTR = "crsp_sp_rc";
    public static final String KEY_WEBAUDIO_DISABLE_DEFAULT_DECODER = "crsp_wddd";

    /* renamed from: a */
    private static Set<String> f38966a;

    static {
        HashSet hashSet = new HashSet();
        f38966a = hashSet;
        hashSet.add("u4xr_video_st_list");
        f38966a.add(KEY_VIDEO_SUPPORT_RAW_CONTROLS_ATTR);
        f38966a.add(KEY_VIDEO_ENTER_VIEW_FULLSCREEN_ONLY);
        f38966a.add(KEY_DISABLE_FLOAT_VIDEO_VIEW);
        f38966a.add("video_play_gesture_whitelist");
        f38966a.add(KEY_ADBLOCK_WHITE_LIST);
        f38966a.add(CD_RESOURCE_STAT_FILTER_LIST);
        f38966a.add(KEY_NIGHT_MODE_COLOR);
        f38966a.add("u4_focus_auto_popup_input_list");
        f38966a.add("crwp_hybrid_render_embed_view_enable_list");
        f38966a.add("crwp_embed_surface_embed_view_enable_list");
        f38966a.add("crwp_embed_view_reattach_list");
        f38966a.add("crwp_disable_sw_scriptcache_list");
        f38966a.add("enable_img_error_info");
        f38966a.add("CachePageNumber");
        f38966a.add(KEY_DISCARDABLE_FREE_IF_HAS_GPU_DECODE);
        f38966a.add("DiscardableLimitBytes");
        f38966a.add("DiscardableReleaseFreeAfterTimeSwitch");
        f38966a.add("DiscardableReleaseFreeAfterSecond");
        f38966a.add("DiscardableReleaseFreeUntilByte");
        f38966a.add("DiscardableReleaseForAllocFailedSwitch");
        f38966a.add("GrDiscardableLimitByte");
        f38966a.add("GrResourceCacheLimitByte");
        f38966a.add("CookiesBlacklistForJs");
    }

    public static boolean getGlobalBoolValue(String str) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        if (iGlobalSettingsM46943f != null) {
            return iGlobalSettingsM46943f.getBoolValue(str);
        }
        return false;
    }

    public static int getGlobalIntValue(String str) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        if (iGlobalSettingsM46943f != null) {
            return iGlobalSettingsM46943f.getIntValue(str);
        }
        return -1;
    }

    public static String getGlobalStringValue(String str) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        return iGlobalSettingsM46943f != null ? iGlobalSettingsM46943f.getStringValue(str) : "";
    }

    @Deprecated
    public static boolean isEnableCustomErrorPage() {
        return true;
    }

    public static void setGlobalBoolValue(String str, boolean z11) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        if (iGlobalSettingsM46943f != null) {
            iGlobalSettingsM46943f.setBoolValue(str, z11);
        }
    }

    public static void setGlobalIntValue(String str, int i11) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        if (iGlobalSettingsM46943f != null) {
            iGlobalSettingsM46943f.setIntValue(str, i11);
        }
    }

    public static void setGlobalStringValue(String str, String str2) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        if (iGlobalSettingsM46943f != null) {
            iGlobalSettingsM46943f.setStringValue(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void updateBussinessInfo(int r6, int r7, java.lang.String r8, java.lang.Object r9) {
        /*
            com.uc.webview.export.internal.interfaces.UCMobileWebKit r0 = com.p125uc.webview.export.internal.SDKFactory.m46938d()
            if (r0 == 0) goto L55
            java.util.Set<java.lang.String> r1 = com.p125uc.webview.export.extension.UCSettings.f38966a
            boolean r1 = r1.contains(r8)
            if (r1 == 0) goto L55
            boolean r1 = r9 instanceof java.lang.String[]
            if (r1 == 0) goto L49
            r1 = r9
            java.lang.String[] r1 = (java.lang.String[]) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
        L1b:
            int r4 = r1.length
            if (r3 >= r4) goto L35
            r4 = r1[r3]
            java.lang.String r4 = r4.trim()
            int r5 = r4.length()
            if (r5 == 0) goto L32
            r2.append(r4)
            java.lang.String r4 = "^^"
            r2.append(r4)
        L32:
            int r3 = r3 + 1
            goto L1b
        L35:
            int r1 = r2.length()
            if (r1 <= 0) goto L49
            int r9 = r2.length()
            int r9 = r9 + (-2)
            r2.setLength(r9)
            java.lang.String r9 = r2.toString()
            goto L52
        L49:
            boolean r1 = r9 instanceof java.lang.String
            if (r1 == 0) goto L50
            java.lang.String r9 = (java.lang.String) r9
            goto L52
        L50:
            java.lang.String r9 = ""
        L52:
            r0.updateBussinessInfo(r6, r7, r8, r9)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.extension.UCSettings.updateBussinessInfo(int, int, java.lang.String, java.lang.Object):void");
    }

    public static void updateDynamicSettings(String str, String str2) {
        C13253e.m47287a(str, str2);
    }

    @Deprecated
    public void setEnableFastScroller(boolean z11) {
        Log.m47247w("UCSettings", "setEnableFastScroller not override");
    }

    @Deprecated
    public void setEnableUCProxy(boolean z11) {
        Log.m47247w("UCSettings", "setEnableUCProxy deprecated");
    }

    @Deprecated
    public void setForceUCProxy(boolean z11) {
        Log.m47247w("UCSettings", "setForceUCProxy deprecated");
    }

    public void setStringValue(String str, String str2) {
        invoke(304, new Object[]{str, str2});
    }

    @Deprecated
    public void setUCCookieType(int i11) {
        Log.m47247w("UCSettings", "setUCCookieType deprecated");
    }
}
