package ru.mail.libverify.controls;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;

/* loaded from: classes6.dex */
public interface VerificationListener {
    void OnCallInDescriptorChanged(@Nullable VerificationApi.C21030b c21030b);

    void OnCallUIDescriptorChanged(@Nullable VerificationApi.C21031c c21031c);

    void OnIsLastRouteChanged(boolean z11);

    void OnMessengerDescriptorChanged(@Nullable VerificationApi.C21033e c21033e);

    void OnMobileIdDescriptorChanged(@Nullable VerificationApi.C21034f c21034f);

    void onCompleted(@NonNull String str, @NonNull String str2, @NonNull String str3);

    void onCompletedWithUserId(@NonNull String str, @NonNull String str2, @NonNull String str3);

    void onError(VerificationApi.FailReason failReason);

    void onIvrTimeoutUpdated();

    void onPhoneNumberSearchResult(@NonNull String str);

    void onProgress(boolean z11);

    void onSmsCodeReceived(@NonNull String str);

    void onStateChanged(VerificationController.State state);
}
