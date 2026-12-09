package com.tencentcloudapi.makers.v20261113;
public enum MakersErrorCode {
     /* Operation failed. */
     FAILEDOPERATION("FailedOperation"),
     
     /* FailedOperation.DatabaseCreating */
     FAILEDOPERATION_DATABASECREATING("FailedOperation.DatabaseCreating"),
     
     /* FailedOperation.DatabaseNotReady */
     FAILEDOPERATION_DATABASENOTREADY("FailedOperation.DatabaseNotReady"),
     
     /* Git authorization has expired. */
     FAILEDOPERATION_GITAUTHEXPIRED("FailedOperation.GitAuthExpired"),
     
     /* FailedOperation.ZoneNotReady */
     FAILEDOPERATION_ZONENOTREADY("FailedOperation.ZoneNotReady"),
     
     /* Internal error. */
     INTERNALERROR("InternalError"),
     
     /* Parameter error. */
     INVALIDPARAMETER("InvalidParameter"),
     
     /* Invalid parameter value, or the requested resource does not belong to the current account. */
     INVALIDPARAMETER_SECURITY("InvalidParameter.Security"),
     
     /* The quota limit is exceeded. */
     LIMITEXCEEDED("LimitExceeded"),
     
     /* The current plan does not support this operation, or the plan quota limit has been reached. */
     LIMITEXCEEDED_QUOTA("LimitExceeded.Quota"),
     
     /* OperationDenied.DatabaseAccessNotApproved */
     OPERATIONDENIED_DATABASEACCESSNOTAPPROVED("OperationDenied.DatabaseAccessNotApproved"),
     
     /* ResourceInUse.Alias */
     RESOURCEINUSE_ALIAS("ResourceInUse.Alias"),
     
     /* ResourceInUse.Binding */
     RESOURCEINUSE_BINDING("ResourceInUse.Binding"),
     
     /* ResourceInUse.DatabaseName */
     RESOURCEINUSE_DATABASENAME("ResourceInUse.DatabaseName"),
     
     /* Resources do not exist. */
     RESOURCENOTFOUND("ResourceNotFound"),
     
     /* The resource is unavailable. */
     RESOURCEUNAVAILABLE("ResourceUnavailable"),
     
     /* Unauthorized operation. */
     UNAUTHORIZEDOPERATION("UnauthorizedOperation");
     
    private String value;
    private MakersErrorCode (String value){
        this.value = value;
    }
    /**
     * @return errorcode value
     */
    public String getValue() {
        return value;
    }
}

