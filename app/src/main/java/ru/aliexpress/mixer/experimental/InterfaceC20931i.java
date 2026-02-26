package ru.aliexpress.mixer.experimental;

import he0.C15111b;
import kotlin.jvm.internal.Intrinsics;
import ne0.C19444m;
import ne0.InterfaceC19446o;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;

/* renamed from: ru.aliexpress.mixer.experimental.i */
/* loaded from: classes3.dex */
public interface InterfaceC20931i {

    /* renamed from: ru.aliexpress.mixer.experimental.i$a */
    /* loaded from: classes6.dex */
    public static final class a implements InterfaceC20931i {

        /* renamed from: a */
        public static final a f62081a = new a();

        @Override // ru.aliexpress.mixer.experimental.InterfaceC20931i
        /* renamed from: a */
        public InterfaceC20930h mo57793a(InterfaceC20933k.c key, C19444m templateContext, InterfaceC19446o widgetControllerProvider) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(templateContext, "templateContext");
            Intrinsics.checkNotNullParameter(widgetControllerProvider, "widgetControllerProvider");
            return null;
        }

        @Override // ru.aliexpress.mixer.experimental.InterfaceC20931i
        /* renamed from: b */
        public void mo57794b(C15111b widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
        }

        @Override // ru.aliexpress.mixer.experimental.InterfaceC20931i
        /* renamed from: c */
        public InterfaceC20930h mo57795c(C19444m templateContext, InterfaceC19446o widgetControllerProvider) {
            Intrinsics.checkNotNullParameter(templateContext, "templateContext");
            Intrinsics.checkNotNullParameter(widgetControllerProvider, "widgetControllerProvider");
            return null;
        }
    }

    /* renamed from: a */
    InterfaceC20930h mo57793a(InterfaceC20933k.c cVar, C19444m c19444m, InterfaceC19446o interfaceC19446o);

    /* renamed from: b */
    void mo57794b(C15111b c15111b);

    /* renamed from: c */
    InterfaceC20930h mo57795c(C19444m c19444m, InterfaceC19446o interfaceC19446o);
}
