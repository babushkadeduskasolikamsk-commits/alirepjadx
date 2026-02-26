package com.yandex.runtime.view;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import com.yandex.runtime.graphics_state.GraphicsViewState;
import com.yandex.runtime.graphics_state.GraphicsViewType;
import com.yandex.runtime.logging.Logger;
import com.yandex.runtime.vulkan_launcher.VulkanLauncher;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import l60.AbstractC18881a;

/* loaded from: classes4.dex */
public class PlatformViewFactory {
    private static final Set<String> VULKAN_WHITE_LIST = new HashSet(Arrays.asList("Nexus 5X"));

    public enum Attribute {
        MOVABLE,
        NONINTERACTIVE,
        RENDER_DEBUG,
        VULKAN_ENABLED
    }

    public static final Set<Attribute> convertAttributeSet(Context context, AttributeSet attributeSet) {
        HashSet hashSet = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC18881a.f55078j, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18881a.f55079k, false)) {
                hashSet.add(Attribute.MOVABLE);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18881a.f55080l, false)) {
                hashSet.add(Attribute.NONINTERACTIVE);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18881a.f55081m, false)) {
                hashSet.add(Attribute.RENDER_DEBUG);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(AbstractC18881a.f55082n, false)) {
                hashSet.add(Attribute.VULKAN_ENABLED);
            }
            typedArrayObtainStyledAttributes.recycle();
            return hashSet;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public static PlatformView getPlatformView(Context context, Set<Attribute> set) {
        PlatformView platformVulkanSurfaceView;
        if (set == null) {
            set = new HashSet<>();
        }
        boolean zContains = set.contains(Attribute.RENDER_DEBUG);
        int i11 = Build.VERSION.SDK_INT;
        boolean z11 = i11 >= 26 || (i11 >= 24 && VULKAN_WHITE_LIST.contains(Build.MODEL));
        boolean zIsAndroidGo = isAndroidGo(context);
        if (zIsAndroidGo) {
            Logger.warn("Android Go detected. Do not use vulkan.");
        }
        boolean z12 = z11 && !zIsAndroidGo;
        boolean z13 = set.contains(Attribute.VULKAN_ENABLED) || VulkanLauncher.isVulkanEnabled();
        if (!z13) {
            Logger.warn("Vulkan is not enabled. Do not use vulkan.");
        }
        if (set.contains(Attribute.MOVABLE)) {
            GraphicsViewState.logViewCreateAttempt(GraphicsViewType.OPEN_GL);
            platformVulkanSurfaceView = new PlatformGLTextureView(context, zContains);
        } else if (z12 && z13) {
            GraphicsViewState.logViewCreateAttempt(GraphicsViewType.VULKAN);
            try {
                platformVulkanSurfaceView = new PlatformVulkanSurfaceView(context, zContains);
            } catch (RuntimeException e11) {
                Logger.error("Failed to create Vulkan view: " + e11.getMessage());
                Logger.error("Falling back to OpenGL view");
            }
        } else {
            platformVulkanSurfaceView = null;
        }
        if (platformVulkanSurfaceView == null) {
            GraphicsViewState.logViewCreateAttempt(GraphicsViewType.OPEN_GL);
            platformVulkanSurfaceView = new PlatformGLSurfaceView(context, zContains);
        }
        if (set.contains(Attribute.NONINTERACTIVE)) {
            platformVulkanSurfaceView.setNoninteractive(true);
        }
        return platformVulkanSurfaceView;
    }

    private static boolean isAndroidGo(Context context) {
        return ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
    }
}
