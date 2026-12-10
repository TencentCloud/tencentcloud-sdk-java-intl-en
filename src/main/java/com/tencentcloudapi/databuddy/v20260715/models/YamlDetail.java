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

public class YamlDetail extends AbstractModel {

    /**
    * Name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Type.
    */
    @SerializedName("ItemType")
    @Expose
    private String ItemType;

    /**
    * Operation.
    */
    @SerializedName("OperationType")
    @Expose
    private String OperationType;

    /**
    * Successful Request
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * Error.
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * ID
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
     * Get Name. 
     * @return Name Name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Name.
     * @param Name Name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Type. 
     * @return ItemType Type.
     */
    public String getItemType() {
        return this.ItemType;
    }

    /**
     * Set Type.
     * @param ItemType Type.
     */
    public void setItemType(String ItemType) {
        this.ItemType = ItemType;
    }

    /**
     * Get Operation. 
     * @return OperationType Operation.
     */
    public String getOperationType() {
        return this.OperationType;
    }

    /**
     * Set Operation.
     * @param OperationType Operation.
     */
    public void setOperationType(String OperationType) {
        this.OperationType = OperationType;
    }

    /**
     * Get Successful Request 
     * @return Success Successful Request
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set Successful Request
     * @param Success Successful Request
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get Error. 
     * @return ErrorMessage Error.
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set Error.
     * @param ErrorMessage Error.
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get ID 
     * @return Id ID
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set ID
     * @param Id ID
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    public YamlDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public YamlDetail(YamlDetail source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ItemType != null) {
            this.ItemType = new String(source.ItemType);
        }
        if (source.OperationType != null) {
            this.OperationType = new String(source.OperationType);
        }
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ItemType", this.ItemType);
        this.setParamSimple(map, prefix + "OperationType", this.OperationType);
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamSimple(map, prefix + "Id", this.Id);

    }
}

