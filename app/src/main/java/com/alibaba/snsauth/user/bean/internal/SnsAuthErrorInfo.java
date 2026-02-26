package com.alibaba.snsauth.user.bean.internal;

/* loaded from: classes4.dex */
public class SnsAuthErrorInfo {
    public static final int FACEBOOK_AUTH_FAILED_GET_TOKEN_FAILED = 20001;
    public static final int FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL = 20000;
    public static final int FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED = 20005;
    public static final int FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_RESPONSE_IS_NULL = 20003;
    public static final int FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_IS_NULL = 20002;
    public static final int FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_USERINFO_IS_NULL = 20004;
    public static final int GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_GOOGLE_AUTH_EXCEPTION = 10011;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_ACTIVITY_IS_NULL */
    public static final int f16228x5a3c9473 = 10005;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_GOOGLE_PLAY_SERVICES_AVAILABILITY_EXCEPTION */
    public static final int f16229x22fd1600 = 10006;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_OTHER_EXCEPTION */
    public static final int f16230x30d42299 = 10007;
    public static final int GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_IO_EXCEPTION = 10012;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_OTHER_ERROR */
    public static final int f16231x76a9d9c9 = 10010;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_REQUEST_CODE_RECOVER_FROM_AUTH_ERROR */
    public static final int f16232xbb5162d9 = 10008;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_REQUEST_CODE_RECOVER_FROM_PLAY_SERVICES_ERROR */
    public static final int f16233x14c0fdea = 10009;
    public static final int GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_OTHER_EXCEPTION = 10013;
    public static final int GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED = 10014;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_GOOGLE_AUTH_EXCEPTION */
    public static final int f16234x17370616 = 10015;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_IO_EXCEPTION */
    public static final int f16235x98a6305e = 10016;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_OTHER_EXCEPTION */
    public static final int f16236xf9f49498 = 10017;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_USER_INFO_FAILED */
    public static final int f16237x37c9565c = 10019;

    /* renamed from: GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_USER_INFO_FAILED_TOKEN_INVALID */
    public static final int f16238xa883d4ce = 10018;

    /* renamed from: GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_NOT_RECOVERY */
    public static final int f16239xf116860d = 10002;

    /* renamed from: GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY */
    public static final int f16240xc69ac001 = 10001;
    public static final int GOOGLE_AUTH_FAILED_NETWORK_IS_NOT_OK = 10004;
    public static final int GOOGLE_AUTH_FAILED_ON_ACTIVITY_RESULT_PICK_ACCOUNT_FAILED = 10003;
    public static final int GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL = 10000;
    public static final int INSTAGRAM_AUTH_GET_TOKEN_FAILED = 60000;
    public static final int INSTAGRAM_AUTH_GET_USER_INFO_FAILED = 60001;
    public static final int INSTAGRAM_AUTH_GET_USER_INFO_HTTP_REQUEST_FAILED = 60002;
    public static final int INSTAGRAM_AUTH_GET_USER_INFO_JSON_PARSE_FAILED = 60003;
    public static final int INSTAGRAM_AUTH_GET_USER_INFO_OTHER_ERROR = 60004;
    public static final int Ok_AUTH_FAILED_GET_TOKEN_FAILED = 50001;
    public static final int Ok_AUTH_FAILED_GET_USER_INFO_FAILED = 50002;
    public static final int Ok_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL = 50000;
    public static final int Ok_AUTH_OTHER_ERROR = 50003;
    public static final int TWITTER_AUTH_CANCEL = 40003;
    public static final int TWITTER_AUTH_FAILED_GET_TOKEN_FAILED = 40001;
    public static final int TWITTER_AUTH_FAILED_GET_USER_INFO_FAILED = 40002;
    public static final int TWITTER_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL = 40000;
    public static final int VK_AUTH_FAILED_GET_TOKEN_FAILED = 30000;
    public static final int VK_AUTH_FAILED_GET_TOKEN_FAILED_OTHER_ERROR = 30001;
    public static final int VK_AUTH_FAILED_GET_USER_INFO_FAILED = 30005;
    public static final int VK_AUTH_FAILED_GET_USER_INFO_FAILED_RESPONSE_IS_NULL = 30003;
    public static final int VK_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_IS_NULL = 30002;
    public static final int VK_AUTH_FAILED_GET_USER_INFO_FAILED_USERINFO_IS_NULL = 30004;
    public int err_code;
    public String err_msg;
    public String from;

    public interface Huawei {
        public static final int GET_AUTH_FAILED = 100000;
        public static final int GET_TOKEN_FAILED = 100001;
        public static final int GET_USER_INFO_FAILED = 100002;
        public static final int GET_USER_JSON_PARSE_FAILED = 100003;
        public static final int GET_USER_OTHER_ERROR = 100004;
    }

    public interface Mailru {
        public static final int GET_AUTH_FAILED = 80000;
        public static final int GET_TOKEN_FAILED = 80001;
        public static final int GET_USER_INFO_FAILED = 80002;
        public static final int GET_USER_JSON_PARSE_FAILED = 80003;
        public static final int GET_USER_OTHER_ERROR = 80004;
    }

    public interface Tiktok {
        public static final int GET_AUTH_FAILED = 70000;
        public static final int GET_TOKEN_FAILED = 70001;
        public static final int GET_USER_INFO_FAILED = 70002;
        public static final int GET_USER_JSON_PARSE_FAILED = 70003;
        public static final int GET_USER_OTHER_ERROR = 70004;
    }
}
