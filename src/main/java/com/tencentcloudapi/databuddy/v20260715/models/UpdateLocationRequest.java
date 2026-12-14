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

public class UpdateLocationRequest extends AbstractModel {

    /**
    * Storage location name. Required.
    */
    @SerializedName("LocationName")
    @Expose
    private String LocationName;

    /**
    * List of operations for updating the location. Required.
    */
    @SerializedName("Updates")
    @Expose
    private LocationUpdate [] Updates;

    /**
    * Unique id of the workspace where the call is made. Required.
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * COS file event subscription configuration. Optional. If not set, the existing subscription remains unchanged (only effective for COS-type locations). If set, the system first resubscribes with the new configuration (overwrites for the same bucket, idempotent), and then updates the Location metadata. Used together with modify_file_event_subscription in Updates to express the on/off operation: if Updates contains this type and this field has a value, the subscription is enabled or edited; if Updates contains this type and this field is not set, the subscription is disabled; if Updates does not contain this type, the default semantics apply (not set means no change, set means overwrite).
    */
    @SerializedName("FileEventSubscription")
    @Expose
    private CosEventSubscription FileEventSubscription;

    /**
     * Get Storage location name. Required. 
     * @return LocationName Storage location name. Required.
     */
    public String getLocationName() {
        return this.LocationName;
    }

    /**
     * Set Storage location name. Required.
     * @param LocationName Storage location name. Required.
     */
    public void setLocationName(String LocationName) {
        this.LocationName = LocationName;
    }

    /**
     * Get List of operations for updating the location. Required. 
     * @return Updates List of operations for updating the location. Required.
     */
    public LocationUpdate [] getUpdates() {
        return this.Updates;
    }

    /**
     * Set List of operations for updating the location. Required.
     * @param Updates List of operations for updating the location. Required.
     */
    public void setUpdates(LocationUpdate [] Updates) {
        this.Updates = Updates;
    }

    /**
     * Get Unique id of the workspace where the call is made. Required. 
     * @return WorkspaceId Unique id of the workspace where the call is made. Required.
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set Unique id of the workspace where the call is made. Required.
     * @param WorkspaceId Unique id of the workspace where the call is made. Required.
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get COS file event subscription configuration. Optional. If not set, the existing subscription remains unchanged (only effective for COS-type locations). If set, the system first resubscribes with the new configuration (overwrites for the same bucket, idempotent), and then updates the Location metadata. Used together with modify_file_event_subscription in Updates to express the on/off operation: if Updates contains this type and this field has a value, the subscription is enabled or edited; if Updates contains this type and this field is not set, the subscription is disabled; if Updates does not contain this type, the default semantics apply (not set means no change, set means overwrite). 
     * @return FileEventSubscription COS file event subscription configuration. Optional. If not set, the existing subscription remains unchanged (only effective for COS-type locations). If set, the system first resubscribes with the new configuration (overwrites for the same bucket, idempotent), and then updates the Location metadata. Used together with modify_file_event_subscription in Updates to express the on/off operation: if Updates contains this type and this field has a value, the subscription is enabled or edited; if Updates contains this type and this field is not set, the subscription is disabled; if Updates does not contain this type, the default semantics apply (not set means no change, set means overwrite).
     */
    public CosEventSubscription getFileEventSubscription() {
        return this.FileEventSubscription;
    }

    /**
     * Set COS file event subscription configuration. Optional. If not set, the existing subscription remains unchanged (only effective for COS-type locations). If set, the system first resubscribes with the new configuration (overwrites for the same bucket, idempotent), and then updates the Location metadata. Used together with modify_file_event_subscription in Updates to express the on/off operation: if Updates contains this type and this field has a value, the subscription is enabled or edited; if Updates contains this type and this field is not set, the subscription is disabled; if Updates does not contain this type, the default semantics apply (not set means no change, set means overwrite).
     * @param FileEventSubscription COS file event subscription configuration. Optional. If not set, the existing subscription remains unchanged (only effective for COS-type locations). If set, the system first resubscribes with the new configuration (overwrites for the same bucket, idempotent), and then updates the Location metadata. Used together with modify_file_event_subscription in Updates to express the on/off operation: if Updates contains this type and this field has a value, the subscription is enabled or edited; if Updates contains this type and this field is not set, the subscription is disabled; if Updates does not contain this type, the default semantics apply (not set means no change, set means overwrite).
     */
    public void setFileEventSubscription(CosEventSubscription FileEventSubscription) {
        this.FileEventSubscription = FileEventSubscription;
    }

    public UpdateLocationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateLocationRequest(UpdateLocationRequest source) {
        if (source.LocationName != null) {
            this.LocationName = new String(source.LocationName);
        }
        if (source.Updates != null) {
            this.Updates = new LocationUpdate[source.Updates.length];
            for (int i = 0; i < source.Updates.length; i++) {
                this.Updates[i] = new LocationUpdate(source.Updates[i]);
            }
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.FileEventSubscription != null) {
            this.FileEventSubscription = new CosEventSubscription(source.FileEventSubscription);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LocationName", this.LocationName);
        this.setParamArrayObj(map, prefix + "Updates.", this.Updates);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamObj(map, prefix + "FileEventSubscription.", this.FileEventSubscription);

    }
}

