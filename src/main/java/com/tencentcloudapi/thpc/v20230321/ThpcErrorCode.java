package com.tencentcloudapi.thpc.v20230321;
public enum ThpcErrorCode {
     /* The parameters are mutually exclusive. You can specify only one of them. */
     INVALIDPARAMETER_ATMOSTONE("InvalidParameter.AtMostOne"),
     
     /* Invalid parameter format. */
     INVALIDPARAMETER_MALFORMED("InvalidParameter.Malformed"),
     
     /* The CVM instance ID format is invalid. */
     INVALIDPARAMETERVALUE_INVALIDCVMINSTANCEIDMALFORMED("InvalidParameterValue.InvalidCvmInstanceIdMalformed"),
     
     /* The workspace instance ID format does not meet the specification. */
     INVALIDPARAMETERVALUE_INVALIDSPACEIDMALFORMED("InvalidParameterValue.InvalidSpaceIdMalformed"),
     
     /* In the subscription payment mode, Period only supports one of the following values: [12, 24, 36, 48, 60]. */
     INVALIDPARAMETERVALUE_INVALIDUNDERWRITEPERIOD("InvalidParameterValue.InvalidUnderwritePeriod"),
     
     /* Failed to find the workspace instance. */
     INVALIDPARAMETERVALUE_SPACEIDNOTFOUND("InvalidParameterValue.SpaceIdNotFound"),
     
     /* The workspace specification is unavailable. */
     INVALIDPARAMETERVALUE_SPACETYPENOTAVAILABLE("InvalidParameterValue.SpaceTypeNotAvailable"),
     
     /* Duplicate parameter values. This operation is not supported. */
     INVALIDPARAMETERVALUE_VALUEDUPLICATED("InvalidParameterValue.ValueDuplicated"),
     
     /* UnsupportedOperation.InternationalPrepaidWorkspaceNotReturnable */
     UNSUPPORTEDOPERATION_INTERNATIONALPREPAIDWORKSPACENOTRETURNABLE("UnsupportedOperation.InternationalPrepaidWorkspaceNotReturnable"),
     
     /* The billing mode of the instance does not support the current operation. */
     UNSUPPORTEDOPERATION_SPACECHARGETYPE("UnsupportedOperation.SpaceChargeType"),
     
     /* The current operation is not supported for workspace instances in the isolated state. */
     UNSUPPORTEDOPERATION_WORKSPACESTATEARREARS("UnsupportedOperation.WorkspaceStateArrears");
     
    private String value;
    private ThpcErrorCode (String value){
        this.value = value;
    }
    /**
     * @return errorcode value
     */
    public String getValue() {
        return value;
    }
}

