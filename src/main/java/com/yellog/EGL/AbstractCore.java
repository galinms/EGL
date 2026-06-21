package com.yellog.EGL;

import com.yellog.EGL.keyBind.IKeyBind;
import com.yellog.EGL.keyBind.KeyBind;
import com.yellog.EGL.keyBind.KeyBindBiSwitch;
import com.yellog.EGL.keyBind.KeyBindSwitch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractCore implements Core, IKeyBind {

    private final Map<KeyBind.Key, List<KeyBind>> keyBinds = new HashMap<>();

    @Override
    public void addKeyBind(KeyBind keyBind) {
        List<KeyBind> binds = keyBinds.get(keyBind.key);
        if (binds == null) binds = new ArrayList<>();
        binds.add(keyBind);
        keyBinds.put(keyBind.key, binds);
    }

    @Override
    public void removeKeyBind(KeyBind keyBind) {
        List<KeyBind> binds = keyBinds.get(keyBind.key);
        if (binds == null) return;
        binds.remove(keyBind);
    }

    public void updateKeyBind(int key, boolean state, List<KeyboardInfo.Key> keys) {
        for (KeyBind.Key k : keyBinds.keySet()) {
            if (k.key == key) {
                if (k.delay.equals(0, 0)) {
                    for (KeyBind kb : keyBinds.get(k)) if (k.state == state || kb instanceof KeyBindSwitch || kb instanceof KeyBindBiSwitch) kb.keyTyped(state);
                } else
                    for (KeyboardInfo.Key k2 : keys)
                        if (k2.key == key && k.delay.getX() <= k2.getDelay() && k2.getDelay() <= k.delay.getY())
                            for (KeyBind kb : keyBinds.get(k)) kb.keyTyped(state);
            }
        }
    }

    @Override
    public Map<KeyBind.Key, List<KeyBind>> getKeyBinds() {
        return keyBinds;
    }

}
