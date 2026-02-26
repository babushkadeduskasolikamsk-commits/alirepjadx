package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.n */
/* loaded from: classes4.dex */
public class C8326n extends AbstractC8324l {

    /* renamed from: d */
    public static final UriMatcher f25636d;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f25636d = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public C8326n(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.AbstractC8324l
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo31360a(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8324l
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream mo31361b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamM31389e = m31389e(uri, contentResolver);
        if (inputStreamM31389e != null) {
            return inputStreamM31389e;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    /* renamed from: e */
    public final InputStream m31389e(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = f25636d.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return m31390f(contentResolver, uri);
            }
            if (iMatch != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return m31390f(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* renamed from: f */
    public final InputStream m31390f(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public Class getDataClass() {
        return InputStream.class;
    }
}
