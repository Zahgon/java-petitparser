package org.petitparser.grammar.smalltalk;

import org.petitparser.parser.Parser;
import org.petitparser.parser.primitive.EpsilonParser;
import org.petitparser.tools.GrammarDefinition;
import static org.petitparser.parser.primitive.CharacterParser.any;
import static org.petitparser.parser.primitive.CharacterParser.digit;
import static org.petitparser.parser.primitive.CharacterParser.of;
import static org.petitparser.parser.primitive.CharacterParser.pattern;
import static org.petitparser.parser.primitive.CharacterParser.whitespace;
import static org.petitparser.parser.primitive.CharacterParser.word;
import static org.petitparser.parser.primitive.StringParser.of;

/**
 * Smalltalk grammar definition.
 */
public class SmalltalkDefinition extends GrammarDefinition {

    public SmalltalkDefinition() {
        other();
        number();
        smalltalk();
    }

    private void other() {
        // the original implementation uses a handwritten parser to
        // efficiently consume whitespace and comments
        def("whitespace", whitespace().or(ref("comment")));
        def("comment", of('"').seq(any().starLazy(of('"'))).seq(of('"')));
    }

    private void number() {
        // the original implementation uses the hand written number
        // parser of the system, this is the spec of the ANSI standard
        def("number", of('-').optional().seq(ref("positiveNumber")));
        def("positiveNumber", ref("scaledDecimal").or(ref("float")).or(ref("integer")));
        def("integer", ref("radixInteger").or(ref("decimalInteger")));
        def("decimalInteger", ref("digits"));
        def("digits", digit().plus());
        def("radixInteger", ref("radixSpecifier").seq(of('r')).seq(ref("radixDigits")));
        def("radixSpecifier", ref("digits"));
        def("radixDigits", pattern("0-9A-Z").plus());
        def("float", ref("mantissa").seq(ref("exponentLetter").seq(ref("exponent")).optional()));
        def("mantissa", ref("digits").seq(of('.')).seq(ref("digits")));
        def("exponent", of('-').seq(ref("decimalInteger")));
        def("exponentLetter", pattern("edq"));
        def("scaledDecimal", ref("scaledMantissa").seq(of('s')).seq(ref("fractionalDigits").optional()));
        def("scaledMantissa", ref("decimalInteger").or(ref("mantissa")));
        def("fractionalDigits", ref("decimalInteger"));
    }

    private Parser token(Object input) {
        Parser parser;
        if (input instanceof Parser) {
            parser = (Parser) input;
        } else if (input instanceof Character) {
            parser = of((Character) input);
        } else if (input instanceof String) {
            parser = of((String) input);
        } else {
            throw new IllegalStateException("Object not parsable: " + input);
        }
        return parser.token().trim(ref("whitespace"));
    }

    void smalltalk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
