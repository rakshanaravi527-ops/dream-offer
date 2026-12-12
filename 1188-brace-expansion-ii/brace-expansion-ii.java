import java.util.*;

class Solution {
    private int idx = 0;

    public List<String> braceExpansionII(String expression) {
        idx = 0;
        Set<String> result = parseUnion(expression);
        List<String> sorted = new ArrayList<>(result);
        Collections.sort(sorted);
        return sorted;
    }

    // Parses comma-separated expressions: term1,term2,...
    private Set<String> parseUnion(String expr) {
        Set<String> unionSet = new HashSet<>();
        while (idx < expr.length() && expr.charAt(idx) != '}') {
            Set<String> termSet = parseConcat(expr);
            unionSet.addAll(termSet);
            if (idx < expr.length() && expr.charAt(idx) == ',') {
                idx++; // consume ','
            }
        }
        return unionSet;
    }

    // Parses adjacent concatenated factors: factor1 factor2 ...
    private Set<String> parseConcat(String expr) {
        Set<String> current = new HashSet<>();
        current.add("");

        while (idx < expr.length()) {
            char c = expr.charAt(idx);
            if (c == ',' || c == '}') {
                break;
            }

            Set<String> nextPart;
            if (c == '{') {
                idx++; // consume '{'
                nextPart = parseUnion(expr);
                idx++; // consume '}'
            } else {
                nextPart = new HashSet<>();
                nextPart.add(String.valueOf(c));
                idx++; // consume lowercase letter
            }

            Set<String> nextCurrent = new HashSet<>();
            for (String left : current) {
                for (String right : nextPart) {
                    nextCurrent.add(left + right);
                }
            }
            current = nextCurrent;
        }

        return current;
    }
}