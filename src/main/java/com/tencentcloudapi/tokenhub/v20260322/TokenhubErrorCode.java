package com.tencentcloudapi.tokenhub.v20260322;
public enum TokenhubErrorCode {
     /* InternalError.BaradError */
     INTERNALERROR_BARADERROR("InternalError.BaradError"),
     
     /* InternalError.InternalError */
     INTERNALERROR_INTERNALERROR("InternalError.InternalError"),
     
     /* InvalidParameter.InvalidParameter */
     INVALIDPARAMETER_INVALIDPARAMETER("InvalidParameter.InvalidParameter"),
     
     /* InvalidParameter.Limit */
     INVALIDPARAMETER_LIMIT("InvalidParameter.Limit"),
     
     /* InvalidParameter.PeriodExceedsSpan */
     INVALIDPARAMETER_PERIODEXCEEDSSPAN("InvalidParameter.PeriodExceedsSpan"),
     
     /* InvalidParameter.PeriodTooFineForData */
     INVALIDPARAMETER_PERIODTOOFINEFORDATA("InvalidParameter.PeriodTooFineForData"),
     
     /* InvalidParameter.TooManyObjects */
     INVALIDPARAMETER_TOOMANYOBJECTS("InvalidParameter.TooManyObjects"),
     
     /* InvalidParameterValue.InvalidParameterValue */
     INVALIDPARAMETERVALUE_INVALIDPARAMETERVALUE("InvalidParameterValue.InvalidParameterValue"),
     
     /* The quota limit is exceeded. */
     LIMITEXCEEDED("LimitExceeded"),
     
     /* MissingParameter.MissingParameter */
     MISSINGPARAMETER_MISSINGPARAMETER("MissingParameter.MissingParameter"),
     
     /* Operation denied. */
     OPERATIONDENIED("OperationDenied"),
     
     /* The resource does not exist. */
     RESOURCENOTFOUND("ResourceNotFound"),
     
     /* ResourceNotFound.EndpointNotFound */
     RESOURCENOTFOUND_ENDPOINTNOTFOUND("ResourceNotFound.EndpointNotFound"),
     
     /* ResourceNotFound.GlossaryNotFound */
     RESOURCENOTFOUND_GLOSSARYNOTFOUND("ResourceNotFound.GlossaryNotFound"),
     
     /* ResourceNotFound.ModelNotFound */
     RESOURCENOTFOUND_MODELNOTFOUND("ResourceNotFound.ModelNotFound"),
     
     /* ResourceNotFound.ResourceNotFound */
     RESOURCENOTFOUND_RESOURCENOTFOUND("ResourceNotFound.ResourceNotFound"),
     
     /* UnauthorizedOperation.UnauthorizedOperation */
     UNAUTHORIZEDOPERATION_UNAUTHORIZEDOPERATION("UnauthorizedOperation.UnauthorizedOperation");
     
    private String value;
    private TokenhubErrorCode (String value){
        this.value = value;
    }
    /**
     * @return errorcode value
     */
    public String getValue() {
        return value;
    }
}

