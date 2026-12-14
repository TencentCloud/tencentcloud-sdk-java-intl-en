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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CosEventSubscription extends AbstractModel {

    /**
    * CKafka instance ID, for example, ckafka-xxxxxxxx (required when subscribing)
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * CKafka topic name (required when subscribing)
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
    * Service role name, for example, COSNotifyRole (required when subscribing; the server concatenates the full ARN based on the current tenant)
    */
    @SerializedName("RoleArn")
    @Expose
    private String RoleArn;

    /**
    * Region where the COS bucket is located, for example, ap-guangzhou (required when subscribing; transitional solution, may be changed to server-side automatic resolution and removal later)
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
     * Get CKafka instance ID, for example, ckafka-xxxxxxxx (required when subscribing) 
     * @return InstanceId CKafka instance ID, for example, ckafka-xxxxxxxx (required when subscribing)
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set CKafka instance ID, for example, ckafka-xxxxxxxx (required when subscribing)
     * @param InstanceId CKafka instance ID, for example, ckafka-xxxxxxxx (required when subscribing)
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get CKafka topic name (required when subscribing) 
     * @return TopicName CKafka topic name (required when subscribing)
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set CKafka topic name (required when subscribing)
     * @param TopicName CKafka topic name (required when subscribing)
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    /**
     * Get Service role name, for example, COSNotifyRole (required when subscribing; the server concatenates the full ARN based on the current tenant) 
     * @return RoleArn Service role name, for example, COSNotifyRole (required when subscribing; the server concatenates the full ARN based on the current tenant)
     */
    public String getRoleArn() {
        return this.RoleArn;
    }

    /**
     * Set Service role name, for example, COSNotifyRole (required when subscribing; the server concatenates the full ARN based on the current tenant)
     * @param RoleArn Service role name, for example, COSNotifyRole (required when subscribing; the server concatenates the full ARN based on the current tenant)
     */
    public void setRoleArn(String RoleArn) {
        this.RoleArn = RoleArn;
    }

    /**
     * Get Region where the COS bucket is located, for example, ap-guangzhou (required when subscribing; transitional solution, may be changed to server-side automatic resolution and removal later) 
     * @return Region Region where the COS bucket is located, for example, ap-guangzhou (required when subscribing; transitional solution, may be changed to server-side automatic resolution and removal later)
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set Region where the COS bucket is located, for example, ap-guangzhou (required when subscribing; transitional solution, may be changed to server-side automatic resolution and removal later)
     * @param Region Region where the COS bucket is located, for example, ap-guangzhou (required when subscribing; transitional solution, may be changed to server-side automatic resolution and removal later)
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    public CosEventSubscription() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CosEventSubscription(CosEventSubscription source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
        if (source.RoleArn != null) {
            this.RoleArn = new String(source.RoleArn);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);
        this.setParamSimple(map, prefix + "RoleArn", this.RoleArn);
        this.setParamSimple(map, prefix + "Region", this.Region);

    }
}

