package tinkersurvival.util;

import java.util.Arrays;
import java.util.List;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;

public class Chat {

    // Tool classes that have a lang key: tinkersurvival.toolclass.<class>
    private static final List<String> TOOL_CLASSES = Arrays.asList(
        "pickaxe", "axe", "shovel", "hoe", "sword", "shears", "bow", "wrench", "hammer", "mattock"
    );

    public static void sendMessage(EntityPlayer player, String title, String replace) {
        ITextComponent arg;

        if (replace != null && TOOL_CLASSES.contains(replace)) {
            // Translate the tool class on the client instead of showing the raw English id
            arg = new TextComponentTranslation("tinkersurvival.toolclass." + replace);
        } else {
            arg = new TextComponentString(replace == null ? "" : replace);
        }

        TextComponentTranslation msg = new TextComponentTranslation(title, arg);
        player.sendMessage(msg);
    }

}
