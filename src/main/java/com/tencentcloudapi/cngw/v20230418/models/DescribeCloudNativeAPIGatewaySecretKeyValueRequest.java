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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCloudNativeAPIGatewaySecretKeyValueRequest extends AbstractModel {

    /**
    * Instance ID.
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * Key id
    */
    @SerializedName("SecretKeyId")
    @Expose
    private String SecretKeyId;

    /**
    * Specifies which half of the AKSK or CAM paired credential to return. Valid values: AccessKey (returns AccessKeyId for AKSK and SecretId for CAM) and SecretKey (returns SecretAccessKey for AKSK and SecretKey for CAM). If not specified, the original behavior is retained, returning only AccessKeyId or SecretId.
    */
    @SerializedName("SecretValueType")
    @Expose
    private String SecretValueType;

    /**
     * Get Instance ID. 
     * @return GatewayId Instance ID.
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set Instance ID.
     * @param GatewayId Instance ID.
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get Key id 
     * @return SecretKeyId Key id
     */
    public String getSecretKeyId() {
        return this.SecretKeyId;
    }

    /**
     * Set Key id
     * @param SecretKeyId Key id
     */
    public void setSecretKeyId(String SecretKeyId) {
        this.SecretKeyId = SecretKeyId;
    }

    /**
     * Get Specifies which half of the AKSK or CAM paired credential to return. Valid values: AccessKey (returns AccessKeyId for AKSK and SecretId for CAM) and SecretKey (returns SecretAccessKey for AKSK and SecretKey for CAM). If not specified, the original behavior is retained, returning only AccessKeyId or SecretId. 
     * @return SecretValueType Specifies which half of the AKSK or CAM paired credential to return. Valid values: AccessKey (returns AccessKeyId for AKSK and SecretId for CAM) and SecretKey (returns SecretAccessKey for AKSK and SecretKey for CAM). If not specified, the original behavior is retained, returning only AccessKeyId or SecretId.
     */
    public String getSecretValueType() {
        return this.SecretValueType;
    }

    /**
     * Set Specifies which half of the AKSK or CAM paired credential to return. Valid values: AccessKey (returns AccessKeyId for AKSK and SecretId for CAM) and SecretKey (returns SecretAccessKey for AKSK and SecretKey for CAM). If not specified, the original behavior is retained, returning only AccessKeyId or SecretId.
     * @param SecretValueType Specifies which half of the AKSK or CAM paired credential to return. Valid values: AccessKey (returns AccessKeyId for AKSK and SecretId for CAM) and SecretKey (returns SecretAccessKey for AKSK and SecretKey for CAM). If not specified, the original behavior is retained, returning only AccessKeyId or SecretId.
     */
    public void setSecretValueType(String SecretValueType) {
        this.SecretValueType = SecretValueType;
    }

    public DescribeCloudNativeAPIGatewaySecretKeyValueRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewaySecretKeyValueRequest(DescribeCloudNativeAPIGatewaySecretKeyValueRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.SecretKeyId != null) {
            this.SecretKeyId = new String(source.SecretKeyId);
        }
        if (source.SecretValueType != null) {
            this.SecretValueType = new String(source.SecretValueType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "SecretKeyId", this.SecretKeyId);
        this.setParamSimple(map, prefix + "SecretValueType", this.SecretValueType);

    }
}

