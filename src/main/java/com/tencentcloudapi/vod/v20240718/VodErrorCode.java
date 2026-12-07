package com.tencentcloudapi.vod.v20240718;
public enum VodErrorCode {
     /* The app ID does not match the bucket id. */
     FAILEDOPERATION_BUCKETIDNOTMATCH("FailedOperation.BucketIdNotMatch"),
     
     /* The incremental data migration policy for the bucket is being deployed. */
     FAILEDOPERATION_BUCKETINCREMENTALMIGRATIONSTRATEGYDEPLOYING("FailedOperation.BucketIncrementalMigrationStrategyDeploying"),
     
     /* The bucket incremental migration policy exceeds the limit. */
     FAILEDOPERATION_INCREMENTALMIGRATIONSTRATEGYOVERLIMIT("FailedOperation.IncrementalMigrationStrategyOverLimit"),
     
     /* The number of storage entries exceeds the limit. */
     FAILEDOPERATION_STORAGEREGIONBUCKETOVERLIMIT("FailedOperation.StorageRegionBucketOverLimit"),
     
     /* Internal error. */
     INTERNALERROR("InternalError"),
     
     /* Invalid Filter */
     INVALIDFILTER("InvalidFilter"),
     
     /* Parameter error. */
     INVALIDPARAMETER("InvalidParameter"),
     
     /* Parameter value error. */
     INVALIDPARAMETERVALUE("InvalidParameterValue"),
     
     /* Unsupported storage area. */
     INVALIDPARAMETERVALUE_UNSUPPORTEDSTORAGEREGION("InvalidParameterValue.UnsupportedStorageRegion"),
     
     /* Incremental migration policy does not exist. */
     RESOURCENOTFOUND_INCREMENTALMIGRATIONSTRATEGYNOTFOUND("ResourceNotFound.IncrementalMigrationStrategyNotFound"),
     
     /* Application unauthorized. */
     UNAUTHORIZEDOPERATION_SUBAPP("UnauthorizedOperation.SubApp");
     
    private String value;
    private VodErrorCode (String value){
        this.value = value;
    }
    /**
     * @return errorcode value
     */
    public String getValue() {
        return value;
    }
}

