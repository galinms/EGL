package com.yellog.EGL.keyBind;

import com.yellog.EGL.KeyboardInfo;

import java.util.List;
import java.util.Map;

public interface IKeyBind {

    void addKeyBind(KeyBind keyBind);
    void removeKeyBind(KeyBind keyBind);
    void updateKeyBind(int key, boolean state, List<KeyboardInfo.Key> keys);
    Map<KeyBind.Key, List<KeyBind>> getKeyBinds();

}
