package com.github.besok.foresterintellijplugin.run;

import javax.swing.JCheckBox;

public final class RunEditorCheckBoxes {
    private RunEditorCheckBoxes() {
    }

    public static void onUserChange(Runnable notifyEditor, JCheckBox... options) {
        // Action events cover mouse and keyboard activation, but not setSelected during reset.
        for (JCheckBox option : options) {
            option.addActionListener(event -> notifyEditor.run());
        }
    }
}
