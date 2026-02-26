package androidx.camera.view.internal;

import androidx.camera.core.ImageCapture;
import p315j$.util.Objects;

/* loaded from: classes3.dex */
public class ScreenFlashUiInfo {

    /* renamed from: a */
    public final ProviderType f4750a;

    /* renamed from: b */
    public final ImageCapture.InterfaceC0943i f4751b;

    public enum ProviderType {
        PREVIEW_VIEW,
        SCREEN_FLASH_VIEW
    }

    public ScreenFlashUiInfo(ProviderType providerType, ImageCapture.InterfaceC0943i interfaceC0943i) {
        this.f4750a = providerType;
        this.f4751b = interfaceC0943i;
    }

    /* renamed from: a */
    public ProviderType m5425a() {
        return this.f4750a;
    }

    /* renamed from: b */
    public ImageCapture.InterfaceC0943i m5426b() {
        return this.f4751b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenFlashUiInfo)) {
            return false;
        }
        ScreenFlashUiInfo screenFlashUiInfo = (ScreenFlashUiInfo) obj;
        return this.f4750a == screenFlashUiInfo.f4750a && Objects.equals(this.f4751b, screenFlashUiInfo.f4751b);
    }

    public int hashCode() {
        return Objects.hash(this.f4750a, this.f4751b);
    }
}
