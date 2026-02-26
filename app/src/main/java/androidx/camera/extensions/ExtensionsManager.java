package androidx.camera.extensions;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.InterfaceC1174q;
import androidx.camera.extensions.impl.InitializerImpl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* loaded from: classes3.dex */
public final class ExtensionsManager {

    /* renamed from: c */
    public static final Object f4140c = new Object();

    /* renamed from: d */
    public static ExtensionsManager f4141d;

    /* renamed from: a */
    public final ExtensionsAvailability f4142a;

    /* renamed from: b */
    public final C1208b f4143b;

    /* renamed from: androidx.camera.extensions.ExtensionsManager$1 */
    class C12051 implements InitializerImpl.OnExtensionsInitializedCallback {
        final /* synthetic */ InterfaceC1174q val$cameraProvider;
        final /* synthetic */ CallbackToFutureAdapter.C1421a val$completer;

        public C12051(CallbackToFutureAdapter.C1421a c1421a, InterfaceC1174q interfaceC1174q) {
            this.val$completer = c1421a;
            this.val$cameraProvider = interfaceC1174q;
        }

        public void onFailure(int i11) {
            AbstractC0967c1.m3808c("ExtensionsManager", "Failed to initialize extensions");
            this.val$completer.m5632c(ExtensionsManager.m4732a(ExtensionsAvailability.LIBRARY_UNAVAILABLE_ERROR_LOADING, this.val$cameraProvider));
        }

        public void onSuccess() {
            AbstractC0967c1.m3806a("ExtensionsManager", "Successfully initialized extensions");
            this.val$completer.m5632c(ExtensionsManager.m4732a(ExtensionsAvailability.LIBRARY_AVAILABLE, this.val$cameraProvider));
        }
    }

    /* renamed from: androidx.camera.extensions.ExtensionsManager$2 */
    class C12062 implements InitializerImpl.OnExtensionsDeinitializedCallback {
        final /* synthetic */ CallbackToFutureAdapter.C1421a val$completer;

        public C12062(CallbackToFutureAdapter.C1421a c1421a) {
            this.val$completer = c1421a;
        }

        public void onFailure(int i11) {
            this.val$completer.m5635f(new Exception("Failed to deinitialize extensions."));
        }

        public void onSuccess() {
            this.val$completer.m5632c(null);
        }
    }

    public enum ExtensionsAvailability {
        LIBRARY_AVAILABLE,
        LIBRARY_UNAVAILABLE_ERROR_LOADING,
        LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION,
        NONE
    }

    public ExtensionsManager(ExtensionsAvailability extensionsAvailability, InterfaceC1174q interfaceC1174q) {
        this.f4142a = extensionsAvailability;
        this.f4143b = new C1208b(interfaceC1174q);
    }

    /* renamed from: a */
    public static ExtensionsManager m4732a(ExtensionsAvailability extensionsAvailability, InterfaceC1174q interfaceC1174q) {
        synchronized (f4140c) {
            try {
                ExtensionsManager extensionsManager = f4141d;
                if (extensionsManager != null) {
                    return extensionsManager;
                }
                ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, interfaceC1174q);
                f4141d = extensionsManager2;
                return extensionsManager2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
