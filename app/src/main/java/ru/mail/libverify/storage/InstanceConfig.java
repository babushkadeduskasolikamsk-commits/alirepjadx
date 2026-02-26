package ru.mail.libverify.storage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import eh0.C14256c;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import ru.mail.libverify.p579m.InterfaceC21156c;
import ru.mail.verify.core.storage.InstanceConfig$PropertyType;
import sf0.C21529a;
import uf0.InterfaceC22236o;
import vf0.InterfaceC22497a;
import xf0.InterfaceC22983a;

/* loaded from: classes6.dex */
public interface InstanceConfig {
    boolean checkInstanceHasNewerVersion(@Nullable String str);

    String decryptServerMessage(@NonNull String str, @NonNull String str2) throws DecryptionError;

    @NonNull
    Map<String, String> getApiEndpoints();

    @Nullable
    String getApiProxyDomain();

    String getApplicationKey();

    String getApplicationName();

    /* synthetic */ File getCacheFolder();

    @NonNull
    /* synthetic */ Context getContext();

    /* synthetic */ Locale getCurrentLocale();

    String getExtendedPhoneInfo();

    String getHashedId();

    @NonNull
    /* synthetic */ String getId();

    /* synthetic */ Integer getIntProperty(InstanceConfig$PropertyType instanceConfig$PropertyType);

    @NonNull
    InterfaceC21156c getKnownSmsFinder();

    InterfaceC22236o getNetwork();

    @NonNull
    PhoneNumberUtil getPhoneNumberUtil();

    InterfaceC22497a getRegistrar();

    @NonNull
    C14256c getScreenState();

    String getServerKey();

    @NonNull
    C21529a getSimCardData();

    /* synthetic */ String getStringProperty(InstanceConfig$PropertyType instanceConfig$PropertyType);

    @Nullable
    /* synthetic */ String getStringPropertySync(InstanceConfig$PropertyType instanceConfig$PropertyType);

    @NonNull
    InterfaceC22983a getTimeProvider();

    boolean isCallUiFeatureEnable();

    @NonNull
    /* synthetic */ Boolean isDisabledSimDataSend();

    boolean isLowBattery();
}
