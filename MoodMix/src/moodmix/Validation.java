package moodmix;

public class Validation {

	public static boolean isValidString(String value) {
		return value != null && !value.trim().isEmpty();
	}
}
