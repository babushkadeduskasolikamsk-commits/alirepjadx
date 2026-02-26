package com.aliexpress.aer.login.tools.dto;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u0003¨\u0006\u0005"}, m57991d2 = {"mapToLoginVerificationChannel", "", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "toLoginVerificationChannel", "module-login-tools_release"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nVerificationChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerificationChannel.kt\ncom/aliexpress/aer/login/tools/dto/VerificationChannelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1617#2,9:27\n1869#2:36\n1870#2:38\n1626#2:39\n1#3:37\n*S KotlinDebug\n*F\n+ 1 VerificationChannel.kt\ncom/aliexpress/aer/login/tools/dto/VerificationChannelKt\n*L\n13#1:27,9\n13#1:36\n13#1:38\n13#1:39\n13#1:37\n*E\n"})
/* loaded from: classes4.dex */
public final class VerificationChannelKt {

    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerificationChannel.values().length];
            try {
                iArr[VerificationChannel.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerificationChannel.CALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerificationChannel.LIBVERIFY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VerificationChannel.TELEGRAM_VERIFY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VerificationChannel.SMS_SMART_DELIVERY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VerificationChannel.CALL_SMART_DELIVERY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VerificationChannel.EMAIL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final List<LoginVerificationChannel> mapToLoginVerificationChannel(@NotNull List<? extends VerificationChannel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            LoginVerificationChannel loginVerificationChannel = toLoginVerificationChannel((VerificationChannel) it.next());
            if (loginVerificationChannel != null) {
                arrayList.add(loginVerificationChannel);
            }
        }
        return arrayList;
    }

    @Nullable
    public static final LoginVerificationChannel toLoginVerificationChannel(@NotNull VerificationChannel verificationChannel) {
        Intrinsics.checkNotNullParameter(verificationChannel, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[verificationChannel.ordinal()]) {
            case 1:
                return LoginVerificationChannel.SMS;
            case 2:
                return LoginVerificationChannel.CALL;
            case 3:
                return LoginVerificationChannel.LIBVERIFY;
            case 4:
                return LoginVerificationChannel.TELEGRAM_VERIFY;
            case 5:
                return LoginVerificationChannel.SMS_SMART_DELIVERY;
            case 6:
                return LoginVerificationChannel.CALL_SMART_DELIVERY;
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
