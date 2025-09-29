package com.facebook.react.fabric.internal.interop;

import cn.leancloud.command.BlacklistCommandPacket;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import defpackage.rt0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class InteropUIBlockListener implements UIManagerListener {
    private final List<UIBlock> beforeUIBlocks = new ArrayList();
    private final List<UIBlock> afterUIBlocks = new ArrayList();

    public final synchronized void addUIBlock(UIBlock uIBlock) {
        rt0.f(uIBlock, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        this.afterUIBlocks.add(uIBlock);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uIManager) {
        rt0.f(uIManager, "uiManager");
        didMountItems(uIManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uIManager) {
        rt0.f(uIManager, "uiManager");
        if (this.afterUIBlocks.isEmpty()) {
            return;
        }
        for (UIBlock uIBlock : this.afterUIBlocks) {
            if (uIManager instanceof UIBlockViewResolver) {
                uIBlock.execute((UIBlockViewResolver) uIManager);
            }
        }
        this.afterUIBlocks.clear();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uIManager) {
        rt0.f(uIManager, "uiManager");
    }

    public final List<UIBlock> getAfterUIBlocks$ReactAndroid_release() {
        return this.afterUIBlocks;
    }

    public final List<UIBlock> getBeforeUIBlocks$ReactAndroid_release() {
        return this.beforeUIBlocks;
    }

    public final synchronized void prependUIBlock(UIBlock uIBlock) {
        rt0.f(uIBlock, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        this.beforeUIBlocks.add(uIBlock);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uIManager) {
        rt0.f(uIManager, "uiManager");
        willMountItems(uIManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uIManager) {
        rt0.f(uIManager, "uiManager");
        if (this.beforeUIBlocks.isEmpty()) {
            return;
        }
        for (UIBlock uIBlock : this.beforeUIBlocks) {
            if (uIManager instanceof UIBlockViewResolver) {
                uIBlock.execute((UIBlockViewResolver) uIManager);
            }
        }
        this.beforeUIBlocks.clear();
    }
}
