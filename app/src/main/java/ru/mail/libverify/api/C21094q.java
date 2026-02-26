package ru.mail.libverify.api;

import ag0.AbstractC0224h;
import ag0.AbstractC0229m;
import ag0.AbstractC0232p;
import ag0.InterfaceC0217a;
import android.os.Handler;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.Pair;
import bg0.C3380a;
import bg0.C3384e;
import bg0.C3390k;
import bg0.C3391l;
import bg0.C3395p;
import bh0.AbstractC3402a;
import ch0.C3696e;
import dagger.internal.C13996b;
import dg0.C14038c;
import dg0.C14045j;
import dg0.C14046k;
import dg0.C14047l;
import dg0.C14048m;
import dh0.C14050a;
import eh0.C14257d;
import f90.InterfaceC14459a;
import fg0.InterfaceC14489a;
import gf0.AbstractC14834h;
import hh0.AbstractC15131a;
import ia0.InterfaceC15348a;
import if0.C15388e;
import ih0.InterfaceC15398a;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import jf0.C17498a;
import jf0.C17499b;
import p315j$.util.concurrent.ConcurrentHashMap;
import p764y.C23082f;
import pf0.C20180e;
import pf0.C20181f;
import rf0.InterfaceC20808d;
import rg0.InterfaceC20816a;
import ru.mail.libverify.api.C21088o;
import ru.mail.libverify.api.InterfaceC21073j;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.api.common.DetailStatus;
import ru.mail.libverify.api.common.Status;
import ru.mail.libverify.notifications.C21213n;
import ru.mail.libverify.p567a.AbstractC21027a;
import ru.mail.libverify.p568c.C21121g;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p570f.C21126c;
import ru.mail.libverify.p571g.C21127a;
import ru.mail.libverify.p571g.C21128b;
import ru.mail.libverify.p573h.C21136f;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p576k.C21148k;
import ru.mail.libverify.p577l.C21150f;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.libverify.p579m.C21163j;
import ru.mail.libverify.p579m.C21166m;
import ru.mail.libverify.p579m.C21169p;
import ru.mail.libverify.p580n.C21176b;
import ru.mail.libverify.p580n.InterfaceC21179e;
import ru.mail.libverify.p581n0.C21194i;
import ru.mail.libverify.p581n0.InterfaceC21186a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21226j;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p582o0.C21217a;
import ru.mail.libverify.p582o0.EnumC21220d;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.p588t.C21242a0;
import ru.mail.libverify.p588t.C21244b0;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.libverify.platform.core.ServiceType;
import ru.mail.libverify.storage.InstanceConfig;
import ru.mail.verify.core.utils.ClientException;
import ru.mail.verify.core.utils.ServerException;
import ru.mail.verify.core.utils.json.JsonParseException;
import uf0.C22238q;
import uf0.InterfaceC22222a;
import uf0.InterfaceC22224c;
import uf0.InterfaceC22225d;
import ug0.HandlerC22240a;
import ug0.InterfaceC22243d;
import vf0.InterfaceC22497a;
import vg0.AbstractC22499a;
import xf0.InterfaceC22983a;
import yg0.C23216e;

/* renamed from: ru.mail.libverify.api.q */
/* loaded from: classes6.dex */
public final class C21094q implements VerificationApi, InterfaceC22224c, InterfaceC21073j, InterfaceC22243d {

    /* renamed from: A */
    public final C3384e f62588A;

    /* renamed from: B */
    public final C21242a0 f62589B;

    /* renamed from: C */
    public final C17499b f62590C;

    /* renamed from: D */
    public C21166m f62591D;

    /* renamed from: E */
    public C21163j f62592E;

    /* renamed from: F */
    public C15388e f62593F;

    /* renamed from: G */
    public C21050b0 f62594G;

    /* renamed from: H */
    public C21244b0 f62595H;

    /* renamed from: I */
    public final C14257d f62596I;

    /* renamed from: J */
    public final AbstractC21027a.a f62597J;

    /* renamed from: K */
    public final AtomicReference f62598K;

    /* renamed from: L */
    public final InterfaceC21179e f62599L;

    /* renamed from: M */
    public final ConcurrentHashMap f62600M;

    /* renamed from: a */
    public final InterfaceC21267y f62601a;

    /* renamed from: b */
    public final C21088o f62602b;

    /* renamed from: f */
    public final C21176b f62606f;

    /* renamed from: g */
    public final C21053c0 f62607g;

    /* renamed from: h */
    public final InterfaceC14459a f62608h;

    /* renamed from: i */
    public final InterfaceC14459a f62609i;

    /* renamed from: j */
    public final InterfaceC14459a f62610j;

    /* renamed from: l */
    public final j f62612l;

    /* renamed from: m */
    public final InterfaceC21117b f62613m;

    /* renamed from: n */
    public final AtomicReference f62614n;

    /* renamed from: o */
    public final C3696e f62615o;

    /* renamed from: p */
    public final InterfaceC22225d f62616p;

    /* renamed from: q */
    public final InterfaceC15398a f62617q;

    /* renamed from: r */
    public final C21121g f62618r;

    /* renamed from: s */
    public final InterfaceC14459a f62619s;

    /* renamed from: t */
    public final InterfaceC14489a f62620t;

    /* renamed from: u */
    public final InterfaceC22983a f62621u;

    /* renamed from: v */
    public final InterfaceC14459a f62622v;

    /* renamed from: w */
    public final Thread.UncaughtExceptionHandler f62623w;

    /* renamed from: x */
    public final RejectedExecutionHandler f62624x;

    /* renamed from: y */
    public final InterfaceC14459a f62625y;

    /* renamed from: z */
    public final InterfaceC14459a f62626z;

    /* renamed from: c */
    public final HashSet f62603c = new HashSet();

    /* renamed from: d */
    public final HashSet f62604d = new HashSet();

    /* renamed from: e */
    public final HashSet f62605e = new HashSet();

    /* renamed from: k */
    public final HashSet f62611k = new HashSet();

    /* renamed from: ru.mail.libverify.api.q$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62627a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f62628b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f62629c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f62630d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f62631e;

        /* renamed from: f */
        public static final /* synthetic */ int[] f62632f;

        /* renamed from: g */
        public static final /* synthetic */ int[] f62633g;

        /* renamed from: h */
        public static final /* synthetic */ int[] f62634h;

