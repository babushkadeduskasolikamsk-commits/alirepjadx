package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import android.os.Parcel;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.identifiers.impl.q */
/* loaded from: classes5.dex */
public final class C15479q implements InterfaceC15464b {

    /* renamed from: a */
    public final C15468f f45848a;

    @VisibleForTesting
    public C15479q(@NotNull C15468f c15468f) {
        this.f45848a = c15468f;
    }

    @Override // io.appmetrica.analytics.identifiers.impl.InterfaceC15464b
    @NotNull
    /* renamed from: a */
    public final C15465c mo53604a(@NotNull Context context) {
        C15465c c15465c;
        try {
            try {
                try {
                    try {
                        C15465c c15465cM53614b = m53614b(context);
                        try {
                            this.f45848a.m53607b(context);
                            return c15465cM53614b;
                        } catch (Throwable unused) {
                            return c15465cM53614b;
                        }
                    } catch (C15474l e11) {
                        String message = e11.getMessage();
                        if (message == null) {
                            message = "No yandex adv_id service";
                        }
                        c15465c = new C15465c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message, 2);
                        this.f45848a.m53607b(context);
                        return c15465c;
                    } catch (Throwable th2) {
                        return new C15465c(IdentifierStatus.UNKNOWN, null, "exception while fetching yandex adv_id: " + th2.getMessage(), 2);
                    }
                } catch (C15469g e12) {
                    String message2 = e12.getMessage();
                    if (message2 == null) {
                        message2 = "unknown exception while binding yandex adv_id service";
                    }
                    c15465c = new C15465c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message2, 2);
                    this.f45848a.m53607b(context);
                    return c15465c;
                }
            } catch (Throwable unused2) {
                return c15465c;
            }
        } finally {
            try {
                this.f45848a.m53607b(context);
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: b */
    public final C15465c m53614b(Context context) {
        C15481s c15481s = (C15481s) ((InterfaceC15483u) this.f45848a.m53606a(context));
        c15481s.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
            c15481s.f45850a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            parcelObtain = Parcel.obtain();
            parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
                c15481s.f45850a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                boolean z11 = parcelObtain2.readInt() != 0;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return new C15465c(IdentifierStatus.OK, new C15463a("yandex", string, Boolean.valueOf(z11)), null, 4);
            } finally {
            }
        } finally {
        }
    }

    public C15479q() {
        this(new C15468f(AbstractC15480r.f45849a, C15478p.f45847a, "yandex"));
    }
}
