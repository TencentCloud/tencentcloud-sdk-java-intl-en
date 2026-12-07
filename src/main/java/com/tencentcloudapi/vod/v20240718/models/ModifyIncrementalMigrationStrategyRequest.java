/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.vod.v20240718.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyIncrementalMigrationStrategyRequest extends AbstractModel {

    /**
    * <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * Bucket ID for policy enforcement.
    */
    @SerializedName("BucketId")
    @Expose
    private String BucketId;

    /**
    * Incremental migration policy ID.
    */
    @SerializedName("StrategyId")
    @Expose
    private String StrategyId;

    /**
    * Policy Name. If not filled or filled with an empty string, do not modify.
    */
    @SerializedName("StrategyName")
    @Expose
    private String StrategyName;

    /**
    * Origin server type. Valid values: <li>HTTP: HTTP origin.</li> If left blank or filled with an empty string, no modification will be made.
    */
    @SerializedName("OriginType")
    @Expose
    private String OriginType;

    /**
    * HTTP origin server configuration, unchanged by default if left blank.
    */
    @SerializedName("HttpOriginConfig")
    @Expose
    private IncrementalMigrationHttpOriginConfig HttpOriginConfig;

    /**
     * Get <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b> 
     * @return SubAppId <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     * @param SubAppId <b>Video-on-demand (VOD) [Professional Edition](https://www.tencentcloud.com/document/product/266/115396?from_cn_redirect=1) [application](https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1) ID.</b>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get Bucket ID for policy enforcement. 
     * @return BucketId Bucket ID for policy enforcement.
     */
    public String getBucketId() {
        return this.BucketId;
    }

    /**
     * Set Bucket ID for policy enforcement.
     * @param BucketId Bucket ID for policy enforcement.
     */
    public void setBucketId(String BucketId) {
        this.BucketId = BucketId;
    }

    /**
     * Get Incremental migration policy ID. 
     * @return StrategyId Incremental migration policy ID.
     */
    public String getStrategyId() {
        return this.StrategyId;
    }

    /**
     * Set Incremental migration policy ID.
     * @param StrategyId Incremental migration policy ID.
     */
    public void setStrategyId(String StrategyId) {
        this.StrategyId = StrategyId;
    }

    /**
     * Get Policy Name. If not filled or filled with an empty string, do not modify. 
     * @return StrategyName Policy Name. If not filled or filled with an empty string, do not modify.
     */
    public String getStrategyName() {
        return this.StrategyName;
    }

    /**
     * Set Policy Name. If not filled or filled with an empty string, do not modify.
     * @param StrategyName Policy Name. If not filled or filled with an empty string, do not modify.
     */
    public void setStrategyName(String StrategyName) {
        this.StrategyName = StrategyName;
    }

    /**
     * Get Origin server type. Valid values: <li>HTTP: HTTP origin.</li> If left blank or filled with an empty string, no modification will be made. 
     * @return OriginType Origin server type. Valid values: <li>HTTP: HTTP origin.</li> If left blank or filled with an empty string, no modification will be made.
     */
    public String getOriginType() {
        return this.OriginType;
    }

    /**
     * Set Origin server type. Valid values: <li>HTTP: HTTP origin.</li> If left blank or filled with an empty string, no modification will be made.
     * @param OriginType Origin server type. Valid values: <li>HTTP: HTTP origin.</li> If left blank or filled with an empty string, no modification will be made.
     */
    public void setOriginType(String OriginType) {
        this.OriginType = OriginType;
    }

    /**
     * Get HTTP origin server configuration, unchanged by default if left blank. 
     * @return HttpOriginConfig HTTP origin server configuration, unchanged by default if left blank.
     */
    public IncrementalMigrationHttpOriginConfig getHttpOriginConfig() {
        return this.HttpOriginConfig;
    }

    /**
     * Set HTTP origin server configuration, unchanged by default if left blank.
     * @param HttpOriginConfig HTTP origin server configuration, unchanged by default if left blank.
     */
    public void setHttpOriginConfig(IncrementalMigrationHttpOriginConfig HttpOriginConfig) {
        this.HttpOriginConfig = HttpOriginConfig;
    }

    public ModifyIncrementalMigrationStrategyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyIncrementalMigrationStrategyRequest(ModifyIncrementalMigrationStrategyRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.BucketId != null) {
            this.BucketId = new String(source.BucketId);
        }
        if (source.StrategyId != null) {
            this.StrategyId = new String(source.StrategyId);
        }
        if (source.StrategyName != null) {
            this.StrategyName = new String(source.StrategyName);
        }
        if (source.OriginType != null) {
            this.OriginType = new String(source.OriginType);
        }
        if (source.HttpOriginConfig != null) {
            this.HttpOriginConfig = new IncrementalMigrationHttpOriginConfig(source.HttpOriginConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamSimple(map, prefix + "BucketId", this.BucketId);
        this.setParamSimple(map, prefix + "StrategyId", this.StrategyId);
        this.setParamSimple(map, prefix + "StrategyName", this.StrategyName);
        this.setParamSimple(map, prefix + "OriginType", this.OriginType);
        this.setParamObj(map, prefix + "HttpOriginConfig.", this.HttpOriginConfig);

    }
}

