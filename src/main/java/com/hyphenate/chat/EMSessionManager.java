package com.hyphenate.chat;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* loaded from: classes2.dex */
class EMSessionManager {
    private static final String PREF_KEY_LOGIN_PWD = "easemob.chat.loginpwd";
    private static final String PREF_KEY_LOGIN_TOKEN = "easemob.chat.login.token";
    private static final String PREF_KEY_LOGIN_USER = "easemob.chat.loginuser";
    private static final String PREF_KEY_LOGIN_WITH_TOKEN = "easemob.chat.login_with_token";
    private static final String TAG = "Session";
    private static EMSessionManager instance = new EMSessionManager();
    private Context appContext = null;
    public EMContact currentUser = null;
    private String lastLoginUser = null;
    private String lastLoginPwd = null;
    private String lastLoginToken = null;

    public static synchronized EMSessionManager getInstance() {
        try {
            EMSessionManager eMSessionManager = instance;
            if (eMSessionManager.appContext == null) {
                eMSessionManager.appContext = EMClient.getInstance().getContext();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void clearLastLoginPwd() {
        try {
            this.lastLoginPwd = "";
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.appContext).edit();
            editorEdit.putString(PREF_KEY_LOGIN_PWD, this.lastLoginPwd);
            editorEdit.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearLastLoginToken() {
        try {
            this.lastLoginToken = "";
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.appContext).edit();
            editorEdit.putString(PREF_KEY_LOGIN_TOKEN, this.lastLoginToken);
            editorEdit.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearLastLoginUser() {
        try {
            this.lastLoginUser = "";
            EMContact eMContact = this.currentUser;
            eMContact.username = "";
            eMContact.nick = "";
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.appContext).edit();
            editorEdit.putString(PREF_KEY_LOGIN_USER, this.lastLoginUser);
            editorEdit.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getLastLoginPwd() {
        if (this.lastLoginPwd == null) {
            String string = PreferenceManager.getDefaultSharedPreferences(this.appContext).getString(PREF_KEY_LOGIN_PWD, "");
            if (string.equals("")) {
                this.lastLoginPwd = "";
                return "";
            }
            try {
                this.lastLoginPwd = EMClient.getInstance().getCryptoUtils().decryptBase64String(string);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.lastLoginPwd;
    }

    public String getLastLoginToken() {
        if (this.lastLoginToken == null) {
            String string = PreferenceManager.getDefaultSharedPreferences(this.appContext).getString(PREF_KEY_LOGIN_TOKEN, "");
            if (string.equals("")) {
                this.lastLoginToken = "";
                return "";
            }
            try {
                this.lastLoginToken = EMClient.getInstance().getCryptoUtils().decryptBase64String(string);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.lastLoginToken;
    }

    public String getLastLoginUser() {
        if (this.lastLoginUser == null) {
            this.lastLoginUser = PreferenceManager.getDefaultSharedPreferences(this.appContext).getString(PREF_KEY_LOGIN_USER, "");
            this.currentUser = new EMContact(this.lastLoginUser);
        }
        return this.lastLoginUser;
    }

    public String getLoginUserName() {
        return this.currentUser.username;
    }

    public boolean isLastLoginWithToken() {
        return PreferenceManager.getDefaultSharedPreferences(this.appContext).getBoolean(PREF_KEY_LOGIN_WITH_TOKEN, false);
    }

    public void setLastLoginPwd(String str) {
        if (str == null) {
            return;
        }
        this.lastLoginPwd = str;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.appContext).edit();
        try {
            editorEdit.putString(PREF_KEY_LOGIN_PWD, EMClient.getInstance().getCryptoUtils().encryptBase64String(str));
            editorEdit.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setLastLoginToken(String str) {
        if (str == null) {
            return;
        }
        this.lastLoginToken = str;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.appContext).edit();
        try {
            editorEdit.putString(PREF_KEY_LOGIN_TOKEN, EMClient.getInstance().getCryptoUtils().encryptBase64String(str));
            editorEdit.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setLastLoginUser(String str) {
        if (str == null) {
            return;
        }
        this.currentUser = new EMContact(str);
        this.lastLoginUser = str;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.appContext).edit();
        editorEdit.putString(PREF_KEY_LOGIN_USER, str);
        editorEdit.commit();
    }

    public void setLastLoginWithToken(boolean z) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.appContext).edit();
        editorEdit.putBoolean(PREF_KEY_LOGIN_WITH_TOKEN, z);
        editorEdit.commit();
    }
}
