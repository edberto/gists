override fun holdBalance(spec: HoldBalanceSpec): HoldBalanceResult {
        if (spec.transactionDateTime != null && balanceHoldV2ConfigSupplier.get().isEnabled(CommonUtil.offsetDateTimefromEpochMillisInUTC(spec.transactionDateTime!!))) {
            return holdBalanceV2(spec)
        }

        return holdBalanceV1(spec)
    }