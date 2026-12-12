class Solution {
    private int idx = 0;

    public boolean parseBoolExpr(String expression) {
        idx = 0;
        return parse(expression);
    }

    private boolean parse(String expr) {
        char op = expr.charAt(idx++);

        if (op == 't') return true;
        if (op == 'f') return false;

        if (op == '!') {
            idx++; // consume '('
            boolean res = !parse(expr);
            idx++; // consume ')'
            return res;
        }

        // op is either '&' or '|'
        boolean isAnd = (op == '&');
        boolean res = isAnd; // true for '&', false for '|'
        idx++; // consume '('

        while (expr.charAt(idx) != ')') {
            if (expr.charAt(idx) == ',') {
                idx++; // consume ','
            }
            boolean val = parse(expr);
            res = isAnd ? (res && val) : (res || val);
        }

        idx++; // consume ')'
        return res;
    }
}