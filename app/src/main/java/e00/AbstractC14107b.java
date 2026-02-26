package e00;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import java.util.ArrayList;

/* renamed from: e00.b */
/* loaded from: classes5.dex */
public abstract class AbstractC14107b {
    /* renamed from: a */
    public static SafeParcelable m49858a(byte[] bArr, Parcelable.Creator creator) {
        AbstractC13910m.m49335l(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        SafeParcelable safeParcelable = (SafeParcelable) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return safeParcelable;
    }

    /* renamed from: b */
    public static ArrayList m49859b(Intent intent, String str, Parcelable.Creator creator) {
        ArrayList arrayList = (ArrayList) intent.getSerializableExtra(str);
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList2.add(m49858a((byte[]) arrayList.get(i11), creator));
        }
        return arrayList2;
    }
}
