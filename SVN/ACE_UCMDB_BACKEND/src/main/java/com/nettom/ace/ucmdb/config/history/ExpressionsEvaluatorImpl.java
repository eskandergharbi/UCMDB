package com.nettom.ace.ucmdb.config.history;

import java.util.Map;

import com.nettom.ace.history.utils.ExpressionParser;
import com.nettom.ace.history.utils.ExpressionsEvaluator;

public class ExpressionsEvaluatorImpl implements ExpressionsEvaluator {

	public Object evaluate(String expression, Map<String, Object> variables) {
		
		return ExpressionParser.NULL_VALUE;
	}


}
