/**
 * 
 */
package com.trading_insight.app.equity.controller;

import com.trading_insight.app.equity.model.OhlcMatchingEqRequest;
import com.trading_insight.app.equity.model.OhlcMatchingEqResponse;
import com.trading_insight.app.equity.model.Security;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @author HOME
 *
 */

@RestController
public class EquityController {

	@RequestMapping(value = "/listAllEq", method = RequestMethod.GET)
	public List<Security> getAllSec() {

		return null;
	}

	@RequestMapping(value = "/getReqJSON", method = RequestMethod.GET)
	public OhlcMatchingEqRequest getReJSON() {
		OhlcMatchingEqRequest r = new OhlcMatchingEqRequest();
		r.setDeltaPct(3.43f);
		r.setStartDate(LocalDate.now());
		r.setEndDate(LocalDate.now());
		r.setPeriodCode("W");
		r.setPriceRangeStart(300.14f);
		r.setPriceRangeStart(340.14f);

		List<String> lstScripCode = new ArrayList<String>();
		lstScripCode.add("TECHM");
		lstScripCode.add("INFY");
		lstScripCode.add("TCS");
		r.setLstScripCode(lstScripCode);

		return r;
	}

	@RequestMapping(value = "/getMatchingEq", method = RequestMethod.POST, consumes = "application/json", produces = "application/json")
	public OhlcMatchingEqResponse getMatchingEq(@RequestBody OhlcMatchingEqRequest reqData) {
		return null;
	}

}
