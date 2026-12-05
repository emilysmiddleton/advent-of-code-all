package esm.aoc.y26.day05;

import java.net.Inet4Address;
import java.util.function.Function;
import java.util.regex.Pattern;

public interface Instruction extends Function<Integer, Integer> {

    Instruction BACKSPACE = i -> i / 10;
    Instruction OCTAL = i -> Integer.parseInt(Integer.toOctalString(i));
    Pattern MULTIPLY = Pattern.compile("\\[\\*(\\d+)]");
    Pattern DIVIDE = Pattern.compile("\\[/(\\d+)]");
    Pattern REPLACE = Pattern.compile("\\[(\\d+)->(\\d+)]");
    Pattern NUMBER = Pattern.compile("\\[(\\d+)]");

    static Instruction parse(final String input) {
        if ("[bksp]".equals(input)) {
            return BACKSPACE;
        }
        if ("[oct]".equals(input)) {
            return OCTAL;
        }
        final var multiply = MULTIPLY.matcher(input);
        if (multiply.matches()) {
            return i -> i * Integer.parseInt(multiply.group(1));
        }
        final var divide = DIVIDE.matcher(input);
        if (divide.matches()) {
            return i -> i / Integer.parseInt(divide.group(1));
        }
        final var replace = REPLACE.matcher(input);
        if (replace.matches()) {
            return i -> Integer.parseInt(Integer.toString(i).replaceAll(replace.group(1), replace.group(2)));
        }
        final var number = NUMBER.matcher(input);
        if (number.matches()) {
            return i -> i * 10 + Integer.parseInt(number.group(1));
        }
        throw new IllegalArgumentException(input);
    }

}
