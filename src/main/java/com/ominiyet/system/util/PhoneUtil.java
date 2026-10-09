package com.ominiyet.system.util;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import org.springframework.stereotype.Component;

@Component
public class PhoneUtil {

    private static final PhoneNumberUtil PHONE_UTIL = PhoneNumberUtil.getInstance();

    public record ParsedPhone(
            String e164,
            String national,
            String subscriberNumber,
            String countryCode,
            String callingCode
    ) {}

    public ParsedPhone parseAndValidate(String rawInput, String defaultRegion) {
        if (rawInput == null || rawInput.isBlank()) {
            throw new IllegalArgumentException("Phone number must not be blank.");
        }

        Phonenumber.PhoneNumber number;
        try {
            number = PHONE_UTIL.parse(rawInput, defaultRegion);
        } catch (NumberParseException e) {
            throw new IllegalArgumentException("Unable to parse phone number: " + rawInput);
        }

        if (!PHONE_UTIL.isValidNumber(number)) {
            throw new IllegalArgumentException("Invalid phone number: " + rawInput);
        }

        String e164 = PHONE_UTIL.format(number, PhoneNumberUtil.PhoneNumberFormat.E164);
        String national = PHONE_UTIL.format(number, PhoneNumberUtil.PhoneNumberFormat.NATIONAL)
                .replaceAll("[^0-9]", "");
        String regionCode = PHONE_UTIL.getRegionCodeForNumber(number);
        String callingCode = "+" + number.getCountryCode();
        String subscriberNumber = String.valueOf(number.getNationalNumber());

        return new ParsedPhone(e164, national, subscriberNumber, regionCode, callingCode);
    }

    public ParsedPhone parseAndValidate(String rawInput) {
        return parseAndValidate(rawInput, null);
    }

    public static String mask(String e164) {
        if (e164 == null || e164.length() < 6) return "••••••";
        String digits = e164.replaceAll("[^0-9]", "");
        String prefix = e164.startsWith("+") ? "+" : "";
        return prefix + digits.substring(0, Math.min(4, digits.length()))
                + "*****"
                + digits.substring(Math.max(0, digits.length() - 2));
    }
}
