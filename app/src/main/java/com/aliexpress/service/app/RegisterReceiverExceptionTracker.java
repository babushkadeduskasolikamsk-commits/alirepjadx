package com.aliexpress.service.app;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class RegisterReceiverExceptionTracker {

    /* renamed from: a */
    public static final RegisterReceiverExceptionTracker f25152a = new RegisterReceiverExceptionTracker();

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/service/app/RegisterReceiverExceptionTracker$RegisterReceiverException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "mud_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RegisterReceiverException extends Exception {

        @NotNull
        private final Throwable cause;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegisterReceiverException(@NotNull Throwable cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
        }

        @Override // java.lang.Throwable
        @NotNull
        public Throwable getCause() {
            return this.cause;
        }
    }

    /* renamed from: a */
    public static final void m30715a(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throwable.getMessage();
        C21415i.m68740b().m68743e(new RegisterReceiverException(throwable));
    }
}
