package com.xxxd86.speakchannel;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import com.xxxd86.speakchannel.ChatTextActivity;
import com.xxxd86.speakchannel.databinding.ActivityChatTextBinding;
import defpackage.mi0;
import defpackage.rt0;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public final class ChatTextActivity extends BaseActivityLate<ActivityChatTextBinding> implements TextToSpeech.OnInitListener {
    public final String c;
    public TextToSpeech d;

    public /* synthetic */ class a extends mi0 implements Function1 {
        public static final a m = new a();

        public a() {
            super(1, ActivityChatTextBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/xxxd86/speakchannel/databinding/ActivityChatTextBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public final ActivityChatTextBinding invoke(LayoutInflater layoutInflater) {
            rt0.f(layoutInflater, "p0");
            return ActivityChatTextBinding.inflate(layoutInflater);
        }
    }

    public ChatTextActivity() {
        super(a.m);
        this.c = "SpeechDemo";
    }

    public static final void J(ChatTextActivity chatTextActivity, View view) {
        rt0.f(chatTextActivity, "this$0");
        TextToSpeech textToSpeech = chatTextActivity.d;
        if (textToSpeech != null) {
            textToSpeech.speak(((ActivityChatTextBinding) chatTextActivity.getBinding()).editTextText.getText().toString(), 0, null, null);
        }
    }

    @Override // com.xxxd86.speakchannel.BaseActivityLate
    public void H() {
        ((ActivityChatTextBinding) getBinding()).button.setOnClickListener(new View.OnClickListener() { // from class: vr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatTextActivity.J(this.a, view);
            }
        });
    }

    @Override // com.xxxd86.speakchannel.BaseActivityLate, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d = new TextToSpeech(this, this);
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int i) {
        ActivityChatTextBinding activityChatTextBinding;
        Button button;
        if (i == 0) {
            TextToSpeech textToSpeech = this.d;
            Integer numValueOf = textToSpeech != null ? Integer.valueOf(textToSpeech.setLanguage(Locale.CHINA)) : null;
            if (numValueOf != null && numValueOf.intValue() == -1) {
                return;
            }
            if ((numValueOf != null && numValueOf.intValue() == -2) || (activityChatTextBinding = (ActivityChatTextBinding) getBinding()) == null || (button = activityChatTextBinding.button) == null) {
                return;
            }
            button.setEnabled(true);
        }
    }
}
