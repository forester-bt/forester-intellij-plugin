package com.github.besok.foresterintellijplugin.run;

import javax.swing.JCheckBox;
import javax.swing.SwingUtilities;
import java.util.concurrent.atomic.AtomicInteger;

/** Run headlessly with a JDK, without starting an IntelliJ instance. */
public class RunEditorCheckBoxesTest {
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            AtomicInteger changes = new AtomicInteger();
            JCheckBox[] options = {new JCheckBox("Autodetect"), new JCheckBox("Logging")};
            RunEditorCheckBoxes.onUserChange(changes::incrementAndGet, options);

            for (JCheckBox option : options) {
                option.setSelected(true);
                option.setSelected(false);
            }
            if (changes.get() != 0) {
                throw new AssertionError("Reset marked the editor modified");
            }

            for (JCheckBox option : options) {
                option.doClick(0);
                option.doClick(0);
            }
            if (changes.get() != 4) {
                throw new AssertionError("Expected one notification per user action");
            }
        });
    }
}
