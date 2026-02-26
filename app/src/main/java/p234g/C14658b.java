package p234g;

import org.json.JSONException;
import org.json.JSONObject;
import p235g0.AbstractC14671l;

/* renamed from: g.b */
/* loaded from: classes.dex */
public class C14658b {

    /* renamed from: c */
    public static String f43528c = "core.ApiResponse";

    /* renamed from: a */
    public boolean f43529a;

    /* renamed from: b */
    public JSONObject f43530b;

    /* renamed from: a */
    public C14658b m51661a(String str) {
        this.f43529a = false;
        try {
            this.f43530b = new JSONObject(str);
            this.f43529a = true;
            return this;
        } catch (JSONException unused) {
            AbstractC14671l.m51722d(f43528c, "parseJsonResult fail, str = " + str);
            this.f43529a = false;
            return this;
        }
    }
}
