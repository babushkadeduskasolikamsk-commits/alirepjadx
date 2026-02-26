package sb;

/* renamed from: sb.b */
/* loaded from: classes4.dex */
public abstract class AbstractC21503b {
    /* renamed from: a */
    public static String m69017a(String str, String str2) {
        return "https://api.instagram.com/oauth/authorize/?client_id=" + str + "&redirect_uri=" + str2 + "&response_type=code&scope=user_profile&hl=en";
    }

    /* renamed from: b */
    public static String m69018b(String str, String str2) {
        return "https://api.instagram.com/oauth/authorize/?client_id=" + str + "&redirect_uri=" + str2 + "&response_type=code&scope=user_profile";
    }

    /* renamed from: c */
    public static String m69019c(String str) {
        return "https://graph.instagram.com/me?fields=account_type,id,ig_id,username&access_token=" + str;
    }
}
