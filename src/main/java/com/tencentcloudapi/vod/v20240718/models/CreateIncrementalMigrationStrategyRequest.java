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

public class CreateIncrementalMigrationStrategyRequest extends AbstractModel {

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
    * Incremental migration strategy name. Name length not exceeding 100 characters. Allowed characters: `Chinese, English, 0-9, _, -`.
    */
    @SerializedName("StrategyName")
    @Expose
    private String StrategyName;

    /**
    * Origin server type. Valid values:
<li>HTTP: HTTP source.</li>
    */
    @SerializedName("OriginType")
    @Expose
    private String OriginType;

    /**
    * Incremental migration HTTP origin server configuration. Required when OriginType takes value `HTTP`.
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
     * Get Incremental migration strategy name. Name length not exceeding 100 characters. Allowed characters: `Chinese, English, 0-9, _, -`. 
     * @return StrategyName Incremental migration strategy name. Name length not exceeding 100 characters. Allowed characters: `Chinese, English, 0-9, _, -`.
     */
    public String getStrategyName() {
        return this.StrategyName;
    }

    /**
     * Set Incremental migration strategy name. Name length not exceeding 100 characters. Allowed characters: `Chinese, English, 0-9, _, -`.
     * @param StrategyName Incremental migration strategy name. Name length not exceeding 100 characters. Allowed characters: `Chinese, English, 0-9, _, -`.
     */
    public void setStrategyName(String StrategyName) {
        this.StrategyName = StrategyName;
    }

    /**
     * Get Origin server type. Valid values:
<li>HTTP: HTTP source.</li> 
     * @return OriginType Origin server type. Valid values:
<li>HTTP: HTTP source.</li>
     */
    public String getOriginType() {
        return this.OriginType;
    }

    /**
     * Set Origin server type. Valid values:
<li>HTTP: HTTP source.</li>
     * @param OriginType Origin server type. Valid values:
<li>HTTP: HTTP source.</li>
     */
    public void setOriginType(String OriginType) {
        this.OriginType = OriginType;
    }

    /**
     * Get Incremental migration HTTP origin server configuration. Required when OriginType takes value `HTTP`. 
     * @return HttpOriginConfig Incremental migration HTTP origin server configuration. Required when OriginType takes value `HTTP`.
     */
    public IncrementalMigrationHttpOriginConfig getHttpOriginConfig() {
        return this.HttpOriginConfig;
    }

    /**
     * Set Incremental migration HTTP origin server configuration. Required when OriginType takes value `HTTP`.
     * @param HttpOriginConfig Incremental migration HTTP origin server configuration. Required when OriginType takes value `HTTP`.
     */
    public void setHttpOriginConfig(IncrementalMigrationHttpOriginConfig HttpOriginConfig) {
        this.HttpOriginConfig = HttpOriginConfig;
    }

    public CreateIncrementalMigrationStrategyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateIncrementalMigrationStrategyRequest(CreateIncrementalMigrationStrategyRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.BucketId != null) {
            this.BucketId = new String(source.BucketId);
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
        this.setParamSimple(map, prefix + "StrategyName", this.StrategyName);
        this.setParamSimple(map, prefix + "OriginType", this.OriginType);
        this.setParamObj(map, prefix + "HttpOriginConfig.", this.HttpOriginConfig);

    }
}