        static {
            int[] iArr = new int[ServiceType.values().length];
            f62634h = iArr;
            try {
                iArr[ServiceType.Huawei.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62634h[ServiceType.Firebase.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC21234a.values().length];
            f62633g = iArr2;
            try {
                iArr2[EnumC21234a.VERIFY_API_IPC_CONNECT_RESULT_RECEIVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62633g[EnumC21234a.API_INTERNAL_SILENT_EXCEPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62633g[EnumC21234a.API_INTERNAL_UNHANDLED_EXCEPTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_START_VERIFICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_COMPLETE_VERIFICATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_RESET_VERIFICATION_CODE_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_CANCEL_VERIFICATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_REQUEST_NEW_SMS_CODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_CHECK_PHONE_NUMBER.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_REQUEST_IVR.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_VERIFY_SMS_CODE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_REQUEST_VERIFICATION_STATE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_REQUEST_VERIFICATION_STATES.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_CHECK_ACCOUNT_VERIFICATION.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_SET_LOCALE.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_SET_DISABLE_SIM_DATA_SEND.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_SET_API_ENDPOINTS.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_SET_PROXY_ENDPOINT.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_REMOVE_PROXY_ENDPOINT.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_SEARCH_PHONE_ACCOUNTS.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_CHECK_NETWORK.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_RESET.ordinal()] = 22;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_SIGN_OUT.ordinal()] = 23;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_SOFT_SIGN_OUT.ordinal()] = 24;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_PREPARE_2FA_CHECK.ordinal()] = 25;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_CHECK_ACCOUNT_VERIFICATION_BY_SMS.ordinal()] = 26;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_REQUEST_GCM_TOKEN.ordinal()] = 27;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f62633g[EnumC21234a.GCM_MESSAGE_RECEIVED.ordinal()] = 28;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f62633g[EnumC21234a.GCM_SERVER_INFO_RECEIVED.ordinal()] = 29;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f62633g[EnumC21234a.GCM_FETCHER_INFO_RECEIVED.ordinal()] = 30;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f62633g[EnumC21234a.GCM_TOKEN_UPDATED.ordinal()] = 31;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f62633g[EnumC21234a.GCM_TOKEN_UPDATE_FAILED.ordinal()] = 32;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f62633g[EnumC21234a.GCM_TOKEN_REFRESHED.ordinal()] = 33;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f62633g[EnumC21234a.GCM_NO_GOOGLE_PLAY_SERVICES_INSTALLED.ordinal()] = 34;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f62633g[EnumC21234a.NETWORK_STATE_CHANGED.ordinal()] = 35;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_NOTIFICATION_CONFIRM.ordinal()] = 36;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_NOTIFICATION_CANCEL.ordinal()] = 37;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_SMS_RECEIVED.ordinal()] = 38;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_CALL_RECEIVED.ordinal()] = 39;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_SMS_RETRIEVER_SMS_RECEIVED.ordinal()] = 40;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f62633g[EnumC21234a.SMS_RETRIEVER_MANAGER_SUBSCRIBE_FAILED.ordinal()] = 41;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f62633g[EnumC21234a.SMS_RETRIEVER_MANAGER_SUBSCRIBE_SUCCEEDED.ordinal()] = 42;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f62633g[EnumC21234a.SMS_RETRIEVER_MANAGER_WAIT_TIMEOUT.ordinal()] = 43;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_IPC_SMS_MESSAGE_RECEIVED.ordinal()] = 44;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_IPC_CANCEL_NOTIFICATION_RECEIVED.ordinal()] = 45;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_IPC_FETCHER_STARTED_RECEIVED.ordinal()] = 46;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_IPC_FETCHER_STOPPED_RECEIVED.ordinal()] = 47;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_FETCHER_START_WITH_CHECK.ordinal()] = 48;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_SETTINGS_CHECK.ordinal()] = 49;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_SETTINGS_BATTERY_STATE_CHANGED.ordinal()] = 50;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f62633g[EnumC21234a.SERVICE_SETTINGS_NOTIFICATION_UNBLOCK.ordinal()] = 51;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_SETTINGS_SHOWN.ordinal()] = 52;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_SETTINGS_REPORT_REUSE.ordinal()] = 53;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_SETTINGS_REPORT_SPAM.ordinal()] = 54;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_SETTINGS_BLOCK.ordinal()] = 55;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_HISTORY_SHORTCUT_CREATED.ordinal()] = 56;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_HISTORY_OPENED.ordinal()] = 57;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_GET_INFO.ordinal()] = 58;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f62633g[EnumC21234a.UI_NOTIFICATION_OPENED.ordinal()] = 59;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f62633g[EnumC21234a.SMS_STORAGE_ADDED.ordinal()] = 60;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f62633g[EnumC21234a.SMS_STORAGE_CLEARED.ordinal()] = 61;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f62633g[EnumC21234a.SMS_STORAGE_SMS_DIALOG_REMOVED.ordinal()] = 62;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f62633g[EnumC21234a.SMS_STORAGE_SMS_REMOVED.ordinal()] = 63;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f62633g[EnumC21234a.SMS_STORAGE_SMS_DIALOG_REQUESTED.ordinal()] = 64;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f62633g[EnumC21234a.SMS_STORAGE_SMS_DIALOGS_REQUESTED.ordinal()] = 65;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f62633g[EnumC21234a.ACCOUNT_CHECKER_COMPLETED.ordinal()] = 66;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f62633g[EnumC21234a.ACCOUNT_CHECKER_REQUEST_SMS_INFO.ordinal()] = 67;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f62633g[EnumC21234a.ACCOUNT_CHECKER_SMS_PARSING_STARTED.ordinal()] = 68;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f62633g[EnumC21234a.ACCOUNT_CHECKER_SMS_PARSING_COMPLETED.ordinal()] = 69;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f62633g[EnumC21234a.APPLICATION_CHECKER_COMPLETED.ordinal()] = 70;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f62633g[EnumC21234a.FETCHER_MANAGER_FETCHER_STARTED.ordinal()] = 71;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f62633g[EnumC21234a.FETCHER_MANAGER_FETCHER_STOPPED.ordinal()] = 72;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f62633g[EnumC21234a.FETCHER_MANAGER_MESSAGE_RECEIVED.ordinal()] = 73;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f62633g[EnumC21234a.FETCHER_MANAGER_SERVER_INFO_RECEIVED.ordinal()] = 74;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_HANDLE_SERVER_FAILURE.ordinal()] = 75;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f62633g[EnumC21234a.VERIFY_API_HANDLE_REQUEST_FAILURE.ordinal()] = 76;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f62633g[EnumC21234a.PHONE_NUMBER_CHECKER_NEW_CHECK_STARTED.ordinal()] = 77;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f62633g[EnumC21234a.POPUP_CONTAINER_NOTIFICATION_ADDED.ordinal()] = 78;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f62633g[EnumC21234a.POPUP_CONTAINER_NOTIFICATION_REMOVED.ordinal()] = 79;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f62633g[EnumC21234a.NOTIFICATION_BAR_MANAGER_ONGOING_NOTIFICATION_SHOWN.ordinal()] = 80;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f62633g[EnumC21234a.SERVER_ACTION_RESULT.ordinal()] = 81;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f62633g[EnumC21234a.SERVER_ACTION_FAILURE.ordinal()] = 82;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f62633g[EnumC21234a.SESSION_CONTAINER_ADDED_SESSION.ordinal()] = 83;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f62633g[EnumC21234a.SESSION_CONTAINER_REMOVED_SESSION.ordinal()] = 84;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f62633g[EnumC21234a.SAFETY_NET_RESPONE_RECEIVED.ordinal()] = 85;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f62633g[EnumC21234a.VERIFICATION_SESSION_STATE_CHANGED.ordinal()] = 86;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f62633g[EnumC21234a.VERIFICATION_SESSION_FETCHER_INFO_RECEIVED.ordinal()] = 87;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                f62633g[EnumC21234a.VERIFICATION_SESSION_CALL_IN_EXECUTED.ordinal()] = 88;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f62633g[EnumC21234a.VERIFICATION_SESSION_CALL_IN_SEND_STATS.ordinal()] = 89;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f62633g[EnumC21234a.VERIFICATION_SESSION_MOBILEID_RESULTS_RECEIVED.ordinal()] = 90;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f62633g[EnumC21234a.API_SHUTDOWN.ordinal()] = 91;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f62633g[EnumC21234a.APP_MOVE_TO_BACKGROUND.ordinal()] = 92;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f62633g[EnumC21234a.APP_MOVE_TO_FOREGROUND.ordinal()] = 93;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f62633g[EnumC21234a.FEATURE_REPOSITORY_INIT.ordinal()] = 94;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f62633g[EnumC21234a.FEATURE_REPOSITORY_REINIT.ordinal()] = 95;
            } catch (NoSuchFieldError unused97) {
            }
            int[] iArr3 = new int[C21127a.f.a.values().length];
            f62632f = iArr3;
            try {
                iArr3[C21127a.f.a.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f62632f[C21127a.f.a.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused99) {
            }
            int[] iArr4 = new int[InterfaceC21073j.a.values().length];
            f62631e = iArr4;
            try {
                iArr4[InterfaceC21073j.a.PACKAGE_UPDATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f62631e[InterfaceC21073j.a.PACKAGE_REMOVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f62631e[InterfaceC21073j.a.RESTART.ordinal()] = 3;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f62631e[InterfaceC21073j.a.TIMER.ordinal()] = 4;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f62631e[InterfaceC21073j.a.SMS_TEMPLATES_CHECK.ordinal()] = 5;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f62631e[InterfaceC21073j.a.NOTIFICATION_SETTINGS_CHANGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f62631e[InterfaceC21073j.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused106) {
            }
            int[] iArr5 = new int[l.values().length];
            f62630d = iArr5;
            try {
                iArr5[l.CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f62630d[l.ACTUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused108) {
            }
            int[] iArr6 = new int[C21148k.c.values().length];
            f62629c = iArr6;
            try {
                iArr6[C21148k.c.GCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f62629c[C21148k.c.FETCHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f62629c[C21148k.c.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused111) {
            }
            int[] iArr7 = new int[C21136f.c.values().length];
            f62628b = iArr7;
            try {
                iArr7[C21136f.c.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f62628b[C21136f.c.READY_SERVICE_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f62628b[C21136f.c.CONNECTION_TIMEOUT_EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f62628b[C21136f.c.GENERAL_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f62628b[C21136f.c.FAILED_TO_FIND_READY_SERVICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f62628b[C21136f.c.FAILED_TO_FIND_TARGET_SESSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused117) {
            }
            int[] iArr8 = new int[C21128b.a.c.values().length];
            f62627a = iArr8;
            try {
                iArr8[C21128b.a.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f62627a[C21128b.a.c.PING.ordinal()] = 2;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f62627a[C21128b.a.c.PING_V2.ordinal()] = 3;
            } catch (NoSuchFieldError unused120) {
            }
            try {
                f62627a[C21128b.a.c.VERIFIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused121) {
            }
            try {
                f62627a[C21128b.a.c.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused122) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.q$b */
    public class b implements AbstractC21027a.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22225d f62635a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC22983a f62636b;

        public b(InterfaceC22225d interfaceC22225d, InterfaceC22983a interfaceC22983a) {
            this.f62635a = interfaceC22225d;
            this.f62636b = interfaceC22983a;
        }

        @Override // ru.mail.libverify.p567a.AbstractC21027a.a
        /* renamed from: a */
        public final void mo67381a() {
            AbstractC15131a.m52853b("VerificationApi", "lifecycleObserver: background");
            this.f62635a.mo52131a(AbstractC21235e.m68295a(EnumC21234a.APP_MOVE_TO_BACKGROUND, Long.valueOf(this.f62636b.mo72843b())));
        }

        @Override // ru.mail.libverify.p567a.AbstractC21027a.a
        public final void onResume() {
            AbstractC15131a.m52853b("VerificationApi", "lifecycleObserver: foreground");
            this.f62635a.mo52131a(AbstractC21235e.m68295a(EnumC21234a.APP_MOVE_TO_FOREGROUND, Long.valueOf(this.f62636b.mo72843b())));
        }
    }

    /* renamed from: ru.mail.libverify.api.q$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jLongValue;
            C21094q.this.f62601a.mo68335g();
            C21217a.a aVarM68234d = ((InterfaceC22222a) C21094q.this.f62619s.get()).mo52128a().m68233c(EnumC21234a.SERVICE_SETTINGS_CHECK.name()).m68234d("settings_action_type", InterfaceC21073j.a.TIMER.name());
            C21094q c21094q = C21094q.this;
            Long lValueOf = null;
            Long lMo50321e = c21094q.f62601a.mo68331c().mo50321e("api_settings_timeout", null);
            if (lMo50321e == null || lMo50321e.longValue() <= 0) {
                AbstractC15131a.m52853b("VerificationApi", "use default timeout for settings check");
                jLongValue = 86400000;
            } else {
                jLongValue = lMo50321e.longValue();
                Long lMo50321e2 = c21094q.f62601a.mo68331c().mo50321e("api_settings_timestamp", null);
                if (lMo50321e2 != null) {
                    long jMo72843b = c21094q.f62621u.mo72843b() - lMo50321e2.longValue();
                    if (jMo72843b >= 0) {
                        lValueOf = Long.valueOf(jMo72843b);
                    }
                }
                if (lValueOf != null && lValueOf.longValue() > 0 && jLongValue > lValueOf.longValue()) {
                    jLongValue -= lValueOf.longValue();
                    if (jLongValue <= 43200000) {
                        jLongValue = 43200000;
                    }
                }
                AbstractC15131a.m52855d("VerificationApi", "timeout for the next settings check %d", Long.valueOf(jLongValue));
            }
            aVarM68234d.m68232b(jLongValue).m68235e().m68236f();
            ((InterfaceC22222a) C21094q.this.f62619s.get()).mo52128a().m68233c(EnumC21234a.GCM_REFRESH_TOKEN.name()).m68234d("gcm_token_check_type", EnumC21220d.PERIODIC.name()).m68232b(172800000L).m68235e().m68236f();
        }
    }

    /* renamed from: ru.mail.libverify.api.q$d */
    public class d implements C21136f.b {

        /* renamed from: a */
        public final /* synthetic */ C21128b f62638a;

        public d(C21128b c21128b) {
            this.f62638a = c21128b;
        }

        @Override // ru.mail.libverify.p573h.C21136f.b
        /* renamed from: a */
        public final void mo67722a(C21136f.c cVar) {
            AbstractC15131a.m52863l("VerificationApi", "post cancel notification result %s for %s ", cVar, this.f62638a);
        }
    }

    /* renamed from: ru.mail.libverify.api.q$e */
    public class e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C21090o1 f62639a;

        public e(C21090o1 c21090o1) {
            this.f62639a = c21090o1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f62639a.m67591S();
            C21094q.this.f62606f.m68119Z(this.f62639a);
        }
    }

    /* renamed from: ru.mail.libverify.api.q$f */
    public class f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f62641a;

        /* renamed from: b */
        public final /* synthetic */ VerificationApi.CancelReason f62642b;

        public f(String str, VerificationApi.CancelReason cancelReason) {
            this.f62641a = str;
            this.f62642b = cancelReason;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC15131a.m52863l("VerificationApi", "cancel verification for session %s by reason %s", this.f62641a, this.f62642b);
            C21090o1 c21090o1M67523j = C21094q.this.f62602b.m67523j(this.f62641a);
            C21094q.this.f62596I.m50339b(this.f62641a);
            if (c21090o1M67523j != null) {
                C21094q.this.f62606f.m68134j(c21090o1M67523j, this.f62642b);
                c21090o1M67523j.m67603Y();
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.q$g */
    public class g implements AbstractC3402a.a {

        /* renamed from: a */
        public final /* synthetic */ String[] f62644a;

        /* renamed from: b */
        public final /* synthetic */ Runnable f62645b;

        public g(String[] strArr, Runnable runnable) {
            this.f62644a = strArr;
            this.f62645b = runnable;
        }

        @Override // bh0.AbstractC3402a.a
        /* renamed from: a */
        public final void mo15235a(String str) {
            AbstractC15131a.m52855d("VerificationApi", "permission %s granted", str);
        }

        @Override // bh0.AbstractC3402a.a
        /* renamed from: b */
        public final void mo15237b(String str) {
            AbstractC15131a.m52859h("VerificationApi", "permission %s denied", str);
        }

        @Override // bh0.AbstractC3402a.a
        /* renamed from: a */
        public final void mo15236a(boolean z11) {
            AbstractC15131a.m52855d("VerificationApi", "permission request %s completed (%s)", Arrays.toString(this.f62644a), Boolean.valueOf(z11));
            if (this.f62645b != null) {
                C21094q.this.f62616p.mo52130a().post(this.f62645b);
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.q$h */
    public class h implements InterfaceC21117b {
        @Override // ru.mail.libverify.p568c.InterfaceC21117b
        /* renamed from: a */
        public final HandlerC22240a mo67723a() {
            return C21094q.this.f62616p.mo52130a();
        }

        @Override // ru.mail.libverify.p568c.InterfaceC21117b
        /* renamed from: b */
        public final InterfaceC15398a mo67724b() {
            return C21094q.this.f62617q;
        }

        @Override // ru.mail.libverify.p568c.InterfaceC21117b
        /* renamed from: c */
        public InterfaceC20816a mo67725c() {
            return C21094q.this.f62601a.mo68331c();
        }

        @Override // ru.mail.libverify.p568c.InterfaceC21117b
        /* renamed from: d */
        public final ExecutorService mo67726d() {
            return C21094q.this.f62616p.mo52135d();
        }

        @Override // ru.mail.libverify.p568c.InterfaceC21117b
        /* renamed from: e */
        public final InterfaceC21267y mo67727e() {
            return C21094q.this.f62601a;
        }

        public h() {
        }
    }

    /* renamed from: ru.mail.libverify.api.q$i */
    public class i extends h {
        @Override // ru.mail.libverify.api.C21094q.h, ru.mail.libverify.p568c.InterfaceC21117b
        /* renamed from: c */
        public final InterfaceC20816a mo67725c() {
            return C21094q.this.f62601a.mo68331c();
        }

        public i() {
            super();
        }
    }

    /* renamed from: ru.mail.libverify.api.q$j */
    public class j implements InterfaceC20808d {

        /* renamed from: a */
        public volatile ThreadPoolExecutor f62649a;

        /* renamed from: b */
        public volatile ThreadPoolExecutor f62650b;

        /* renamed from: ru.mail.libverify.api.q$j$a */
        public class a implements ThreadFactory {
            public a() {
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("libverify_fetcher_connection");
                thread.setUncaughtExceptionHandler(C21094q.this.f62623w);
                return thread;
            }
        }

        /* renamed from: ru.mail.libverify.api.q$j$b */
        public class b implements ThreadFactory {
            public b() {
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("libverify_fetcher_worker");
                thread.setUncaughtExceptionHandler(C21094q.this.f62623w);
                return thread;
            }
        }

        @Override // rf0.InterfaceC20808d
        /* renamed from: a */
        public final ExecutorService mo66650a() {
            if (this.f62649a == null) {
                synchronized (this) {
                    try {
                        if (this.f62649a == null) {
                            this.f62649a = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new b(), C21094q.this.f62624x);
                        }
                    } finally {
                    }
                }
            }
            return this.f62649a;
        }

        @Override // rf0.InterfaceC20808d
        /* renamed from: b */
        public final boolean mo66651b() {
            return C21094q.this.f62602b.m67522i();
        }

        @Override // rf0.InterfaceC20808d
        /* renamed from: c */
        public final ExecutorService mo66652c() {
            if (this.f62650b == null) {
                synchronized (this) {
                    try {
                        if (this.f62650b == null) {
                            this.f62650b = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), C21094q.this.f62624x);
                        }
                    } finally {
                    }
                }
            }
            return this.f62650b;
        }

        public j() {
        }
    }

    /* renamed from: ru.mail.libverify.api.q$k */
    public class k {
        /* renamed from: a */
        public final C21090o1 m67728a(String str) {
            C21094q c21094q = C21094q.this;
            if (c21094q.f62591D == null) {
                c21094q.f62591D = new C21166m(c21094q.f62613m);
            }
            C21166m c21166m = c21094q.f62591D;
            C21094q c21094q2 = C21094q.this;
            if (c21094q2.f62592E == null) {
                c21094q2.f62592E = new C21163j(c21094q2.f62613m, c21094q2.f62606f);
            }
            C21163j c21163j = c21094q2.f62592E;
            C21094q c21094q3 = C21094q.this;
            if (c21094q3.f62593F == null) {
                c21094q3.f62593F = new C15388e(c21094q3.f62613m);
            }
            C15388e c15388e = c21094q3.f62593F;
            C21094q c21094q4 = C21094q.this;
            return new C21090o1(c21166m, c21163j, c15388e, c21094q4.f62621u, c21094q4.f62613m, str, c21094q4.f62620t, c21094q4.f62606f);
        }

        public k() {
        }
    }

    /* renamed from: ru.mail.libverify.api.q$l */
    public enum l {
        ACTUAL,
        CHANGED,
        UPDATING
    }

    public C21094q(InterfaceC22225d interfaceC22225d, InterfaceC21267y interfaceC21267y, InterfaceC15398a interfaceC15398a, C21121g c21121g, InterfaceC14459a interfaceC14459a, InterfaceC14459a interfaceC14459a2, InterfaceC14459a interfaceC14459a3, InterfaceC14459a interfaceC14459a4, InterfaceC14459a interfaceC14459a5, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, RejectedExecutionHandler rejectedExecutionHandler, InterfaceC14489a interfaceC14489a, C14050a c14050a, InterfaceC22983a interfaceC22983a, C17499b c17499b, InterfaceC21179e interfaceC21179e) {
        this.f62612l = new j();
        h hVar = new h();
        this.f62613m = hVar;
        this.f62614n = new AtomicReference();
        this.f62596I = new C14257d();
        this.f62598K = new AtomicReference(null);
        this.f62600M = new ConcurrentHashMap();
        AbstractC21222f.m68249b(interfaceC14459a4);
        this.f62599L = interfaceC21179e;
        this.f62616p = interfaceC22225d;
        this.f62617q = interfaceC15398a;
        this.f62618r = c21121g;
        this.f62619s = interfaceC14459a;
        this.f62622v = interfaceC14459a2;
        this.f62623w = uncaughtExceptionHandler;
        this.f62624x = rejectedExecutionHandler;
        this.f62625y = interfaceC14459a5;
        this.f62626z = interfaceC14459a3;
        this.f62620t = interfaceC14489a;
        this.f62590C = c17499b;
        this.f62621u = interfaceC22983a;
        AbstractC21114z.m67755b(interfaceC21267y.getContext());
        this.f62601a = interfaceC21267y;
        this.f62588A = new C3384e(interfaceC21267y);
        ((InterfaceC21186a) interfaceC14459a5.get()).mo68163b();
        this.f62606f = new C21176b(interfaceC22983a, interfaceC14459a4);
        this.f62607g = new C21053c0(new i());
        this.f62602b = new C21088o(hVar, new k());
        this.f62609i = C13996b.m49557c(new InterfaceC15348a() { // from class: ru.mail.libverify.api.e0
            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return this.f62478a.m67692Y0();
            }
        });
        this.f62608h = C13996b.m49557c(new InterfaceC15348a() { // from class: ru.mail.libverify.api.h0
            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return this.f62489a.m67693Z0();
            }
        });
        this.f62610j = C13996b.m49557c(new InterfaceC15348a() { // from class: ru.mail.libverify.api.i0
            @Override // ia0.InterfaceC15348a
            public final Object get() {
                return this.f62493a.m67696a1();
            }
        });
        this.f62615o = new C3696e(hVar, uncaughtExceptionHandler);
        this.f62595H = new C21244b0(interfaceC21267y);
        this.f62589B = new C21242a0(hVar);
        c14050a.m49696a();
        this.f62597J = new b(interfaceC22225d, interfaceC22983a);
        interfaceC22225d.mo52134c(this);
    }

    /* renamed from: B0 */
    private void m67636B0(String str) {
        AbstractC15131a.m52861j("VerificationApi", "gcm message received");
        try {
            C21128b c21128b = (C21128b) AbstractC22499a.m71794a(str, C21128b.class);
            c21128b.m67932c(C21148k.c.GCM);
            m67688T0(c21128b);
        } catch (JsonParseException e11) {
            AbstractC21222f.m68250c("VerificationApi", "failed to process server notification with unexpected json", e11);
        }
    }

    /* renamed from: H0 */
    private void m67643H0(String str) {
        AbstractC15131a.m52863l("VerificationApi", "received fetcher info %s", str);
        try {
            C21150f c21150f = (C21150f) AbstractC22499a.m71794a(str, C21150f.class);
            try {
                AbstractC15131a.m52863l("VerificationApi", "received fetcher info %s", c21150f);
                ((C21126c) this.f62608h.get()).m67872p(c21150f);
            } catch (Exception e11) {
                AbstractC21222f.m68250c("VerificationApi", "failed to process fetcher info", e11);
            }
        } catch (JsonParseException e12) {
            AbstractC21222f.m68250c("VerificationApi", "failed to parse fetcher info json", e12);
        }
    }

    /* renamed from: K0 */
    private void m67647K0() {
        this.f62620t.mo50992b("last_session", this.f62616p.mo52130a(), 500L, new Runnable() { // from class: ru.mail.libverify.api.o0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62545a.m67690V0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public /* synthetic */ void m67660W0() {
        AbstractC21027a.a aVar = this.f62597J;
        if (aVar != null) {
            AbstractC21027a.m67380h(aVar);
        } else {
            AbstractC21222f.m68250c("VerificationApi", null, new NullPointerException("lifecycleObserver is null when unregister"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public /* synthetic */ void m67662X0() {
        AbstractC21027a.a aVar = this.f62597J;
        if (aVar != null) {
            AbstractC21027a.m67376d(aVar);
        } else {
            AbstractC21222f.m68250c("VerificationApi", null, new NullPointerException("lifecycleObserver is null when register"));
        }
    }

    /* renamed from: Z */
    public static C21148k.b m67663Z(C21127a c21127a) {
        return c21127a.m67904n() == C21127a.g.MOBILEID ? C21148k.b.MOBILEID : c21127a.m67904n() == C21127a.g.DO_ATTEMPT ? C21148k.b.DO_ATTEMPT : c21127a.m67893c() != null ? C21148k.b.ROUTE_INFO : c21127a.m67891a() != null ? C21148k.b.ROUTE_INFO : c21127a.m67903m() != null ? C21148k.b.ROUTE_INFO : c21127a.m67898h() != null ? C21148k.b.ROUTE_INFO : C21148k.b.SERVER_INFO;
    }

    /* renamed from: c0 */
    private void m67664c0(String str) {
        C21128b c21128bM67456e = this.f62607g.m67456e(str);
        if (c21128bM67456e == null) {
            AbstractC15131a.m52859h("VerificationApi", "notification with id %s doesn't exist", str);
            return;
        }
        if (!c21128bM67456e.m67936g().m67960u()) {
            AbstractC15131a.m52859h("VerificationApi", "notification with id %s is not allowed to be confirmed", str);
            return;
        }
        C21128b.a aVarM67936g = c21128bM67456e.m67936g();
        ((InterfaceC21186a) this.f62625y.get()).mo68164b(c21128bM67456e.m67934e());
        AbstractC15131a.m52863l("VerificationApi", "notification %s confirmed", c21128bM67456e);
        try {
            AbstractC0232p.m766a((InterfaceC0217a) this.f62626z.get(), new C3380a(this.f62601a, aVarM67936g.m67958s(), aVarM67936g.m67959t(), this.f62601a.getId()));
            this.f62606f.m68136l(c21128bM67456e);
        } catch (Exception e11) {
            AbstractC21222f.m68248a("VerificationApi", e11, "Failed to prepare AttemptApiRequest for %s", c21128bM67456e);
        }
    }

    /* renamed from: e0 */
    private void m67665e0(String str, VerificationApi.InterfaceC21029a interfaceC21029a) {
        if (TextUtils.isEmpty(str)) {
            AbstractC15131a.m52857f("VerificationApi", "empty account data json");
            return;
        }
        this.f62606f.m68120a();
        if (this.f62601a.mo68343o("instance_account_check_sms")) {
            ((C21082m) this.f62609i.get()).m67506j(str, interfaceC21029a);
            return;
        }
        InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
        InterfaceC21267y interfaceC21267y = this.f62601a;
        AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15217k(str, interfaceC21267y.getRegistrar().mo62777g())));
    }

    /* renamed from: A0 */
    public final boolean m67672A0(final C21128b c21128b, boolean z11) {
        ArrayList arrayList;
        if (z11 && this.f62607g.m67453b(c21128b.m67934e()) == null) {
            AbstractC15131a.m52859h("VerificationApi", "notification with id %s doesn't exist", c21128b.m67934e());
            return false;
        }
        AbstractC15131a.m52863l("VerificationApi", "show popup %s", c21128b);
        this.f62616p.mo52135d().execute(new Runnable() { // from class: ru.mail.libverify.api.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62480a.m67676F0(c21128b);
            }
        });
        new C21136f(this.f62601a.getContext(), this, new d(c21128b)).m67982j(c21128b.m67934e(), c21128b.m67935f());
        synchronized (this) {
            arrayList = new ArrayList(this.f62604d);
        }
        AbstractC15131a.m52863l("VerificationApi", "notify sms listeners count %d", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((VerificationApi.InterfaceC21038j) it.next()).mo16010a(c21128b.m67936g().m67956q());
        }
        return true;
    }

    /* renamed from: C0 */
    public final void m67673C0(String str, String str2) {
        AbstractC15131a.m52863l("VerificationApi", "sms code %s code verification for session %s", str2, str);
        C21090o1 c21090o1M67516c = this.f62602b.m67516c(str, C21088o.c.NOT_TEMPORARY);
        if (c21090o1M67516c != null) {
            c21090o1M67516c.m67570H0(str2);
        } else {
            m67703h0(str, new VerificationApi.C21045q(VerificationApi.VerificationState.FINAL, AbstractC21114z.m67754a(), false));
        }
    }

    /* renamed from: D0 */
    public final void m67674D0(final VerificationApi.InterfaceC21036h interfaceC21036h) {
        AbstractC15131a.m52853b("VerificationApi", "search accounts requested");
        m67698b0(new Runnable() { // from class: ru.mail.libverify.api.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62584a.m67707l0(interfaceC21036h);
            }
        });
    }

    /* renamed from: E0 */
    public final /* synthetic */ void m67675E0(VerificationApi.InterfaceC21038j interfaceC21038j) {
        this.f62604d.remove(interfaceC21038j);
    }

    /* renamed from: F0 */
    public final /* synthetic */ void m67676F0(C21128b c21128b) {
        ((InterfaceC21186a) this.f62625y.get()).mo68162a(new C21213n(this.f62601a.getContext(), c21128b, false), AbstractC21229m.m68292v(c21128b.m67936g().m67954o()));
    }

    /* renamed from: G0 */
    public final /* synthetic */ void m67677G0(boolean z11) {
        AbstractC0272a.m854a(this.f62598K.getAndSet(null));
    }

    /* renamed from: I0 */
    public final void m67678I0(C21128b c21128b) {
        AbstractC15131a.m52863l("VerificationApi", "ping message %s", c21128b);
        int i11 = a.f62629c[c21128b.m67930a().ordinal()];
        if (i11 == 1) {
            InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
            InterfaceC21267y interfaceC21267y = this.f62601a;
            AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15210d(a.f62634h[AbstractC21064g.m67481f(interfaceC21267y.getContext()).getServiceType().ordinal()] != 1 ? "ping_response_gcm" : "ping_response_hms", interfaceC21267y.getRegistrar().mo62777g())));
        } else if (i11 == 2) {
            InterfaceC0217a interfaceC0217a2 = (InterfaceC0217a) this.f62626z.get();
            InterfaceC21267y interfaceC21267y2 = this.f62601a;
            AbstractC0232p.m766a(interfaceC0217a2, new C3390k(interfaceC21267y2, C3391l.m15210d("ping_response_fetcher", interfaceC21267y2.getRegistrar().mo62777g())));
        } else {
            if (i11 != 3) {
                throw new IllegalArgumentException("Illegal message delivery method");
            }
            InterfaceC0217a interfaceC0217a3 = (InterfaceC0217a) this.f62626z.get();
            InterfaceC21267y interfaceC21267y3 = this.f62601a;
            AbstractC0232p.m766a(interfaceC0217a3, new C3390k(interfaceC21267y3, C3391l.m15208b(interfaceC21267y3.getRegistrar().mo62777g())));
        }
    }

    /* renamed from: J0 */
    public final void m67679J0(boolean z11) {
        AbstractC15131a.m52863l("VerificationApi", "onNetworkStateChangedInternal %s", Boolean.valueOf(z11));
        if (!z11) {
            if (this.f62602b.m67522i()) {
                AbstractC15131a.m52853b("VerificationApi", "no network, start connection check");
                this.f62601a.mo68337i();
                return;
            }
            return;
        }
        AbstractC21146a.m67994J();
        ((C21126c) this.f62608h.get()).m67864C();
        m67699b1();
        AbstractC15131a.m52863l("VerificationApi", "sessions notified (count = %d) network available", Integer.valueOf(this.f62602b.m67528o()));
        Iterator it = this.f62602b.m67520g(C21088o.c.ALL).iterator();
        while (it.hasNext()) {
            ((C21090o1) it.next()).m67577L();
        }
    }

    /* renamed from: L0 */
    public final void m67680L0(String str) {
        AbstractC15131a.m52863l("VerificationApi", "received server info %s from GCM", str);
        try {
            C21127a c21127a = (C21127a) AbstractC22499a.m71794a(str, C21127a.class);
            if (str.contains("ping_v2")) {
                c21127a.m67897g().getClass();
            }
            if (c21127a.m67894d() != null) {
                c21127a.m67894d().m15935c(this.f62588A);
            }
            m67715t0(c21127a, C21148k.c.GCM);
        } catch (JsonParseException e11) {
            AbstractC21222f.m68250c("VerificationApi", "failed to parse server info json", e11);
        }
    }

    /* renamed from: M0 */
    public final void m67681M0(C21128b c21128b) {
        AbstractC15131a.m52863l("VerificationApi", "ping message %s", c21128b);
        this.f62595H.m68314b(c21128b.m67936g().m67952m());
        AbstractC0232p.m766a((InterfaceC0217a) this.f62626z.get(), new C21148k(this.f62601a, Collections.singletonList(C21148k.d.DELIVERED), c21128b.m67936g().m67954o(), c21128b.m67930a(), C21148k.b.SERVER_INFO, null, null, c21128b.m67936g().m67943d(), c21128b.m67935f()));
    }

    /* renamed from: N0 */
    public final void m67682N0(boolean z11) {
        AbstractC15131a.m52853b("VerificationApi", "request sms info");
        if (!z11 && !this.f62601a.mo68343o("instance_intercept_sms") && !this.f62601a.mo68343o("instance_account_check_sms")) {
            AbstractC15131a.m52853b("VerificationApi", "request sms info disabled by settings");
            return;
        }
        C14047l c14047lMo68332d = this.f62601a.mo68332d();
        if (c14047lMo68332d != null) {
            AbstractC15131a.m52853b("VerificationApi", "sms info has been already downloaded");
            ((C21082m) this.f62609i.get()).m67505i(c14047lMo68332d);
        } else {
            InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
            InterfaceC21267y interfaceC21267y = this.f62601a;
            AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15210d("request_sms_info", interfaceC21267y.getRegistrar().mo62777g())));
        }
    }

    /* renamed from: O0 */
    public final C21050b0 m67683O0() {
        if (this.f62594G == null) {
            this.f62594G = new C21050b0(this.f62613m);
        }
        return this.f62594G;
    }

    /* renamed from: P0 */
    public final void m67684P0(String str) {
        AbstractC15131a.m52863l("VerificationApi", "request new sms code for session %s", str);
        C21090o1 c21090o1M67516c = this.f62602b.m67516c(str, C21088o.c.NOT_TEMPORARY);
        if (c21090o1M67516c == null) {
            m67703h0(str, new VerificationApi.C21045q(VerificationApi.VerificationState.FINAL, AbstractC21114z.m67754a(), false));
        } else {
            c21090o1M67516c.m67583O();
            this.f62606f.m68113T(c21090o1M67516c);
        }
    }

    /* renamed from: Q0 */
    public final void m67685Q0(C21128b c21128b) {
        C21128b.a aVarM67936g = c21128b.m67936g();
        if (TextUtils.isEmpty(aVarM67936g.m67947h()) || TextUtils.isEmpty(aVarM67936g.m67956q())) {
            AbstractC15131a.m52857f("VerificationApi", "ether text or from field is undefined");
            return;
        }
        if (this.f62601a.mo68343o("instance_write_history")) {
            this.f62615o.m15994l(aVarM67936g.m67947h(), aVarM67936g.m67956q(), c21128b.m67935f(), c21128b.m67938i());
        }
        boolean z11 = aVarM67936g.m67946g().contains(C21128b.a.b.IPC) && !TextUtils.isEmpty(aVarM67936g.m67954o());
        boolean zContains = aVarM67936g.m67946g().contains(C21128b.a.b.SMS);
        boolean z12 = aVarM67936g.m67946g().contains(C21128b.a.b.POPUP) && AbstractC21226j.m68268b(this.f62601a.getContext(), this.f62601a.getContext().getString(AbstractC14834h.f43846g));
        if (!z11 && !z12 && !zContains) {
            AbstractC15131a.m52857f("VerificationApi", "all notifications blocked by flags");
            m67704i0(Arrays.asList(C21148k.d.SMS_ACCESS_ERROR, C21148k.d.IPC_ACCESS_ERROR), c21128b, null);
            return;
        }
        C21128b c21128bM67453b = this.f62607g.m67453b(c21128b.m67934e());
        if (c21128b.equals(c21128bM67453b)) {
            this.f62606f.m68138n(c21128bM67453b, c21128b);
            AbstractC15131a.m52855d("VerificationApi", "message %s has been already registered", c21128b);
            return;
        }
        this.f62607g.m67455d(c21128b.m67934e(), c21128b);
        if (z11) {
            m67672A0(c21128b, false);
            C21128b.a aVarM67936g2 = c21128b.m67936g();
            AbstractC15131a.m52863l("VerificationApi", "post ipc message to session %s", aVarM67936g2.m67954o());
            C21136f c21136f = new C21136f(this.f62601a.getContext(), this, new C21098r0(this, c21128b, zContains, z12));
            this.f62601a.mo68326a(this, true, 0);
            c21136f.m67983k(aVarM67936g2.m67954o(), aVarM67936g2.m67956q(), aVarM67936g2.m67953n());
            return;
        }
        if (z12) {
            m67672A0(c21128b, false);
            m67704i0(Collections.singletonList(C21148k.d.DELIVERED), c21128b, null);
        } else {
            AbstractC15131a.m52853b("VerificationApi", "failed to write sms");
            m67704i0(Collections.singletonList(C21148k.d.SMS_ACCESS_ERROR), c21128b, null);
        }
    }

    /* renamed from: R0 */
    public final void m67686R0(boolean z11) {
        AbstractC15131a.m52855d("VerificationApi", "instance reset started (drop installation = %s)", Boolean.valueOf(z11));
        if (z11) {
            this.f62601a.mo68338j();
            this.f62601a.mo68331c().removeValue("api_last_sent_push_token").removeValue("settings_notify_permissions_key").removeValue("api_settings_timestamp");
            this.f62616p.reset();
        }
        this.f62602b.m67517d();
        this.f62607g.m67454c();
        ((InterfaceC21186a) this.f62625y.get()).mo68160a();
        this.f62601a.mo68331c().mo50310f();
        this.f62595H.m68313a();
        this.f62601a.getRegistrar().mo62777g();
        AbstractC15131a.m52853b("VerificationApi", "instance reset completed");
    }

    /* renamed from: S0 */
    public final void m67687S0() {
        if (this.f62601a.mo68331c().getValue("api_no_gcm_service_sent") == null) {
            InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
            InterfaceC21267y interfaceC21267y = this.f62601a;
            AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15210d("report_no_gcm_service", interfaceC21267y.getRegistrar().mo62777g())));
            this.f62601a.mo68331c().mo50320d("api_no_gcm_service_sent", Long.toString(this.f62621u.mo72843b())).commit();
        }
    }

    /* renamed from: T0 */
    public final void m67688T0(C21128b c21128b) {
        AbstractC15131a.m52863l("VerificationApi", "process message %s", c21128b);
        try {
            c21128b.m67931b(this.f62621u.mo72843b());
            this.f62606f.m68108O(c21128b);
            if (m67721z0(c21128b)) {
                C21128b.a aVarM67936g = c21128b.m67936g();
                int i11 = a.f62627a[aVarM67936g.m67957r().ordinal()];
                if (i11 == 1) {
                    m67685Q0(c21128b);
                    return;
                }
                if (i11 == 2) {
                    m67678I0(c21128b);
                    return;
                }
                if (i11 == 3) {
                    m67681M0(c21128b);
                    return;
                }
                if (i11 != 4) {
                    throw new IllegalArgumentException("unexpected message type " + aVarM67936g.m67957r());
                }
                AbstractC15131a.m52863l("VerificationApi", "verified message %s", c21128b);
                C21090o1 c21090o1M67516c = this.f62602b.m67516c(c21128b.m67936g().m67954o(), C21088o.c.ALL);
                if (c21090o1M67516c != null) {
                    c21090o1M67516c.m67579M();
                }
            }
        } catch (Exception e11) {
            AbstractC21222f.m68248a("VerificationApi", e11, "failed to process server notification", new Object[0]);
        }
    }

    /* renamed from: U0 */
    public final void m67689U0(boolean z11) {
        Boolean boolIsDisabledSimDataSend = this.f62601a.isDisabledSimDataSend();
        this.f62601a.m68345q(z11);
        if (boolIsDisabledSimDataSend.booleanValue() == z11 || z11) {
            return;
        }
        AbstractC15131a.m52853b("VerificationApi", "force update sim card data to server");
        InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
        InterfaceC21267y interfaceC21267y = this.f62601a;
        AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15208b(interfaceC21267y.getRegistrar().mo62777g())));
    }

    /* renamed from: V0 */
    public final /* synthetic */ void m67690V0() {
        for (Map.Entry entry : this.f62600M.entrySet()) {
            if (this.f62621u.mo72843b() - ((Long) ((Pair) entry.getValue()).second).longValue() > 500) {
                this.f62600M.remove(entry.getKey());
            }
        }
    }

    /* renamed from: Y */
    public final String m67691Y(C20180e c20180e) {
        C3395p c3395p;
        if (c20180e.m64647g().m64654g() != VerifyRoute.VKCLogin && TextUtils.isEmpty(c20180e.m64644d()) && TextUtils.isEmpty(c20180e.m64643c())) {
            throw new IllegalArgumentException("Either user id or phone must be non null");
        }
        Pair pair = (Pair) this.f62600M.get(c20180e);
        if (pair != null) {
            long jLongValue = ((Long) pair.second).longValue();
            String str = (String) pair.first;
            if (this.f62621u.mo72843b() - jLongValue <= 500) {
                this.f62600M.put(c20180e, new Pair(str, Long.valueOf(this.f62621u.mo72843b())));
                m67647K0();
                return str;
            }
        }
        C21067h c21067hM64645e = c20180e.m64645e();
        if (c21067hM64645e == null) {
            c3395p = null;
        } else {
            C3395p.Companion.getClass();
            c3395p = new C3395p(c21067hM64645e.m67489c(), c21067hM64645e.m67488b(), c21067hM64645e.m67490d(), c21067hM64645e.m67495i(), c21067hM64645e.m67487a(), c21067hM64645e.m67492f(), c21067hM64645e.m67493g(), c21067hM64645e.m67494h(), c21067hM64645e.m67491e());
        }
        if (this.f62591D == null) {
            this.f62591D = new C21166m(this.f62613m);
        }
        C21166m c21166m = this.f62591D;
        if (this.f62592E == null) {
            this.f62592E = new C21163j(this.f62613m, this.f62606f);
        }
        C21163j c21163j = this.f62592E;
        if (this.f62593F == null) {
            this.f62593F = new C15388e(this.f62613m);
        }
        C21090o1 c21090o1 = new C21090o1(c21166m, c21163j, this.f62593F, this.f62613m, c20180e.m64646f(), c20180e.m64647g(), c20180e.m64644d(), c20180e.m64643c(), this.f62621u, c20180e.m64641a(), c20180e.m64642b(), c3395p, this.f62620t, this.f62606f);
        AbstractC0224h.m722b(this.f62601a.getContext(), c21090o1.m67572I0());
        this.f62616p.mo52131a(AbstractC21235e.m68295a(EnumC21234a.VERIFY_API_START_VERIFICATION, c21090o1));
        this.f62600M.put(c20180e, new Pair(c21090o1.m67572I0(), Long.valueOf(this.f62621u.mo72843b())));
        m67647K0();
        return c21090o1.m67572I0();
    }

    /* renamed from: Y0 */
    public final /* synthetic */ C21082m m67692Y0() {
        return new C21082m(this.f62613m);
    }

    /* renamed from: Z0 */
    public final /* synthetic */ C21126c m67693Z0() {
        return new C21126c(this.f62613m, this.f62612l);
    }

    @Override // uf0.InterfaceC22224c
    /* renamed from: a */
    public final void mo67694a() {
        AbstractC0224h.m722b(this.f62601a.getContext(), this.f62601a.getId());
        new Handler(this.f62601a.getContext().getMainLooper()).post(new Runnable() { // from class: ru.mail.libverify.api.n0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62531a.m67662X0();
            }
        });
        InterfaceC15398a interfaceC15398a = this.f62617q;
        EnumC21234a enumC21234a = EnumC21234a.FEATURE_REPOSITORY_INIT;
        interfaceC15398a.mo53462b(Arrays.asList(EnumC21234a.VERIFY_API_IPC_CONNECT_RESULT_RECEIVED, EnumC21234a.API_INTERNAL_SILENT_EXCEPTION, EnumC21234a.API_INTERNAL_UNHANDLED_EXCEPTION, EnumC21234a.VERIFY_API_START_VERIFICATION, EnumC21234a.VERIFY_API_COMPLETE_VERIFICATION, EnumC21234a.VERIFY_API_RESET_VERIFICATION_CODE_ERROR, EnumC21234a.VERIFY_API_CANCEL_VERIFICATION, EnumC21234a.VERIFY_API_REQUEST_NEW_SMS_CODE, EnumC21234a.VERIFY_API_CHECK_PHONE_NUMBER, EnumC21234a.VERIFY_API_REQUEST_IVR, EnumC21234a.VERIFY_API_VERIFY_SMS_CODE, EnumC21234a.VERIFY_API_REQUEST_VERIFICATION_STATE, EnumC21234a.VERIFY_API_REQUEST_VERIFICATION_STATES, EnumC21234a.VERIFY_API_CHECK_ACCOUNT_VERIFICATION, EnumC21234a.VERIFY_API_SET_LOCALE, EnumC21234a.VERIFY_API_SET_API_ENDPOINTS, EnumC21234a.VERIFY_API_SET_PROXY_ENDPOINT, EnumC21234a.VERIFY_API_REMOVE_PROXY_ENDPOINT, EnumC21234a.VERIFY_API_SEARCH_PHONE_ACCOUNTS, EnumC21234a.VERIFY_API_CHECK_NETWORK, EnumC21234a.VERIFY_API_RESET, EnumC21234a.VERIFY_API_SIGN_OUT, EnumC21234a.VERIFY_API_SOFT_SIGN_OUT, EnumC21234a.VERIFY_API_PREPARE_2FA_CHECK, EnumC21234a.VERIFY_API_CHECK_ACCOUNT_VERIFICATION_BY_SMS, EnumC21234a.VERIFY_API_SET_DISABLE_SIM_DATA_SEND, EnumC21234a.VERIFY_API_REQUEST_GCM_TOKEN, EnumC21234a.NETWORK_STATE_CHANGED, EnumC21234a.SERVICE_NOTIFICATION_CONFIRM, EnumC21234a.SERVICE_NOTIFICATION_CANCEL, EnumC21234a.SERVICE_SMS_RECEIVED, EnumC21234a.SERVICE_CALL_RECEIVED, EnumC21234a.SERVICE_SMS_RETRIEVER_SMS_RECEIVED, EnumC21234a.SERVICE_IPC_SMS_MESSAGE_RECEIVED, EnumC21234a.SERVICE_IPC_CANCEL_NOTIFICATION_RECEIVED, EnumC21234a.SERVICE_IPC_FETCHER_STARTED_RECEIVED, EnumC21234a.SERVICE_IPC_FETCHER_STOPPED_RECEIVED, EnumC21234a.SERVICE_FETCHER_START_WITH_CHECK, EnumC21234a.SERVICE_SETTINGS_CHECK, EnumC21234a.SERVICE_SETTINGS_BATTERY_STATE_CHANGED, EnumC21234a.SERVICE_SETTINGS_NOTIFICATION_UNBLOCK, EnumC21234a.SMS_RETRIEVER_MANAGER_SUBSCRIBE_FAILED, EnumC21234a.SMS_RETRIEVER_MANAGER_SUBSCRIBE_SUCCEEDED, EnumC21234a.SMS_RETRIEVER_MANAGER_WAIT_TIMEOUT, EnumC21234a.UI_NOTIFICATION_SETTINGS_SHOWN, EnumC21234a.UI_NOTIFICATION_SETTINGS_REPORT_REUSE, EnumC21234a.UI_NOTIFICATION_SETTINGS_REPORT_SPAM, EnumC21234a.UI_NOTIFICATION_SETTINGS_BLOCK, EnumC21234a.UI_NOTIFICATION_HISTORY_SHORTCUT_CREATED, EnumC21234a.UI_NOTIFICATION_HISTORY_OPENED, EnumC21234a.UI_NOTIFICATION_GET_INFO, EnumC21234a.UI_NOTIFICATION_OPENED, EnumC21234a.SMS_STORAGE_ADDED, EnumC21234a.SMS_STORAGE_CLEARED, EnumC21234a.SMS_STORAGE_SMS_DIALOG_REMOVED, EnumC21234a.SMS_STORAGE_SMS_REMOVED, EnumC21234a.SMS_STORAGE_SMS_DIALOG_REQUESTED, EnumC21234a.SMS_STORAGE_SMS_DIALOGS_REQUESTED, EnumC21234a.ACCOUNT_CHECKER_COMPLETED, EnumC21234a.ACCOUNT_CHECKER_REQUEST_SMS_INFO, EnumC21234a.ACCOUNT_CHECKER_SMS_PARSING_STARTED, EnumC21234a.ACCOUNT_CHECKER_SMS_PARSING_COMPLETED, EnumC21234a.APPLICATION_CHECKER_COMPLETED, EnumC21234a.FETCHER_MANAGER_FETCHER_STARTED, EnumC21234a.FETCHER_MANAGER_FETCHER_STOPPED, EnumC21234a.FETCHER_MANAGER_MESSAGE_RECEIVED, EnumC21234a.FETCHER_MANAGER_SERVER_INFO_RECEIVED, EnumC21234a.PHONE_NUMBER_CHECKER_NEW_CHECK_STARTED, EnumC21234a.POPUP_CONTAINER_NOTIFICATION_ADDED, EnumC21234a.POPUP_CONTAINER_NOTIFICATION_REMOVED, EnumC21234a.NOTIFICATION_BAR_MANAGER_ONGOING_NOTIFICATION_SHOWN, EnumC21234a.SAFETY_NET_RESPONE_RECEIVED, EnumC21234a.SERVER_ACTION_RESULT, EnumC21234a.SERVER_ACTION_FAILURE, EnumC21234a.SESSION_CONTAINER_ADDED_SESSION, EnumC21234a.SESSION_CONTAINER_REMOVED_SESSION, EnumC21234a.VERIFICATION_SESSION_STATE_CHANGED, EnumC21234a.VERIFICATION_SESSION_FETCHER_INFO_RECEIVED, EnumC21234a.VERIFICATION_SESSION_MOBILEID_RESULTS_RECEIVED, EnumC21234a.VERIFICATION_SESSION_CALL_IN_EXECUTED, EnumC21234a.VERIFICATION_SESSION_CALL_IN_SEND_STATS, EnumC21234a.GCM_TOKEN_UPDATED, EnumC21234a.GCM_SERVER_INFO_RECEIVED, EnumC21234a.GCM_FETCHER_INFO_RECEIVED, EnumC21234a.GCM_MESSAGE_RECEIVED, EnumC21234a.GCM_TOKEN_UPDATE_FAILED, EnumC21234a.GCM_TOKEN_REFRESHED, EnumC21234a.GCM_NO_GOOGLE_PLAY_SERVICES_INSTALLED, EnumC21234a.APP_MOVE_TO_BACKGROUND, EnumC21234a.APP_MOVE_TO_FOREGROUND, enumC21234a, EnumC21234a.FEATURE_REPOSITORY_REINIT, EnumC21234a.API_SHUTDOWN), this);
        this.f62616p.mo52131a(AbstractC21235e.m68296b(enumC21234a, new Object[0]));
        this.f62616p.mo52135d().submit(new c());
        m67699b1();
        AbstractC15131a.m52863l("VerificationApi", "session processing started (count = %d)", Integer.valueOf(this.f62602b.m67528o()));
        Iterator it = this.f62602b.m67520g(C21088o.c.ALL).iterator();
        while (it.hasNext()) {
            ((C21090o1) it.next()).m67591S();
        }
    }

    /* renamed from: a0 */
    public final void m67695a0(C14038c c14038c) {
        C21090o1 c21090o1M67516c;
        try {
            AbstractC0229m abstractC0229mM15933a = c14038c.m15933a();
            if (c14038c.mo49643j() != Status.OK) {
                this.f62606f.m68124c(c14038c);
                if (c14038c.mo49643j() == Status.ERROR) {
                    if (c14038c.m49641h() == DetailStatus.UNKNOWN_LIBVERIFY || c14038c.m49641h() == DetailStatus.UNDEFINED_PHONE) {
                        m67686R0(true);
                        AbstractC15131a.m52853b("VerificationApi", "cancel started");
                        this.f62616p.mo52132b();
                        this.f62601a.mo68324a();
                        AbstractC15131a.m52853b("VerificationApi", "cancel completed");
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(c14038c instanceof C14048m)) {
                if (c14038c instanceof C14045j) {
                    C21148k c21148k = (C21148k) abstractC0229mM15933a;
                    this.f62606f.m68122b(c21148k.m67998L());
                    String strM67997K = c21148k.m67997K();
                    if (strM67997K != null && (c21090o1M67516c = this.f62602b.m67516c(strM67997K, C21088o.c.ALL)) != null) {
                        c21090o1M67516c.m67609b0((C14045j) c14038c);
                    }
                    ((C21126c) this.f62608h.get()).m67872p(((C14045j) c14038c).m49667k());
                    return;
                }
                return;
            }
            C14048m c14048m = (C14048m) c14038c;
            C3390k c3390k = (C3390k) abstractC0229mM15933a;
            this.f62589B.m68311a();
            long jM49685r = c14048m.m49685r();
            String strM15206M = c3390k.m15206M();
            if (!TextUtils.isEmpty(strM15206M)) {
                this.f62601a.mo68331c().mo50320d("api_last_sent_push_token", strM15206M);
            }
            C21194i c21194iM15205L = c3390k.m15205L();
            if (c21194iM15205L != null) {
                this.f62601a.mo68331c().mo50320d("settings_notify_permissions_key", AbstractC22499a.m71810q(c21194iM15205L));
            }
            this.f62601a.mo68331c().mo50317a("api_settings_timestamp", this.f62621u.mo72843b());
            if (jM49685r > 0) {
                ((InterfaceC22222a) this.f62619s.get()).mo52128a().m68233c(EnumC21234a.SERVICE_SETTINGS_CHECK.name()).m68234d("settings_action_type", InterfaceC21073j.a.TIMER.name()).m68232b(jM49685r).m68235e().m68236f();
                this.f62601a.mo68331c().mo50317a("api_settings_timeout", jM49685r);
            }
            this.f62601a.mo68341m("instance_broadcast_on_demand", c14048m.m49681n());
            this.f62601a.mo68341m("instance_intercept_sms", c14048m.m49687t());
            this.f62601a.mo68341m("instance_single_fetcher", c14048m.m49690w());
            this.f62601a.mo68341m("instance_account_check_sms", c14048m.m49678k());
            this.f62601a.mo68341m("instance_track_package", c14048m.m49691x());
            this.f62601a.mo68341m("instance_send_call_stats", c14048m.m49688u());
            this.f62601a.mo68341m("instance_update_alarms", c14048m.m49692y());
            this.f62601a.mo68341m("instance_background_verify", c14048m.m49680m());
            this.f62601a.mo68341m("instance_write_history", c14048m.m49693z());
            this.f62601a.mo68341m("instance_add_shortcut", c14048m.m49679l());
            this.f62601a.mo68331c().commit();
            if (c14048m.m49686s()) {
                ((C21082m) this.f62609i.get()).m67505i(c14048m.m49684q());
                if (this.f62601a.mo68343o("instance_intercept_sms")) {
                    this.f62601a.mo68340l(c14048m.m49684q());
                }
            }
            if (!this.f62601a.mo68343o("instance_intercept_sms")) {
                this.f62601a.mo68340l(null);
            } else if (!this.f62601a.mo68329b()) {
                ((InterfaceC22222a) this.f62619s.get()).mo52128a().m68233c(EnumC21234a.SERVICE_SETTINGS_CHECK.name()).m68234d("settings_action_type", InterfaceC21073j.a.SMS_TEMPLATES_CHECK.name()).m68232b(C23082f.UPDATE_MAX_AGE).m68231a().m68236f();
            }
            ((C21126c) this.f62608h.get()).m67872p(c14048m.m49683p());
            C14046k c14046kM49682o = c14048m.m49682o();
            if (c14046kM49682o != null) {
                String strDecryptServerMessage = C21094q.this.f62601a.decryptServerMessage(c14046kM49682o.m49670b(), c14046kM49682o.m49669a());
                if (!TextUtils.isEmpty(strDecryptServerMessage)) {
                    ((C21104u) this.f62610j.get()).m67742d(strDecryptServerMessage);
                }
            }
            if (c3390k.m15204K() == null) {
                return;
            }
            boolean zEquals = c3390k.m15204K().equals("report_signout");
            boolean zEquals2 = c3390k.m15204K().equals("report_soft_signout");
            if (!zEquals && !zEquals2) {
                return;
            }
            m67719x0(true);
        } catch (Exception e11) {
            AbstractC21222f.m68250c("VerificationApi", "api request process error", e11);
        }
    }

    /* renamed from: a1 */
    public final /* synthetic */ C21104u m67696a1() {
        return new C21104u(this.f62613m);
    }

    @Override // uf0.InterfaceC22224c
    /* renamed from: b */
    public final LinkedList mo67697b() {
        return new C22238q().m70875b(this.f62608h).m70875b(this.f62626z).m70875b(this.f62609i).m70875b(this.f62622v).m70875b(this.f62610j).m70874a();
    }

    /* renamed from: b0 */
    public final void m67698b0(Runnable runnable) {
        String[] strArr = (String[]) this.f62614n.getAndSet(null);
        if (strArr == null || strArr.length == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        C21094q.this.f62601a.getContext();
        HashSet hashSet = new HashSet(Arrays.asList("android.permission.READ_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_CALL_LOG", "android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.ACCESS_COARSE_LOCATION"));
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (hashSet.contains(str) && !this.f62611k.contains(str)) {
                arrayList.add(str);
                this.f62611k.add(str);
            }
        }
        String[] strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
        AbstractC3402a.m15234b(this.f62601a.getContext(), strArr2, new g(strArr2, runnable));
    }

    /* renamed from: b1 */
    public final l m67699b1() {
        String strMo62777g = ((InterfaceC22497a) this.f62622v.get()).mo62777g();
        String value = this.f62601a.mo68331c().getValue("api_last_sent_push_token");
        AbstractC15131a.m52863l("VerificationApi", "update push token %s -> %s", value, strMo62777g);
        if (TextUtils.isEmpty(strMo62777g)) {
            return l.UPDATING;
        }
        if (TextUtils.equals(value, strMo62777g)) {
            return l.ACTUAL;
        }
        InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
        InterfaceC21267y interfaceC21267y = this.f62601a;
        AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15208b(interfaceC21267y.getRegistrar().mo62777g())));
        if (TextUtils.isEmpty(value)) {
            this.f62606f.m68115V();
        }
        return l.CHANGED;
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: c */
    public final void mo67384c(VerificationApi.InterfaceC21039k interfaceC21039k) {
        this.f62615o.m15996n(interfaceC21039k);
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: d */
    public final void mo67385d(String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC15131a.m52857f("VerificationApi", "sessionId must be not null");
        } else {
            this.f62616p.mo52131a(AbstractC21235e.m68295a(EnumC21234a.VERIFY_API_REQUEST_NEW_SMS_CODE, str));
        }
    }

    /* renamed from: d0 */
    public final void m67700d0(String str, String str2) {
        Iterator it = this.f62602b.m67520g(C21088o.c.ALL).iterator();
        while (it.hasNext()) {
            ((C21090o1) it.next()).m67627t0(str2, false);
        }
        Iterator it2 = this.f62607g.m67460i().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C21128b c21128b = (C21128b) it2.next();
            if (c21128b.m67936g().m67959t() != null && str2.contains(c21128b.m67936g().m67959t())) {
                this.f62606f.m68097D(c21128b);
                break;
            }
        }
        if (this.f62602b.m67524k() && this.f62607g.m67457f() && this.f62601a.mo68343o("instance_intercept_sms") && this.f62601a.mo68328a(str)) {
            ((C21082m) this.f62609i.get()).m67509m(new C21169p(this.f62621u.mo72843b(), str, str2));
        }
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: e */
    public final void mo67386e(String str, VerificationApi.CancelReason cancelReason) {
        if (TextUtils.isEmpty(str)) {
            AbstractC15131a.m52857f("VerificationApi", "session id must be not null");
        } else {
            this.f62616p.mo52131a(AbstractC21235e.m68296b(EnumC21234a.VERIFY_API_CANCEL_VERIFICATION, str, cancelReason));
        }
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: f */
    public final void mo67387f(String str) {
        this.f62616p.mo52131a(AbstractC21235e.m68295a(EnumC21234a.VERIFY_API_RESET_VERIFICATION_CODE_ERROR, str));
    }

    /* renamed from: f0 */
    public final void m67701f0(String str, VerificationApi.CancelReason cancelReason) {
        f fVar = new f(str, cancelReason);
        if (!this.f62601a.mo68343o("instance_background_verify") || (!AbstractC21229m.m68283m(this.f62601a.getContext(), "android.permission.READ_PHONE_STATE") && !AbstractC21229m.m68283m(this.f62601a.getContext(), "android.permission.RECEIVE_SMS"))) {
            fVar.run();
            return;
        }
        C21090o1 c21090o1M67516c = this.f62602b.m67516c(str, C21088o.c.ALL);
        if (c21090o1M67516c != null) {
            if (c21090o1M67516c.m67582N0().m67416a()) {
                fVar.run();
                return;
            }
            this.f62602b.m67521h(str);
            AbstractC15131a.m52863l("VerificationApi", "cancel verification for session %s has been delayed for %d", str, 600000);
            this.f62606f.m68123b0(c21090o1M67516c);
            this.f62616p.mo52130a().postDelayed(fVar, 600000L);
        }
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: g */
    public final void mo67388g(String str, Long l11, long j11) {
        this.f62615o.m15992j(str, l11, j11);
    }

    /* renamed from: g0 */
    public final void m67702g0(String str, VerificationApi.InterfaceC21032d interfaceC21032d) {
        AbstractC15131a.m52855d("VerificationApi", "ivr requested for session %s", str);
        C21090o1 c21090o1M67516c = this.f62602b.m67516c(str, C21088o.c.NOT_TEMPORARY);
        if (c21090o1M67516c != null) {
            this.f62606f.m68110Q(c21090o1M67516c);
            c21090o1M67516c.m67614g0(interfaceC21032d);
        }
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: h */
    public final void mo67389h(String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC15131a.m52857f("VerificationApi", "sessionId must be not null");
        } else {
            this.f62616p.mo52131a(AbstractC21235e.m68295a(EnumC21234a.VERIFY_API_COMPLETE_VERIFICATION, str));
        }
    }

    /* renamed from: h0 */
    public final void m67703h0(String str, VerificationApi.C21045q c21045q) {
        ArrayList arrayList;
        C21090o1 c21090o1M67516c;
        C21090o1 c21090o1M67516c2;
        if (c21045q.m67427l() == VerificationApi.VerificationState.FINAL) {
            AbstractC0224h.m723c(str);
        }
        if (this.f62602b.m67526m(str)) {
            if (c21045q.m67427l() == VerificationApi.VerificationState.SUCCEEDED && (c21090o1M67516c = this.f62602b.m67516c(str, C21088o.c.ALL)) != null) {
                this.f62606f.m68116W(c21090o1M67516c);
            }
            AbstractC15131a.m52863l("VerificationApi", "session %s state changed to %s", str, c21045q);
            synchronized (this) {
                arrayList = new ArrayList(this.f62603c);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((VerificationApi.InterfaceC21044p) it.next()).mo67415a(str, c21045q);
            }
            return;
        }
        if (this.f62601a.mo68343o("instance_background_verify") && (c21090o1M67516c2 = this.f62602b.m67516c(str, C21088o.c.TEMPORARY)) != null && c21090o1M67516c2.m67582N0().m67416a()) {
            this.f62602b.m67523j(str);
            this.f62596I.m50339b(str);
            c21090o1M67516c2.m67603Y();
            this.f62606f.m68107N(c21090o1M67516c2);
            AbstractC15131a.m52863l("VerificationApi", "temporary session %s state has been removed after completion (%s)", str, c21045q);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fa  */
    @Override // ug0.InterfaceC22243d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r25) {
        /*
            Method dump skipped, instructions count: 3610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.api.C21094q.handleMessage(android.os.Message):boolean");
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: i */
    public final void mo67390i() {
        this.f62615o.m16004v();
    }

    /* renamed from: i0 */
    public final void m67704i0(List list, C21128b c21128b, String str) {
        if (list.size() == 0) {
            return;
        }
        this.f62606f.m68137m(c21128b, list);
        AbstractC0232p.m766a((InterfaceC0217a) this.f62626z.get(), new C21148k(this.f62601a, list, c21128b.m67936g().m67954o(), c21128b.m67930a(), C21148k.b.SMS_CODE, null, null, str, c21128b.m67935f()));
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: j */
    public final void mo67391j(final VerificationApi.InterfaceC21044p interfaceC21044p) {
        this.f62616p.mo52130a().post(new Runnable() { // from class: ru.mail.libverify.api.l0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62512a.m67709n0(interfaceC21044p);
            }
        });
    }

    /* renamed from: j0 */
    public final void m67705j0(Locale locale) {
        Locale currentLocale = this.f62601a.getCurrentLocale();
        this.f62601a.m68339k(locale);
        if (locale != currentLocale) {
            this.f62616p.mo52131a(AbstractC21235e.m68296b(EnumC21234a.FEATURE_REPOSITORY_REINIT, new Object[0]));
            ((C21082m) this.f62609i.get()).m67512q();
            InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
            InterfaceC21267y interfaceC21267y = this.f62601a;
            AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15208b(interfaceC21267y.getRegistrar().mo62777g())));
        }
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: k */
    public final void mo67392k(VerificationApi.InterfaceC21041m interfaceC21041m) {
        this.f62615o.m15998p(interfaceC21041m);
    }

    /* renamed from: k0 */
    public final void m67706k0(InterfaceC21058e interfaceC21058e) {
        m67686R0(false);
        InstanceConfig instanceConfigMo68336h = this.f62601a.mo68336h();
        C3390k c3390k = new C3390k(instanceConfigMo68336h, C3391l.m15210d("report_soft_signout", ((C23216e) instanceConfigMo68336h).getRegistrar().mo62777g()));
        this.f62598K.set(interfaceC21058e);
        AbstractC0232p.m766a((InterfaceC0217a) this.f62626z.get(), c3390k);
        this.f62606f.m68106M();
        ((InterfaceC22222a) this.f62619s.get()).mo52128a().m68233c(EnumC21234a.GCM_REFRESH_TOKEN.name()).m68234d("gcm_token_check_type", EnumC21220d.ONCE.name()).m68232b(30000L).m68231a().m68236f();
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: l */
    public final void mo67393l(String str, VerificationApi.InterfaceC21044p interfaceC21044p) {
        this.f62616p.mo52131a(AbstractC21235e.m68296b(EnumC21234a.VERIFY_API_REQUEST_VERIFICATION_STATE, str, interfaceC21044p));
    }

    /* renamed from: l0 */
    public final /* synthetic */ void m67707l0(VerificationApi.InterfaceC21036h interfaceC21036h) {
        ArrayList arrayList = new ArrayList();
        C17498a c17498aM57204a = this.f62590C.m57204a(this.f62601a.getSimCardData());
        if (c17498aM57204a != null) {
            arrayList.add(new VerificationApi.C21035g(c17498aM57204a.m57203a(), ""));
        }
        interfaceC21036h.mo67410a(arrayList);
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: m */
    public final void mo67394m(String[] strArr) {
        AbstractC15131a.m52863l("VerificationApi", "allowed permissions %s", Arrays.toString(strArr));
        this.f62614n.set(strArr);
    }

    /* renamed from: m0 */
    public final /* synthetic */ void m67708m0(VerificationApi.InterfaceC21038j interfaceC21038j) {
        this.f62604d.add(interfaceC21038j);
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: n */
    public final String mo67395n(String str, String str2, String str3, Map map, String str4, C21067h c21067h) {
        return m67691Y(new C20180e(str, C20181f.m64651d(), str2, str3, map, str4, c21067h));
    }

    /* renamed from: n0 */
    public final /* synthetic */ void m67709n0(VerificationApi.InterfaceC21044p interfaceC21044p) {
        this.f62603c.add(interfaceC21044p);
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: o */
    public final void mo67396o(VerificationApi.InterfaceC21039k interfaceC21039k) {
        this.f62615o.m16002t(interfaceC21039k);
    }

    /* renamed from: o0 */
    public final void m67710o0(InterfaceC21073j.a aVar) {
        Long lValueOf = null;
        lValueOf = null;
        Long lValueOf2 = null;
        C21194i c21194i = null;
        C21194i c21194i2 = null;
        lValueOf = null;
        Long lValueOf3 = null;
        lValueOf = null;
        switch (a.f62631e[aVar.ordinal()]) {
            case 1:
            case 2:
                if (this.f62601a.mo68343o("instance_track_package")) {
                    Long lMo50321e = this.f62601a.mo68331c().mo50321e("api_settings_timestamp", null);
                    if (lMo50321e != null) {
                        long jMo72843b = this.f62621u.mo72843b() - lMo50321e.longValue();
                        if (jMo72843b >= 0) {
                            lValueOf = Long.valueOf(jMo72843b);
                        }
                    }
                    AbstractC15131a.m52855d("VerificationApi", "elapsed time since the last settings check %s", lValueOf);
                    if (lValueOf == null || lValueOf.longValue() >= 86400000) {
                        InterfaceC0217a interfaceC0217a = (InterfaceC0217a) this.f62626z.get();
                        InterfaceC21267y interfaceC21267y = this.f62601a;
                        AbstractC0232p.m766a(interfaceC0217a, new C3390k(interfaceC21267y, C3391l.m15210d("check_settings_packages_changed", interfaceC21267y.getRegistrar().mo62777g())));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                Long lMo50321e2 = this.f62601a.mo68331c().mo50321e("api_settings_timestamp", null);
                if (lMo50321e2 != null) {
                    long jMo72843b2 = this.f62621u.mo72843b() - lMo50321e2.longValue();
                    if (jMo72843b2 >= 0) {
                        lValueOf3 = Long.valueOf(jMo72843b2);
                    }
                }
                AbstractC15131a.m52855d("VerificationApi", "elapsed time since the last settings check %s", lValueOf3);
                if (lValueOf3 == null || lValueOf3.longValue() >= 86400000) {
                    InterfaceC0217a interfaceC0217a2 = (InterfaceC0217a) this.f62626z.get();
                    InterfaceC21267y interfaceC21267y2 = this.f62601a;
                    AbstractC0232p.m766a(interfaceC0217a2, new C3390k(interfaceC21267y2, C3391l.m15210d("check_settings_restart", interfaceC21267y2.getRegistrar().mo62777g())));
                    return;
                }
                return;
            case 4:
                InterfaceC0217a interfaceC0217a3 = (InterfaceC0217a) this.f62626z.get();
                InterfaceC21267y interfaceC21267y3 = this.f62601a;
                String strMo62777g = interfaceC21267y3.getRegistrar().mo62777g();
                C21194i c21194iM68267a = AbstractC21226j.m68267a(interfaceC21267y3.getContext());
                String value = interfaceC21267y3.mo68331c().getValue("settings_notify_permissions_key");
                String strM71810q = AbstractC22499a.m71810q(c21194iM68267a);
                if (!TextUtils.equals(value, strM71810q)) {
                    AbstractC15131a.m52855d("VerificationApi", "Push permissions changed: %s -> %s", value, strM71810q);
                    c21194i2 = c21194iM68267a;
                }
                AbstractC0232p.m766a(interfaceC0217a3, new C3390k(interfaceC21267y3, C3391l.m15212f(strMo62777g, c21194i2)));
                return;
            case 5:
                if (!this.f62601a.mo68343o("instance_intercept_sms")) {
                    this.f62601a.mo68340l(null);
                    return;
                } else {
                    if (this.f62601a.mo68329b()) {
                        return;
                    }
                    InterfaceC0217a interfaceC0217a4 = (InterfaceC0217a) this.f62626z.get();
                    InterfaceC21267y interfaceC21267y4 = this.f62601a;
                    AbstractC0232p.m766a(interfaceC0217a4, new C3390k(interfaceC21267y4, C3391l.m15210d("request_sms_info", interfaceC21267y4.getRegistrar().mo62777g())));
                    return;
                }
            case 6:
                InterfaceC21267y interfaceC21267y5 = this.f62601a;
                C21194i c21194iM68267a2 = AbstractC21226j.m68267a(interfaceC21267y5.getContext());
                String value2 = interfaceC21267y5.mo68331c().getValue("settings_notify_permissions_key");
                String strM71810q2 = AbstractC22499a.m71810q(c21194iM68267a2);
                if (!TextUtils.equals(value2, strM71810q2)) {
                    AbstractC15131a.m52855d("VerificationApi", "Push permissions changed: %s -> %s", value2, strM71810q2);
                    c21194i = c21194iM68267a2;
                }
                if (c21194i != null) {
                    AbstractC0232p.m766a((InterfaceC0217a) this.f62626z.get(), new C3390k(this.f62601a, C3391l.m15214h(c21194i)));
                    return;
                }
                return;
            case 7:
                Long lMo50321e3 = this.f62601a.mo68331c().mo50321e("api_settings_timestamp", null);
                if (lMo50321e3 != null) {
                    long jMo72843b3 = this.f62621u.mo72843b() - lMo50321e3.longValue();
                    if (jMo72843b3 >= 0) {
                        lValueOf2 = Long.valueOf(jMo72843b3);
                    }
                }
                AbstractC15131a.m52855d("VerificationApi", "elapsed time since the last settings check %s", lValueOf2);
                if (lValueOf2 == null || lValueOf2.longValue() >= 86400000) {
                    InterfaceC0217a interfaceC0217a5 = (InterfaceC0217a) this.f62626z.get();
                    InterfaceC21267y interfaceC21267y6 = this.f62601a;
                    AbstractC0232p.m766a(interfaceC0217a5, new C3390k(interfaceC21267y6, C3391l.m15208b(interfaceC21267y6.getRegistrar().mo62777g())));
                    return;
                }
                return;
            default:
                throw new IllegalArgumentException("Illegal action type provided");
        }
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: p */
    public final void mo67397p(final VerificationApi.InterfaceC21038j interfaceC21038j) {
        this.f62616p.mo52130a().post(new Runnable() { // from class: ru.mail.libverify.api.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62504a.m67708m0(interfaceC21038j);
            }
        });
    }

    /* renamed from: p0 */
    public final void m67711p0(l lVar) {
        AbstractC15131a.m52855d("VerificationApi", "push token update result: %s", lVar);
        if (lVar == l.UPDATING) {
            return;
        }
        int i11 = a.f62630d[lVar.ordinal()];
        if (i11 == 1) {
            this.f62601a.mo68342n(Collections.singletonMap("gcm_token", ((InterfaceC22497a) this.f62622v.get()).mo62777g()));
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException();
            }
            ((InterfaceC22497a) this.f62622v.get()).mo62777g();
        }
        if (this.f62605e.isEmpty()) {
            return;
        }
        Iterator it = this.f62605e.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        this.f62605e.clear();
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: q */
    public final String mo67398q(String str, String str2, String str3, Map map, VerifyRoute verifyRoute, C21067h c21067h) {
        return m67691Y(new C20180e(str, verifyRoute == null ? C20181f.m64648a() : C20181f.m64649b(verifyRoute), str2, str3, map, null, c21067h));
    }

    /* renamed from: q0 */
    public final void m67712q0(C21090o1 c21090o1) {
        if (this.f62602b.m67519f(c21090o1.m67572I0())) {
            m67703h0(c21090o1.m67572I0(), new VerificationApi.C21045q(VerificationApi.VerificationState.FINAL, AbstractC21114z.m67754a(), false));
            throw new IllegalStateException("Two verification sessions have same ids.");
        }
        this.f62602b.m67518e(c21090o1.m67572I0(), c21090o1);
        this.f62616p.mo52135d().submit(new RunnableC21103t0(this));
        m67699b1();
        m67698b0(new e(c21090o1));
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: r */
    public final void mo67399r(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AbstractC15131a.m52857f("VerificationApi", "sessionId and smsCode must be not null");
        } else {
            this.f62616p.mo52131a(AbstractC21235e.m68296b(EnumC21234a.VERIFY_API_VERIFY_SMS_CODE, str, str2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01ea  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m67713r0(ru.mail.libverify.api.C21090o1 r9, ru.mail.libverify.p571g.C21127a r10, ru.mail.libverify.p576k.C21148k.c r11) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.api.C21094q.m67713r0(ru.mail.libverify.api.o1, ru.mail.libverify.g.a, ru.mail.libverify.k.k$c):void");
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: s */
    public final void mo67400s() {
        this.f62616p.mo52131a(AbstractC21235e.m68295a(EnumC21234a.VERIFY_API_SOFT_SIGN_OUT, null));
    }

    /* renamed from: s0 */
    public final void m67714s0(C21127a.f fVar) {
        if (fVar.m67927a() == C21127a.f.a.COMPLETED) {
            String strM67928b = fVar.m67928b();
            if (TextUtils.isEmpty(strM67928b)) {
                AbstractC15131a.m52861j("VerificationApi", "remove all push notifications");
                ((InterfaceC21186a) this.f62625y.get()).mo68160a();
            } else {
                AbstractC15131a.m52863l("VerificationApi", "remove all push notifications by sessionId: %s", strM67928b);
                ((InterfaceC21186a) this.f62625y.get()).mo68161a(strM67928b);
            }
        }
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: t */
    public final void mo67401t(final VerificationApi.InterfaceC21038j interfaceC21038j) {
        this.f62616p.mo52130a().post(new Runnable() { // from class: ru.mail.libverify.api.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62507a.m67675E0(interfaceC21038j);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m67715t0(ru.mail.libverify.p571g.C21127a r20, ru.mail.libverify.p576k.C21148k.c r21) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.api.C21094q.m67715t0(ru.mail.libverify.g.a, ru.mail.libverify.k.k$c):void");
    }

    /* renamed from: u0 */
    public final void m67716u0(C21128b c21128b, boolean z11, C21136f.c cVar) {
        boolean zM67672A0 = false;
        AbstractC15131a.m52863l("VerificationApi", "processIpcConnectResult state %s", cVar);
        HashSet hashSet = new HashSet();
        switch (a.f62628b[cVar.ordinal()]) {
            case 1:
                if (!z11) {
                    hashSet.add(C21148k.d.UNABLE_TO_SHOW);
                }
                hashSet.add(C21148k.d.DELIVERED);
                break;
            case 2:
                if (z11) {
                    zM67672A0 = m67672A0(c21128b, true);
                    break;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                hashSet.add(C21148k.d.IPC_ACCESS_ERROR);
                if (!z11) {
                    hashSet.add(C21148k.d.UNABLE_TO_SHOW);
                    break;
                } else {
                    zM67672A0 = m67672A0(c21128b, true);
                    hashSet.add(C21148k.d.DELIVERED);
                    break;
                }
            default:
                throw new IllegalStateException("State should be defined before calling onConnectResult() callback");
        }
        m67704i0(new ArrayList(hashSet), c21128b, null);
        if (!zM67672A0) {
            this.f62607g.m67456e(c21128b.m67934e());
        }
        this.f62601a.mo68325a(this);
    }

    /* renamed from: v0 */
    public final void m67717v0(AbstractC21146a abstractC21146a, Throwable th2) {
        try {
            if (abstractC21146a instanceof C3390k) {
                C3390k c3390k = (C3390k) abstractC21146a;
                if (c3390k.m15204K() != null) {
                    boolean zEquals = c3390k.m15204K().equals("report_signout");
                    boolean zEquals2 = c3390k.m15204K().equals("report_soft_signout");
                    if (zEquals || zEquals2) {
                        m67719x0(false);
                    }
                }
            }
            AbstractC15131a.m52854c("VerificationApi", "handle server failure", th2);
            if (th2 instanceof ServerException) {
                this.f62606f.m68141q(abstractC21146a, (ServerException) th2);
                return;
            }
            if (!(th2 instanceof IOException)) {
                if (th2 instanceof ClientException) {
                    this.f62606f.m68140p(abstractC21146a, (ClientException) th2);
                    return;
                } else {
                    this.f62606f.m68130f(th2);
                    return;
                }
            }
            if (this.f62601a.getNetwork().mo52150c()) {
                abstractC21146a.getClass();
                if (AbstractC21146a.m67993F()) {
                    AbstractC15131a.m52853b("VerificationApi", "switched to the next api url");
                    this.f62606f.m68139o(abstractC21146a, (IOException) th2);
                }
            }
        } catch (Throwable th3) {
            AbstractC15131a.m52858g("VerificationApi", "failed to process server failure", th3);
        }
    }

    /* renamed from: w0 */
    public final void m67718w0(C21151o c21151o) {
        AbstractC15131a.m52863l("VerificationApi", "delayed verify status message %s", c21151o);
        C21090o1 c21090o1M67516c = c21151o.m68024u() != null ? this.f62602b.m67516c(c21151o.m68024u(), C21088o.c.ALL_HASHED) : null;
        if (c21090o1M67516c == null && (c21090o1M67516c = this.f62602b.m67516c(c21151o.m68029z(), C21088o.c.ALL)) != null) {
            AbstractC15131a.m52859h("VerificationApi", "Delayed response should contain hashed session id due to security reasons (not only session_id)! Response: %s", c21151o);
        }
        if (c21090o1M67516c != null) {
            c21090o1M67516c.m67620m0(c21151o);
        }
    }

    /* renamed from: x0 */
    public final void m67719x0(final boolean z11) {
        new Handler(this.f62601a.getContext().getMainLooper()).post(new Runnable() { // from class: ru.mail.libverify.api.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62486a.m67677G0(z11);
            }
        });
    }

    /* renamed from: y0 */
    public final void m67720y0(boolean z11, InterfaceC21058e interfaceC21058e) {
        InstanceConfig instanceConfigMo68336h = this.f62601a.mo68336h();
        m67686R0(false);
        C3390k c3390k = z11 ? new C3390k(instanceConfigMo68336h, C3391l.m15220n("phone", ((C23216e) instanceConfigMo68336h).getRegistrar().mo62777g())) : new C3390k(instanceConfigMo68336h, C3391l.m15220n("device", ((C23216e) instanceConfigMo68336h).getRegistrar().mo62777g()));
        this.f62598K.set(interfaceC21058e);
        AbstractC0232p.m766a((InterfaceC0217a) this.f62626z.get(), c3390k);
        this.f62606f.m68102I();
    }

    /* renamed from: z0 */
    public final boolean m67721z0(C21128b c21128b) {
        C21128b.a aVarM67936g = c21128b.m67936g();
        ArrayList arrayList = new ArrayList();
        String strM67949j = aVarM67936g.m67949j();
        String strM67943d = null;
        if (TextUtils.isEmpty(strM67949j)) {
            strM67949j = null;
        }
        String strM67948i = aVarM67936g.m67948i();
        if (TextUtils.isEmpty(strM67948i)) {
            strM67948i = null;
        }
        boolean z11 = this.f62601a.isDisabledSimDataSend().booleanValue() && strM67949j == null;
        if (!z11 && !TextUtils.equals(this.f62601a.getSimCardData().m69082c(), strM67949j)) {
            AbstractC15131a.m52859h("VerificationApi", "%s provided imsis are not equal to local imsi", this.f62601a.toString());
            arrayList.add(C21148k.d.IMSI_NOT_MATCH);
        }
        boolean z12 = this.f62601a.isDisabledSimDataSend().booleanValue() && strM67948i == null;
        if (!z12 && !TextUtils.equals(this.f62601a.getSimCardData().m69081b(), strM67948i)) {
            AbstractC15131a.m52859h("VerificationApi", "%s provided imeis are not equal to local imeis", this.f62601a.toString());
            arrayList.add(C21148k.d.IMEI_NOT_MATCH);
        }
        AbstractC15131a.m52863l("VerificationApi", "Imsi ignored: %s. Imei ignored: %s", Boolean.valueOf(z11), Boolean.valueOf(z12));
        if (!TextUtils.equals(AbstractC21229m.m68292v(this.f62601a.getId()), aVarM67936g.m67943d())) {
            AbstractC15131a.m52859h("VerificationApi", "%s provided id is not equal to local id", this.f62601a.toString());
            arrayList.add(C21148k.d.APPLICATION_ID_NOT_MATCH);
            strM67943d = aVarM67936g.m67943d();
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        m67704i0(arrayList, c21128b, strM67943d);
        return false;
    }

    @Override // ru.mail.libverify.api.InterfaceC21073j
    /* renamed from: c */
    public final ArrayList mo67497c() {
        return this.f62602b.m67515b(C21088o.c.ALL);
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: b */
    public final void mo67383b(String str, Long l11) {
        this.f62615o.m16000r(str, l11);
    }

    @Override // ru.mail.libverify.api.VerificationApi
    /* renamed from: a */
    public final void mo67382a(String str, Long l11, Long l12, Integer num, VerificationApi.InterfaceC21043o interfaceC21043o) {
        this.f62615o.m15993k(str, l11, l12, num, interfaceC21043o);
    }
}
