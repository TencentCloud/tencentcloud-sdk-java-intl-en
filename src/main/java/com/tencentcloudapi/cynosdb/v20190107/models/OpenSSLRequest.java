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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class OpenSSLRequest extends AbstractModel {

    /**
    * Cluster ID
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * Instance ID.
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Certificate type</p><p>Valid values:</p><ul><li>platform: Cloud certificate</li><li>custom: Custom certificate</li></ul><p>Default value: platform</p>
    */
    @SerializedName("CertType")
    @Expose
    private String CertType;

    /**
    * <p>Certificate ID. Required when CertType is custom.</p>
    */
    @SerializedName("CertId")
    @Expose
    private String CertId;

    /**
     * Get Cluster ID 
     * @return ClusterId Cluster ID
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set Cluster ID
     * @param ClusterId Cluster ID
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get Instance ID. 
     * @return InstanceId Instance ID.
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set Instance ID.
     * @param InstanceId Instance ID.
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Certificate type</p><p>Valid values:</p><ul><li>platform: Cloud certificate</li><li>custom: Custom certificate</li></ul><p>Default value: platform</p> 
     * @return CertType <p>Certificate type</p><p>Valid values:</p><ul><li>platform: Cloud certificate</li><li>custom: Custom certificate</li></ul><p>Default value: platform</p>
     */
    public String getCertType() {
        return this.CertType;
    }

    /**
     * Set <p>Certificate type</p><p>Valid values:</p><ul><li>platform: Cloud certificate</li><li>custom: Custom certificate</li></ul><p>Default value: platform</p>
     * @param CertType <p>Certificate type</p><p>Valid values:</p><ul><li>platform: Cloud certificate</li><li>custom: Custom certificate</li></ul><p>Default value: platform</p>
     */
    public void setCertType(String CertType) {
        this.CertType = CertType;
    }

    /**
     * Get <p>Certificate ID. Required when CertType is custom.</p> 
     * @return CertId <p>Certificate ID. Required when CertType is custom.</p>
     */
    public String getCertId() {
        return this.CertId;
    }

    /**
     * Set <p>Certificate ID. Required when CertType is custom.</p>
     * @param CertId <p>Certificate ID. Required when CertType is custom.</p>
     */
    public void setCertId(String CertId) {
        this.CertId = CertId;
    }

    public OpenSSLRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OpenSSLRequest(OpenSSLRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.CertType != null) {
            this.CertType = new String(source.CertType);
        }
        if (source.CertId != null) {
            this.CertId = new String(source.CertId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "CertType", this.CertType);
        this.setParamSimple(map, prefix + "CertId", this.CertId);

    }
}

