package de.hysky.skyblocker.skyblock.chat;

import java.lang.reflect.Field;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ChatPositionShareTest {
	private static boolean matches(String message) throws ReflectiveOperationException {
		Field field = ChatPositionShare.class.getDeclaredField("PATTERNS");
		field.setAccessible(true);
		return ((List<?>) field.get(null)).stream().map(Pattern.class::cast).anyMatch(pattern -> pattern.matcher(message).find());
	}

	private static void assertCoordinates(String message, String x, String y, String z) throws ReflectiveOperationException {
		Field field = ChatPositionShare.class.getDeclaredField("PATTERNS");
		field.setAccessible(true);
		for (Object value : (List<?>) field.get(null)) {
			Matcher matcher = ((Pattern) value).matcher(message);
			if (matcher.find()) {
				Assertions.assertEquals(List.of(x, y, z), List.of(matcher.group("x"), matcher.group("y"), matcher.group("z")));
				return;
			}
		}
		Assertions.fail("No coordinates found: " + message);
	}

	@Test
	void recognizesCoordinateSeparators() throws ReflectiveOperationException {
		assertCoordinates("Guild > Player: 143,\u202f108,\u202f93", "143", "108", "93");
		assertCoordinates("Guild > Player: 143,\u00a0108,\u00a093", "143", "108", "93");
		assertCoordinates("Guild > Player: -655\u00a0107\u00a0-741", "-655", "107", "-741");
		assertCoordinates("Guild > Player: -655\u202f107\u202f-741", "-655", "107", "-741");
		assertCoordinates("Guild > Player: -703.5 162 3.5", "-703", "162", "3");
		assertCoordinates("Guild > Player: 383.5, 126, 645.5", "383", "126", "645");
		Assertions.assertFalse(matches("Guild > Player: Bought an item for 16,322,498 coins"));
	}
}
