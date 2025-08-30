package com.trading_insight.app.equity.service;

import java.util.List;

import com.trading_insight.app.equity.model.OhlcMatchingEqRequest;
import com.trading_insight.app.equity.model.Security;
import com.trading_insight.app.equity.model.securityWithPctChange;

public interface OhlcService {
	
	public void filterMatchingEq(OhlcMatchingEqRequest reqData, List<Security> lstAllEq, List<securityWithPctChange> lstMatchingEq);

}
