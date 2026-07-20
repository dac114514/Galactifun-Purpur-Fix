package io.github.addoncommunity.galactifun.util;

import lombok.experimental.UtilityClass;

/**
 * Simplified Chinese display names for built-in universe objects.
 *
 * <p>The English names remain the stable internal identifiers used by world
 * folders, configuration and persistent data.</p>
 */
@UtilityClass
public final class Localization {

    public static String objectName(String name) {
        return switch (name) {
            case "The Universe" -> "宇宙";
            case "Milky Way" -> "银河系";
            case "Solar System" -> "太阳系";
            case "Jupiter" -> "木星";
            case "Io" -> "木卫一";
            case "Europa" -> "木卫二";
            case "Saturn" -> "土星";
            case "Earth" -> "地球";
            case "Earth Orbit" -> "地球轨道";
            case "Venus" -> "金星";
            case "The Moon" -> "月球";
            case "Mars" -> "火星";
            case "Titan" -> "土卫六";
            case "Enceladus" -> "土卫二";
            default -> name;
        };
    }

    /**
     * Translates launch messages from existing installations that still have
     * the original English defaults in config.yml.
     */
    public static String launchMessage(String message) {
        return switch (message) {
            case "Forgetting parachutes" -> "忘记携带降落伞";
            case "Restocking snack bin" -> "补充零食储备";
            case "Aligning planets" -> "校准行星轨道";
            case "Igniting sun" -> "点燃太阳";
            case "Inventing funny launch messages" -> "编写有趣的发射提示";
            case "Thanking TheBusyBiscuit" -> "感谢 TheBusyBiscuit";
            case "Faking Moon landings" -> "伪造登月影像";
            case "Taking one small step" -> "迈出一小步";
            case "Going Boomer" -> "启动复古模式";
            case "Not going home" -> "不再返航";
            default -> message;
        };
    }
}
