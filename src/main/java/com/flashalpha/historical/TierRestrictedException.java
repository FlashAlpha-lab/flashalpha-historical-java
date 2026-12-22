package com.flashalpha.historical;

import com.google.gson.JsonObject;

/**
 * HTTP 403. The Historical API needs Growth or higher. Growth covers the last 12 months (an
 * older date returns {@code required_plan: "Alpha"} with {@code earliest_date}); Alpha covers
 * the full archive and the Alpha-only endpoints.
 */
public class TierRestrictedException extends FlashAlphaHistoricalException {
    private final String currentPlan;
    private final String requiredPlan;

    public TierRestrictedException(String message, JsonObject response, String currentPlan, String requiredPlan) {
        super(message, 403, response);
        this.currentPlan = currentPlan;
        this.requiredPlan = requiredPlan;
    }

    public String getCurrentPlan() { return currentPlan; }
    public String getRequiredPlan() { return requiredPlan; }
}
