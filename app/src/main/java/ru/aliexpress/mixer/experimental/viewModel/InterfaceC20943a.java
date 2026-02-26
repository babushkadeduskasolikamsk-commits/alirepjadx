package ru.aliexpress.mixer.experimental.viewModel;

import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;

/* renamed from: ru.aliexpress.mixer.experimental.viewModel.a */
/* loaded from: classes6.dex */
public interface InterfaceC20943a {

    /* renamed from: ru.aliexpress.mixer.experimental.viewModel.a$a */
    public static final class a {
        /* renamed from: a */
        public static void m67167a(InterfaceC20943a interfaceC20943a, Integer num, String str) {
        }

        /* renamed from: b */
        public static void m67168b(InterfaceC20943a interfaceC20943a, MixerResponseBody source) {
            Intrinsics.checkNotNullParameter(source, "source");
        }

        /* renamed from: c */
        public static void m67169c(InterfaceC20943a interfaceC20943a, Integer num, String str) {
        }

        /* renamed from: d */
        public static void m67170d(InterfaceC20943a interfaceC20943a, C20919c response) {
            Intrinsics.checkNotNullParameter(response, "response");
        }

        /* renamed from: e */
        public static void m67171e(InterfaceC20943a interfaceC20943a, C20919c response) {
            Intrinsics.checkNotNullParameter(response, "response");
        }

        /* renamed from: f */
        public static void m67172f(InterfaceC20943a interfaceC20943a, C20919c source) {
            Intrinsics.checkNotNullParameter(source, "source");
        }
    }

    /* renamed from: a */
    void mo15927a(C20919c c20919c);

    /* renamed from: b */
    void mo15928b(C20919c c20919c);

    /* renamed from: c */
    void mo15929c(MixerResponseBody mixerResponseBody);

    /* renamed from: d */
    void mo15930d(Integer num, String str);

    /* renamed from: e */
    void mo15931e(C20919c c20919c);

    /* renamed from: f */
    void mo15932f(Integer num, String str);
}
